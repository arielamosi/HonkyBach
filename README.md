# Colman Lost & Found — Assignment 2

**Course:** Mobile Application Development (681180) · Colman College  
**Assignment:** A2 — Lost & Found App, list  
**Authors:** Ariel Amosi & אלון גנות (Alon Ganot)

## Overview
An Android Lost & Found board built with **Kotlin**, **Jetpack Compose**, and **Material 3** (no XML layouts).

### Screens (four separate Activities navigated with explicit `Intent`s)
1. **Items List (`ItemsListActivity`)**: `LazyColumn` showing each item's static picture, title, ID, and returned checkbox. Tapping the checkbox toggles returned status; tapping a row opens Item Details; tapping `+` opens New Item.
2. **New Item (`NewItemActivity`)**: Form to report a new item (title, ID, contact phone, location, returned status) using one static project picture.
3. **Item Details (`ItemDetailsActivity`)**: Shows all fields of the selected item and opens Edit Item. Automatically updates if the item's ID changes in Edit, or closes cleanly if the item is deleted.
4. **Edit Item (`EditItemActivity`)**: Edit every field (including the ID) or delete the item with confirmation.

### Data Model
All items live in memory inside `LostFoundRepository`, owned by `LostFoundApplication` (an `Application` subclass), and reset when the app process closes.

## Prerequisites
- Android Studio with Android SDK installed
- JDK 17+ (or Android Studio's embedded JBR)
- An Android Emulator or device running **API 33+**

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/arielamosi/HonkyBach.git
   cd HonkyBach
   ```
2. Open the project in Android Studio (which creates `local.properties` automatically) or set `ANDROID_HOME` to your Android SDK path.
3. Build the debug APK from the terminal:
   ```bash
   ./gradlew assembleDebug
   ```
4. Run unit tests:
   ```bash
   ./gradlew test
   ```
5. Run the `app` configuration on an emulator (API 33+) or physical Android device.

## Screen Recording (1–3 minutes)
- **Video link:** [Watch Assignment 2 Demo (Google Drive)](https://drive.google.com/file/d/155aupqXREAN4dHk0Jb1ISNbPTB77lPOy/view?usp=sharing)

## Project Documents
- `SPEC.md` — Specification (committed before code)
- `CLAUDE.md` — Agent rules and project conventions
- `REVIEW_LOG.md` — Real findings caught during review and testing
- `AI_DECLARATION.md` — Course AI use declaration
