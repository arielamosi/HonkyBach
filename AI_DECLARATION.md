# AI_DECLARATION.md — Assignment 2 (Lost & Found)

**Course:** Mobile Application Development (681180) · Colman College  
**Assignment:** A2 — Lost & Found App, list  
**Students:**
- Ariel Amosi
- אלון גנות / Alon Ganot

## AI Tools Used
- **Gemini (Antigravity)** running in **T3 Code** was used to help draft `SPEC.md` and `CLAUDE.md`, scaffold the Android Gradle project from the course starter, implement the in-memory repository (`LostFoundRepository`), Material 3 theme, Compose screens, four Activities, `@ThemePreviews`, and unit tests (`LostFoundRepositoryTest`), as well as assist with code review, lint fixes, and repository documentation.

## How AI Output Was Verified
- Every file was reviewed against `SPEC.md`, `CLAUDE.md`, and the Colman 681180 Kotlin/Compose/Lifecycle checklists.
- Unit tests (`./gradlew test`) and debug builds (`./gradlew assembleDebug`) were executed and verified locally.
- Emulator end-to-end flows (list, toggle checkbox, add item, view details, edit all fields including ID, delete item, rotation) were tested manually.
- Real issues caught during review/testing are documented in `REVIEW_LOG.md`.

## Ownership Statement
We understand every file and line submitted in this repository and can explain it without the AI agent during the walkthrough.

> **Reminder before submission:** Submit the official course AI declaration form as required on the course hub.
