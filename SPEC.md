# SPEC.md — Colman Lost & Found (Assignment 2)

**Course:** Mobile Application Development (681180) · Colman College  
**Assignment:** A2 — Lost & Found App, list (starts the app that A3 and A4 extend)

## Goal
A simple campus Lost & Found board where students can view reported items, report new items, inspect item details, edit any field (including the item ID), toggle returned status, and delete items.

## Users
Colman College students who lose or find items on campus.

## Data Model
Each reported item has:
- **Title** (required, non-blank)
- **ID** (required, non-blank, unique across items)
- **Contact phone** (phone number of the reporter/contact)
- **Location** (where the item was lost or found)
- **Returned status** (`Boolean`, defaults to `false`)
- **Picture** (one static project image used for every item)

All items live in an **in-memory model** preloaded with sample items so the list is immediately usable. Data resets when the app process closes.

## Must Have
1. **Items List screen** (launcher screen):
   - Displays all reported items in a scrollable `LazyColumn`.
   - Each row displays the item's static picture, title, ID, and a checkbox for its returned status.
   - Tapping the checkbox immediately toggles the item's returned status without opening the details screen.
   - Tapping a row opens the **Item Details** screen for that item.
   - Provides a clear action (Floating Action Button) to open the **New Item** screen.
   - Shows a clear empty state when all items are deleted.
2. **New Item screen**:
   - Displays the static item picture used for every item.
   - Form fields for Title, ID, Contact Phone, Location, and Returned status.
   - Validates that Title and ID are non-blank and that ID does not duplicate an existing item.
   - Saving adds the new item to the in-memory model and returns to the Items List, where the new item appears immediately.
   - Cancel / Back closes the screen without saving.
3. **Item Details screen**:
   - Displays the selected item's picture, title, ID, contact phone, location, and returned status.
   - Provides an **Edit** action that opens the **Edit Item** screen for this item.
   - When returning from Edit after an update (even if the item's ID changed), immediately shows the updated item data.
   - When returning from Edit after a delete, closes itself so the user lands back on the Items List.
4. **Edit Item screen**:
   - Displays the static picture and pre-filled form fields for every item field: Title, ID, Contact Phone, Location, and Returned status.
   - Every field is editable, **including the ID**.
   - Validates that Title and ID are non-blank and that a changed ID does not collide with another item's ID.
   - **Save** updates the item in place in the in-memory model and returns to Item Details.
   - **Delete** removes the item from the in-memory model and returns to the Items List.
   - **Cancel / Back** discards unsaved edits and returns to Item Details.

## Technical Constraints (from A2 Brief)
- Four separate Activities, navigated with explicit `Intent`s.
- Items list rendered with `LazyColumn`.
- In-memory model only (no database or persistence).
- Jetpack Compose + Material 3 only (no XML layouts).
- Supports English and Hebrew (RTL-safe layout).

## Out of Scope (A2)
- Camera or gallery photo picking (uses one static picture for all items)
- Persistent storage (Room, DataStore, files)
- Navigation Compose / single-Activity architecture (A3)
- Firebase Auth, Firestore, Cloud Storage, or network calls (A4)
- Location/GPS or device sensors

## Done When
- `./gradlew assembleDebug` and `./gradlew test` pass on a clean clone.
- Unit tests verify add, duplicate-ID rejection, toggle returned, update (including changing ID), and delete.
- All four screens work smoothly on an emulator, including rotating screens and editing an item's ID.
- Both partners can explain every file and line without the agent.
