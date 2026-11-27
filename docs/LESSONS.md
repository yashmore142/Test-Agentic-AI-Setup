# Lessons Learned

Things we learned the hard way while building this app. **Loaded into every Claude session** (imported by
`CLAUDE.md`), so each lesson here prevents the same mistake from happening twice.

## How this file is maintained
- Claude adds lessons **automatically** — nobody needs to run a command:
  - after a build/test failure is fixed (`.claude/hooks/lessons-on-stop.sh`),
  - when you correct its approach (`.claude/hooks/lessons-on-correction.sh`),
  - whenever it discovers something non-obvious while working (rule in `CLAUDE.md`).
- You can also just say "remember this" / "add this to lessons" in plain words.
- A lesson must be **non-obvious and reusable** — something not already stated in `ARCHITECTURE.md`,
  `CODING_STANDARDS.md`, or `DOS_AND_DONTS.md`. Typos and one-off slips are not lessons.
- Format (one bullet, max 3 lines):
  `- **YYYY-MM-DD — Short title.** What went wrong → root cause → the rule to follow next time. (`path/or/link`)`
- Put it in the right section. Update or merge an existing lesson instead of adding a near-duplicate.
- Keep the file under ~150 lines: when it passes that, Claude merges related lessons on its own and **promotes**
  lessons that became permanent rules into `CODING_STANDARDS.md` / `DOS_AND_DONTS.md` (then deletes them here).
- Lessons useful for every project: also copy them into the kit repo (`~/android-claude-kit/docs/LESSONS.md`).

---

## Build & Gradle
- **2026-11-27 — Kotlin 2.2 can't consume libs built on Kotlin 2.4.** Latest kotlinx-serialization (1.11+) and Coil (3.5+)
  pull stdlib/metadata ≥2.3.20/2.4 → pick the newest version whose `kotlin-stdlib` requirement is ≤ 2.3.x (check the
  artifact's `.module` file) until Kotlin is upgraded. (`gradle/libs.versions.toml`)
- **2026-11-27 — Compose BOM ↔ compileSdk minor.** BOM 2026.11.01 (Compose 1.13) needs compileSdk **37.1**; with only
  `android-37.0` installed, stay on BOM 2026.09.00 or set `compileSdkMinor = 1` and install the platform.
- **2026-11-27 — No type-safe project accessors here.** Root project name has spaces → `TYPESAFE_PROJECT_ACCESSORS`
  fails; use `project(":core:x")`.
- **2026-11-27 — Comma in project path breaks `internal` in tests.** Kotlin's `-Xfriend-paths` is comma-separated, so
  `…/Compose and KMP, CMP/…` splits → unit tests "cannot access internal". Root `build.gradle.kts` relocates build dirs
  to `~/.gradle/project-builds/<name>/` while the path has a comma — outputs (APKs, test reports) live there.
  Detekt's CLI also splits `--input`/`--config` on commas → root build syncs sources+config into the build dir first.
- **2026-11-27 — compose-rules has two flavours.** `io.nlopez.compose.rules:detekt` 0.5+ targets Detekt **2.0 alpha**;
  with Detekt 1.23.x use 0.4.27. The ktlint flavour 0.6.8 matches ktlint 1.8. (`composeRulesDetekt` in the catalog)
<!-- e.g. - **2026-11-27 — KSP must match Kotlin.** Hilt failed with "unsupported metadata" → KSP 2.1 with Kotlin 2.2 → always pick the KSP release whose prefix equals the Kotlin version. (`gradle/libs.versions.toml`) -->

## Architecture & DI

## Compose UI
- **2026-11-27 — `Modifier.composed {}` fails compose ktlint rules.** Write custom modifiers as `Modifier.Node`
  (`ModifierNodeElement` + `DrawModifierNode`, animate in `coroutineScope`); pass theme colors as params since nodes
  can't read `MaterialTheme`. (`core/designsystem/.../component/Shimmer.kt`)
- **2026-11-27 — Experimental M3 types in a public signature leak opt-in.** `AppTopBar(scrollBehavior: TopAppBarScrollBehavior?)` forced every caller to opt in to `ExperimentalMaterial3Api` (`@OptIn` on the function doesn't help) → keep experimental types out of default APIs: plain overload + separate `@ExperimentalMaterial3Api` overload. (`core/designsystem/.../component/AppTopBar.kt`)

## Data, Network & Security

## Testing
- **2026-11-27 — `createComposeRule()` is deprecated (Compose 1.12).** Use `androidx.compose.ui.test.junit4.v2.createComposeRule` (StandardTestDispatcher; advance/idle explicitly). On JVM use `RobolectricTestRunner` — `androidx.test.ext:junit` is not on the unit-test classpath. (`core/*/src/test`)

## Tooling & Workflow
