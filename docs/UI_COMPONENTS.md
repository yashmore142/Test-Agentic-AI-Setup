# UI Components & Design System

All reusable UI lives in two modules:
- **`core:designsystem`** — tokens (color, type, shape, spacing, elevation), `TestAgenticAISteupTheme`, and **atoms**
  (buttons, fields, cards…). No business logic, no feature models.
- **`core:ui`** — **composite / state** components used by many features (loading, error, empty, paging footer),
  `UiText`, `ObserveAsEvents`.

Features compose these; they never restyle raw Material components. Create new components with `/new-component`.

## 1. Tokens

| Token | Access | Values |
|-------|--------|--------|
| Colors | `MaterialTheme.colorScheme.*` (+ `AppTheme.extendedColors.success/warning`) | Light + dark schemes, dynamic color on API 31+ |
| Typography | `MaterialTheme.typography.*` | M3 scale (display/headline/title/body/label) with app font |
| Shapes | `MaterialTheme.shapes.*` | extraSmall 4, small 8, medium 12, large 16, extraLarge 28 dp |
| Spacing | `AppTheme.spacing.*` | `xxs 2, xs 4, sm 8, md 12, lg 16, xl 24, xxl 32, xxxl 48` dp |
| Elevation | `AppTheme.elevation.*` | `none 0, low 1, medium 3, high 6` dp |
| Icons | `AppIcons.*` (object wrapping `Icons.Rounded.*` + custom vectors) | one place to swap icon set |

```kotlin
object AppTheme {
    val spacing: Spacing @Composable @ReadOnlyComposable get() = LocalSpacing.current
    val elevation: Elevation @Composable @ReadOnlyComposable get() = LocalElevation.current
    val extendedColors: ExtendedColors @Composable @ReadOnlyComposable get() = LocalExtendedColors.current
}
```

## 2. Component catalog

### `core:designsystem` — atoms (as built; package `<pkg>.core.designsystem.component`)
| Component | Signature (essentials) | Notes |
|-----------|------------------------|-------|
| `AppButton` | `(text, onClick, modifier, variant = Primary, size = Medium, enabled, isLoading, leadingIcon: ImageVector?)` | Variants Primary/Secondary/Outlined/Text/Destructive; sizes Small/Medium/Large; loading keeps label for a11y, announces "Loading" |
| `AppIconButton` | `(icon, contentDescription, onClick, modifier, variant = Standard, enabled)` | Standard/Filled/Tonal/Outlined, 48 dp target |
| `AppTextField` | `(value, onValueChange, label, modifier, placeholder, error: String?, supportingText, leadingIcon, trailingIcon, keyboardOptions, keyboardActions, singleLine, enabled, readOnly, visualTransformation)` | `semantics { error(...) }` |
| `AppPasswordField` | `(value, onValueChange, label, modifier, error, placeholder, keyboardOptions, keyboardActions, enabled)` | Show/hide toggle with content description |
| `AppSearchBar` | `(query, onQueryChange, onSearch: (String) -> Unit, modifier, placeholder, enabled)` | Clear button |
| `AppTopBar` | `(title, modifier, variant = Small, navigationIcon, actions)` + `@ExperimentalMaterial3Api` overload with `scrollBehavior` | Small/CenterAligned/Large; title is a heading. `AppTopBarBackButton(onClick, modifier)` |
| `AppScaffold` | `(modifier, topBar, bottomBar, snackbarHostState, floatingActionButton, contentWindowInsets, content: (PaddingValues) -> Unit)` | Edge-to-edge insets |
| `AppCard` | `(modifier, variant = Filled, onClick?, contentPadding, content: ColumnScope.() -> Unit)` | Filled/Elevated/Outlined |
| `AppListItem` | `(headline, modifier, supporting?, overline?, leading?, trailing?, onClick?)` | Merged row semantics |
| `AppAsyncImage` | `(model, contentDescription, modifier, contentScale, placeholder, error)` | Coil 3, crossfade, shimmer placeholder |
| `AppAvatar` | `(imageUrl?, name, modifier, size = 40.dp)` | Initials fallback |
| `AppChip` / `AppFilterChip` | `(label, onClick, modifier, leadingIcon, enabled)` / `(label, selected, onClick, modifier, leadingIcon, enabled)` | |
| `AppSwitch`, `AppCheckbox`, `AppRadioButton` | `(checked/selected, onCheckedChange/onClick, label, modifier, enabled)` | Whole row toggleable with `Role` |
| `AppDialog` | `(title, text, confirmText, onConfirm, onDismiss, modifier, dismissText?, icon?, isDestructive)` | Wraps `AlertDialog` |
| `AppBottomSheet` | `(onDismiss, modifier, sheetState, content: ColumnScope.() -> Unit)` | `ModalBottomSheet` |
| `AppBadge`, `AppDivider` | `(modifier, count?, maxCount = 99)`, `(modifier, orientation)` | |
| `AppLoadingIndicator` | `(modifier, size = 40.dp)` | Announced as "Loading" |
| `ShimmerBox` / `Modifier.shimmer(baseColor, highlightColor)` | `(modifier, shape)` | `Modifier.Node` (no `composed`) |

Theme (`<pkg>.core.designsystem.theme`): `TestAgenticAISteupTheme(darkTheme, dynamicColor, content)`, `AppTheme.spacing / elevation / extendedColors`,
`AppTypography`, `AppShapes`. Icons: `<pkg>.core.designsystem.icon.AppIcons`.

### `core:ui` — composite & state components (package `<pkg>.core.ui`)
| Component | Purpose |
|-----------|---------|
| `LoadingContent(modifier)` | Centered loader — pass `Modifier.fillMaxSize()` (reusable components never fill by themselves) |
| `ErrorContent(message: UiText, onRetry: (() -> Unit)?, modifier, title)` | Icon + message + retry (hidden when `onRetry == null`) |
| `EmptyContent(title, message: String?, modifier, icon, action?)` | Empty state |
| `OfflineBanner(isOffline, modifier)` | Animated top banner |
| `StatefulContent(state: ContentState<T>, onRetry, modifier, loading, error, empty, content)` | Switches Loading/Error/Empty/Success |
| `PagingFooter(loadState: PagingFooterState, onRetry, modifier)` | List footer (no Paging 3 dependency) |
| `ObserveAsEvents(flow, key1) { }` | Lifecycle-safe one-off events |
| `UiText`, `DataError.asUiText()` | Resource or dynamic string; every `DataError` has an `error_*` string |

## 3. Rules for writing a component

1. **API shape:** required params → `modifier: Modifier = Modifier` → optional params → trailing `content` slot.
2. **Stateless:** take value + `onValueChange`; never own business state. Internal UI-only state (e.g. password
   visibility) may use `rememberSaveable`.
3. **Slots over flags:** prefer `leadingIcon: (@Composable () -> Unit)? = null` to `showIcon: Boolean`.
4. **Variants as enums/sealed**, not many booleans: `variant: AppButtonVariant = AppButtonVariant.Primary`.
5. **Tokens only:** colors from `colorScheme`, sizes from `AppTheme.spacing`, text from `typography`.
6. **Accessibility:** min 48 dp touch target, `contentDescription`, `Role`, merged semantics for list rows,
   `stateDescription` for toggles, tested at 200% font scale.
7. **Previews:** `@PreviewLightDark` for every variant + `@PreviewFontScale` for text-heavy components, wrapped in `TestAgenticAISteupTheme`.
8. **Tests:** Compose UI test for interactive components (click fires, disabled state, error visible).
9. **Naming:** `App` prefix for design-system atoms; no prefix for `core:ui` composites; feature-only components
   live in `feature/<x>/presentation/components/` and are `internal`.
10. **Promote, don't copy:** if a feature component is needed in a second feature, move it to `core:ui` or `core:designsystem`.

## 4. Example
```kotlin
enum class AppButtonVariant { Primary, Secondary, Outlined, Text, Destructive }

@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppButtonVariant = AppButtonVariant.Primary,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: ImageVector? = null,
) {
    val content: @Composable RowScope.() -> Unit = {
        if (isLoading) {
            CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp, color = LocalContentColor.current)
        } else {
            leadingIcon?.let {
                Icon(it, contentDescription = null, Modifier.size(18.dp))
                Spacer(Modifier.width(AppTheme.spacing.sm))
            }
            Text(text, style = MaterialTheme.typography.labelLarge)
        }
    }
    val isEnabled = enabled && !isLoading
    val heightModifier = modifier.heightIn(min = 48.dp)
    when (variant) {
        AppButtonVariant.Primary -> Button(onClick, heightModifier, isEnabled, content = content)
        AppButtonVariant.Secondary -> FilledTonalButton(onClick, heightModifier, isEnabled, content = content)
        AppButtonVariant.Outlined -> OutlinedButton(onClick, heightModifier, isEnabled, content = content)
        AppButtonVariant.Text -> TextButton(onClick, heightModifier, isEnabled, content = content)
        AppButtonVariant.Destructive -> Button(
            onClick, heightModifier, isEnabled,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError,
            ),
            content = content,
        )
    }
}

@PreviewLightDark
@Composable
private fun AppButtonPreview() = TestAgenticAISteupTheme {
    Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
        AppButtonVariant.entries.forEach { AppButton(text = it.name, onClick = {}, variant = it) }
        AppButton(text = "Loading", onClick = {}, isLoading = true)
    }
}
```
