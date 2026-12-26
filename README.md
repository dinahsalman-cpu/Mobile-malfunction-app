# Phone Malfunction Prank

A harmless Android visual-effects prank. It displays a clearly labelled **PRANK SIMULATION** for two minutes, then closes automatically. A parent can end it earlier using the parent PIN.

## Safety
- Visual-only graphics; no screen, touch, settings, files, calls, or device functions are altered.
- The simulation disclosure remains visible.
- Automatic two-minute exit.
- Parent exit PIN is `2468` by default. Change `PARENT_PIN` in `MainActivity.java` before building.

## Build
Open this project in Android Studio, or run `gradle assembleDebug` with JDK 17 and Gradle 8.9. GitHub Actions builds a debug APK on each push to `main` and uploads it as an Actions artifact.

Package: `com.salman.prankmalfunction`
