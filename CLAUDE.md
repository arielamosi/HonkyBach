# CLAUDE.md — Colman Lost & Found (Assignment 2)

Android app for Colman College 681180 (Assignment 2). The spec is `SPEC.md`. Read it before writing code.

## Stack
- Kotlin 2.x, Jetpack Compose, Material 3. One module: `:app`.
- Versions and dependencies live only in `gradle/libs.versions.toml`.
- Keep the codebase simple so both partners can explain every line without an agent.

## Commands
- Build debug APK: `./gradlew assembleDebug`
- Run unit tests: `./gradlew test`
- Run Android Lint: `./gradlew lintDebug`

## Architecture (A2)
- Four separate `ComponentActivity` screens navigated with explicit `Intent`s:
  1. `ItemsListActivity` (launcher)
  2. `NewItemActivity`
  3. `ItemDetailsActivity`
  4. `EditItemActivity`
- Shared in-memory state lives in `LostFoundRepository`, owned by `LostFoundApplication` (`Application` subclass) — never in a global mutable `object` singleton.
- `LostFoundRepository` keeps private mutable state (`MutableStateFlow`) and exposes a read-only `StateFlow<List<LostFoundItem>>`, plus pure Kotlin methods (`add`, `update`, `delete`, `toggleReturned`, `findById`) that are easy to unit test with zero Android dependencies.
- Keep Activities thin: read Intent extras, observe repository state, launch explicit Intents, and delegate UI to stateless/hoisted screen composables.
- Preserve in-progress form state across rotation using `rememberSaveable`.

## Kotlin rules
- No `!!` and no `lateinit`. Handle nulls explicitly or fix the type.
- Models are `data class`; operation outcomes/states are `sealed interface` / `sealed class`.
- Errors are returned as typed values (or specific exceptions), never swallowed in `catch (e: Exception)`.
- No `GlobalScope`, `runBlocking`, or raw `Thread`.
- No scope-function soup (do not nest `let`/`run`/`apply`/`with`).
- No mutable shared state in `object` singletons.
- Validate and transform `MutableStateFlow` state atomically inside a single `_state.update { ... }` block, matching items by ID rather than cached indices.
- Descriptive names for files, classes, variables, functions, and composables. No single-letter names except loop indices.

## Compose & UI rules
- Jetpack Compose + Material 3 only.
- `LazyColumn` must pass stable, unique keys (`key = { it.id }`).
- Hoist state out of reusable composables: pass state down and event lambdas up, with `modifier: Modifier = Modifier` as the first optional parameter.
- Edge-to-edge form screens must apply `consumeWindowInsets(innerPadding).imePadding()` before `verticalScroll`.
- Use `.toggleable` with `heightIn(min = 48.dp)` for full-row checkbox controls, and use clickable Material card overloads (`ElevatedCard(onClick = ...)`).
- All user-visible strings belong in `res/values/strings.xml` and `res/values-iw/strings.xml` (no hardcoded user-facing strings in Kotlin; escape literal quotes as `\"`).
- Show saved item identity (not unsaved form text) in destructive confirmation dialogs.
- Use `start`/`end` padding and arrangement, never `left`/`right`, so Hebrew RTL works properly.
- Use Material 3 theme colors (brand light/dark schemes, no dynamic color), typography, shapes (`MaterialTheme.shapes`), and spacing (`MaterialTheme.spacing`); no `Color(0x…)`, `…sp`, `RoundedCornerShape(…)`, or invented spacing `.dp` literals outside `ui/theme/`.
- Cap content width to `ContentMaxWidth` (`600.dp`) and center it on wide screens / tablets.
- Every screen composable has `@ThemePreviews` (`ui/preview/ThemePreviews.kt`) covering light, dark, Hebrew, 200% font scale, 320 dp phone, and tablet.

## Lifecycle rules
- Every register has its matching unregister (`LifecycleStartEffect` / `onStopOrDispose`).
- Never store an `Activity`, `Context`, or `View` in a long-lived object or repository.
- Current Android APIs only (no deprecated `startActivityForResult` on `Activity`; use Activity Result APIs).
- Nothing slow on the main thread.

## Never
- XML layouts, Views, Fragments, AppCompat, DataBinding, or Material 2 components.
- Hardcoded dependency versions or hardcoded UI strings.
- Anything outside `SPEC.md`: no Room, DataStore, Navigation Compose, Firebase, network libraries, camera/gallery pickers, location, or extra permissions.
- Secrets, keys, `google-services.json`, or `local.properties` in git.
- Never commit, push, or tag unless explicitly asked. Never rewrite git history.

## Done means
- `./gradlew assembleDebug`, `./gradlew test`, and `./gradlew lintDebug` pass cleanly with zero code/resource lint warnings.
- Unit tests assert real behavior and would fail if the logic were broken.
- Every changed file and the reason for it is listed clearly.
- Any real agent mistake caught during review is recorded in `REVIEW_LOG.md`.

## When unsure
Ask. Do not guess.
