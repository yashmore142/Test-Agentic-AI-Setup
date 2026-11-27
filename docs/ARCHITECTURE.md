# Architecture

Clean Architecture + Unidirectional Data Flow, modularised by **feature** and **core** layer.
Modelled on Google's official app-architecture guidance (Now in Android style).

## 1. Module layout

```
TestAgenticAISteup/
├── app/                      # Application, MainActivity, root NavHost, DI entry point. Thin.
├── build-logic/convention/   # Gradle convention plugins (shared android/compose/hilt/feature config)
├── core/
│   ├── common/               # AppResult, DataError, dispatcher qualifiers, extensions (pure Kotlin)
│   ├── model/                # Shared domain models used by >1 feature (pure Kotlin, no Android)
│   ├── domain/               # Shared repository interfaces + shared use cases (pure Kotlin)
│   ├── data/                 # Shared repository implementations + mappers (binds core:domain interfaces)
│   ├── designsystem/         # Tokens, TestAgenticAISteupTheme, atoms (AppButton, AppTextField…) — see UI_COMPONENTS.md
│   ├── ui/                   # Composite/state composables (LoadingContent, ErrorContent…), UiText, ObserveAsEvents
│   ├── network/              # Retrofit/OkHttp setup, interceptors, NetworkResult mapping
│   ├── database/             # Room database, DAOs, entities, migrations
│   ├── datastore/            # Preferences / Proto DataStore
│   ├── security/             # Android Keystore cipher, TokenStorage, SessionManager — see SECURE_STORAGE.md
│   ├── navigation/           # (not created yet) route contracts shared across features, if ever needed
│   └── testing/              # Test rules (MainDispatcherRule), fakes, test data builders
└── feature/
    └── <name>/               # One module per feature
        └── src/main/kotlin/com/example/testagenticaisteup/feature/<name>/
            ├── domain/       # models, repository interfaces, use cases  (pure Kotlin)
            ├── data/         # repository impl, remote (API + DTO), local (DAO usage), mappers
            ├── presentation/ # Route, Screen, ViewModel, UiState, UiAction, UiEffect, components/
            ├── navigation/   # @Serializable route + NavGraphBuilder extension
            └── di/           # Hilt module binding repo impl → interface
```

> Set up by `/setup-architecture` (2026-11-27). Package root `com.example.testagenticaisteup`; each module's
> namespace is `<pkg>.core.<name>` / `<pkg>.feature.<name>`. `core:common`, `core:model`, `core:domain` are pure
> Kotlin/JVM (`testagenticaisteup.jvm.library`); everything else is an Android library. Reference feature: `feature:home`.

### Convention plugins (`build-logic/convention`)
| Plugin id | Use for |
|-----------|---------|
| `testagenticaisteup.android.application` / `.application.compose` | `app` (SDKs, Java 11, BuildConfig, `HiltTestRunner`) |
| `testagenticaisteup.android.library` / `.library.compose` | core Android modules (consumer keep rules from `src/main/keepRules/consumer.keep`) |
| `testagenticaisteup.android.hilt` | Hilt via KSP (never kapt) |
| `testagenticaisteup.android.room` | Room + KSP, schemas in `<module>/schemas` |
| `testagenticaisteup.android.feature` | feature modules: library+compose+hilt+serialization, core deps, nav, test deps |
| `testagenticaisteup.jvm.library` | pure Kotlin modules |

### Clean Architecture dependency graph
```
app ─► feature:* ─► core:domain ─► core:model, core:common
 │         ├► core:designsystem, core:ui ─► core:designsystem, core:common
 │         ├► core:common
 │         └► core:network (feature-private data layers: safeApiCall, @AuthenticatedClient Retrofit)
 ├► core:data ─► core:domain, core:network, core:database, core:datastore, core:common
 └► core:security ◄─ core:network (AuthInterceptor / TokenAuthenticator)
core:testing ─► core:{common, model, domain, security}   (test-only: fakes, MainDispatcherRule, HiltTestRunner)
```
Dependencies point **inward** to the domain. Feature-private repositories live in the feature's own `data/`
package; repositories shared by several features live in `core:data` with interfaces in `core:domain`.

### Dependency rules (enforced in review)
- `feature:*` → may depend on `core:*` (except `core:data`/`core:network`/`core:database` implementation details
  should only be reached through domain interfaces). **Never** on another `feature:*`.
- `core:*` → never depends on `feature:*`. `core:model` / `core:common` depend on nothing Android-specific.
- `app` → depends on all features and wires navigation.
- Inside a feature: `presentation → domain ← data`. Domain has **no** Android, Retrofit, or Room imports.

## 2. Layers

| Layer | Contains | Knows about | Exposes |
|-------|----------|-------------|---------|
| Presentation | `@Composable` Route/Screen, `ViewModel`, `UiState` | domain | UI |
| Domain | Models, `Repository` interfaces, `UseCase`s | nothing (pure Kotlin) | `suspend fun` / `Flow` |
| Data | `RepositoryImpl`, API services, DTOs, Room entities, mappers | domain, core:network, core:database | domain models only |

- DTOs and entities **never** leave the data layer — map them with `toDomain()` / `toEntity()` extension functions.
- Use cases are optional for pure pass-through calls; create one when logic combines repositories,
  validates input, or is reused by >1 ViewModel. One public `operator fun invoke`.

## 3. Presentation pattern (UDF / MVI-style)

```kotlin
// UiState: single immutable snapshot of the screen
@Immutable
data class ProfileUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val errorMessage: UiText? = null,
)

// UiAction: everything the user can do
sealed interface ProfileUiAction {
    data object Refresh : ProfileUiAction
    data class NameChanged(val value: String) : ProfileUiAction
}

// UiEffect: one-off events (navigation, snackbar) — not part of state
sealed interface ProfileUiEffect {
    data object NavigateBack : ProfileUiEffect
    data class ShowSnackbar(val message: UiText) : ProfileUiEffect
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getUser: GetUserUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private val _effects = Channel<ProfileUiEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onAction(action: ProfileUiAction) { when (action) { /* ... */ } }
}
```

Screen split — **always two composables**:
- `ProfileRoute(onNavigateBack: () -> Unit, viewModel: ProfileViewModel = hiltViewModel())` —
  stateful: collects `uiState` with `collectAsStateWithLifecycle()`, collects effects in
  `LaunchedEffect`/`ObserveAsEvents`, passes lambdas down.
- `ProfileScreen(uiState: ProfileUiState, onAction: (ProfileUiAction) -> Unit, modifier: Modifier = Modifier)` —
  stateless, previewable, tested with Compose UI tests. No ViewModel, no Hilt here.

## 4. Data & error handling
- Repository functions return `AppResult<T, DataError>` (sealed, in `core:common`) for one-shot
  calls, and `Flow<T>` for observed data.
- Offline-first where it makes sense: Room is the single source of truth, network refreshes it,
  UI observes the DAO `Flow`.
- Exceptions are caught at the data boundary (`safeApiCall {}`) and mapped to `DataError`
  (`Network.NO_INTERNET`, `Network.SERVER`, `Network.UNAUTHORIZED`, `Local.DISK_FULL`…).
  `CancellationException` is always rethrown.
- User-facing errors are mapped to `UiText` (string resource wrapper) in the ViewModel.

## 5. Tech stack (versions in `gradle/libs.versions.toml`)
| Concern | Choice | Version |
|---------|--------|---------|
| Build | AGP (built-in Kotlin) / Kotlin / KSP / Gradle | 9.4.1 / 2.2.21 / 2.3.14 / 9.6.0 |
| UI | Jetpack Compose + Material 3, Compose BOM | BOM 2026.09.00 (Compose 1.12, M3 1.5.0), adaptive 1.3.0 |
| DI | Dagger Hilt (KSP) + androidx.hilt (navigation-compose, lifecycle-viewmodel-compose, work) | 2.60.1 / 1.4.0 |
| Secure storage | Android Keystore AES-256-GCM + dedicated DataStore; `AuthInterceptor` + `TokenAuthenticator` | — see `SECURE_STORAGE.md` |
| Navigation | Navigation Compose, type-safe `@Serializable` routes | 2.10.2 |
| Async | Coroutines + Flow | 1.11.0 |
| Network | Retrofit + OkHttp + kotlinx.serialization converter | 3.0.0 / 5.5.1 / serialization 1.10.0 |
| Local DB | Room (KSP) | 2.8.5 |
| Key-value | DataStore Preferences | 1.3.0 |
| Images | Coil 3 (compose + okhttp) | 3.4.0 |
| Lifecycle / Splash | lifecycle / core-splashscreen | 2.11.1 / 1.2.0 |
| Logging | Timber (debug tree only in debug builds) | 5.0.1 |
| Background | WorkManager + Hilt worker | 2.12.0 |
| Tests | JUnit4, MockK, Turbine, Truth, coroutines-test, Compose UI test (v2 rule), Robolectric, MockWebServer3 | 4.13.2, 1.14.12, 1.2.1, 1.4.5, —, BOM, 4.18.1, 5.5.1 |
| Quality | Spotless + ktlint (+compose rules), Detekt (+compose rules), Android Lint, LeakCanary (debug), `verifyQualityGuards` | 8.12.0 + 1.8.0 (0.6.8), 1.23.8 (0.4.27), —, 2.14 |

Pinned below latest on purpose (see `docs/LESSONS.md`): kotlinx-serialization ≤1.10 and Coil ≤3.4 (newer need
Kotlin ≥2.3.20/2.4 metadata); Compose BOM 2026.09.00 (2026.11.01 needs compileSdk 37.1); Detekt compose-rules 0.4.27.

## 6. Dispatchers & threading
- Inject dispatchers via qualifiers (`@IoDispatcher`, `@DefaultDispatcher`) — never hard-code
  `Dispatchers.IO` inside classes, so tests can swap them.
- Repositories are main-safe: they switch context internally.
- ViewModels use `viewModelScope`; never `GlobalScope`.

## 7. Build variants & config
- `debug` / `release` build types; add `dev` / `prod` product flavors when a backend exists.
- Base URLs and keys via `buildConfigField`, read from `local.properties` or CI env vars.
- Release: R8 optimisation enabled, keep rules per module in `src/main/keepRules/`.
