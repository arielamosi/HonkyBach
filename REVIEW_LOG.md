# REVIEW_LOG.md — Colman Lost & Found (Assignment 2)

Real findings caught during code review, `./gradlew lintDebug`, and `aapt2` inspection of PR #1 (`a2/lost-found-app` → `main`), together with the fixes and rules added to `CLAUDE.md`.

## 1 · Missing `imePadding()` on edge-to-edge form screens
- **Generated:** `NewItemScreen` and `EditItemScreen` called `enableEdgeToEdge()` and passed only `Modifier.padding(innerPadding)` to `ItemFormContent`, relying on `android:windowSoftInputMode="adjustResize"`.
- **Why wrong:** Under `enableEdgeToEdge()`, legacy `adjustResize` does not resize the Compose content area and `Scaffold`'s `innerPadding` only covers system bars (not the keyboard). Opening the IME on lower fields covers the Location field and Save/Cancel/Delete buttons.
- **Found by:** PR #1 code review of `NewItemScreen.kt`, `EditItemScreen.kt`, and `ItemFormContent.kt`.
- **Fix:** Applied `Modifier.padding(innerPadding).consumeWindowInsets(innerPadding).imePadding()` before `verticalScroll` on both form screens, and removed unnecessary `adjustResize` from non-form Activities.
- **Rule:** `CLAUDE.md`, Compose & UI rules: edge-to-edge form screens must apply `consumeWindowInsets(innerPadding).imePadding()`.

## 2 · Non-atomic check-then-act and stale index update in `LostFoundRepository`
- **Generated:** `LostFoundRepository.update()` read `_items.value`, stored `existingIndex` outside `_items.update { ... }`, and then replaced `if (index == existingIndex)`. `add()`, `toggleReturned()`, and `delete()` also validated against `_items.value` before `_items.update`.
- **Why wrong:** Any concurrent or interleaved `add`/`delete` shifts indices so `update` can overwrite the wrong item, and two concurrent `add` calls with the same ID can both pass validation and crash `LazyColumn(key = { it.id })` with a duplicate-key exception.
- **Found by:** PR #1 code review of `LostFoundRepository.kt`.
- **Fix:** Moved lookup, duplicate-ID validation, and list transformation atomically inside `_items.update { current -> ... }` in all mutating methods, matching by `existing.id == originalId` instead of index, and added regression tests in `LostFoundRepositoryTest.kt`.
- **Rule:** `CLAUDE.md`, Kotlin rules: validate and transform `MutableStateFlow` state atomically inside a single `_state.update { ... }` block, matching items by ID rather than cached indices.

## 3 · Unescaped double quotes stripped by AAPT2 and unsaved text in delete dialog
- **Generated:** `delete_dialog_message` in `res/values/strings.xml` and `res/values-he/strings.xml` used unescaped `"%1$s"`, and `EditItemScreen` interpolated editable form state (`title.ifBlank { id }`) into the delete prompt.
- **Why wrong:** Android's XML resource compiler strips unescaped double quotes, and clearing both form fields before tapping Delete produced a blank item name in the confirmation dialog.
- **Found by:** `aapt2 dump resources` on `app-debug.apk` and PR #1 code review of `EditItemScreen.kt`.
- **Fix:** Escaped quotes as `\"%1$s\"` in both string files and passed `originalDisplayName` from the saved item in `EditItemActivity` into `EditItemScreen`.
- **Rule:** `CLAUDE.md`, Compose & UI rules: escape quotes (`\"`) in `strings.xml` and show saved item identity (not unsaved form text) in destructive confirmation dialogs.

## 4 · Checkbox row dropped toggleable semantics and 48dp touch target
- **Generated:** `ItemFormContent` rendered the returned-status row with `Checkbox(onCheckedChange = null)` inside a `Row` using `.clickable(role = Role.Checkbox)` and `padding(vertical = 4.dp)`.
- **Why wrong:** Using `.clickable` instead of `.toggleable` omits checked/unchecked state for TalkBack, and `Checkbox(onCheckedChange = null)` drops its 48dp minimum touch target, leaving the row ~32dp tall.
- **Found by:** PR #1 accessibility review of `ItemFormContent.kt`.
- **Fix:** Switched the row modifier to `.heightIn(min = 48.dp).clip(RoundedCornerShape(8.dp)).toggleable(value = isReturned, role = Role.Checkbox, onValueChange = onReturnedChange)`.
- **Rule:** `CLAUDE.md`, Compose & UI rules: use `.toggleable` with `heightIn(min = 48.dp)` for full-row checkbox controls.

## 5 · Android Lint warnings: `LocaleFolder` (`values-he`), `ModifierParameter`, and `ObsoleteSdkInt`
- **Generated:** Hebrew translations were placed in `res/values-he/`, `ItemFormContent` declared `modifier` after `onDeleteClick`, `Theme.kt` checked `Build.VERSION.SDK_INT >= Build.VERSION_CODES.S` despite `minSdk = 33`, and `ItemsListActivity` duplicated `android:label`.
- **Why wrong:** `./gradlew lintDebug` flagged `LocaleFolder` (AndroidX packages Hebrew under `iw` on API 33), `ModifierParameter` (Compose convention requires `modifier` as the first optional parameter), `ObsoleteSdkInt`, and `RedundantLabel`.
- **Found by:** Running `./gradlew lintDebug` during PR #1 review.
- **Fix:** Renamed `res/values-he` to `res/values-iw`, moved `modifier` before `onDeleteClick` in `ItemFormContent`, simplified `Theme.kt`, and removed the redundant `android:label` in `AndroidManifest.xml`.
- **Rule:** `CLAUDE.md`, Done means: `./gradlew lintDebug` must pass with zero code/resource warnings (use `res/values-iw/` for Hebrew and keep `modifier` as the first optional composable parameter).
