# Phone Malfunction Prank

A small Android app for a **clearly disclosed, visual-only phone update demonstration**.

## Current experience
- Android-inspired update screen with a circular progress indicator.
- Status text changes through several simulated stages.
- Fixed two-minute demonstration with automatic completion.
- Visible "SIMULATION — NOT A REAL ANDROID UPDATE" disclosure.
- Parent-controlled exit button (default PIN: `2468`).
- Offline; no network, storage, or overlay permissions.

## Safety boundaries
- This is an ordinary app screen, not an operating-system screen.
- Android Back/Home navigation and emergency controls remain available.
- It does not intercept system buttons, hide navigation, pin the app, lock the device, or run over other apps.
- It does not install updates, alter settings, access private data, or modify the device.
- The disclosure remains visible throughout the demo.

## Build
Open in Android Studio and run `./gradlew assembleDebug`. GitHub Actions builds a debug APK on pushes to `main`.

## Reference and attribution
The interface direction was informed by the public project descriptions for [FakeSystemUpdate](https://github.com/nasimstg/FakeSystemUpdate) and [Fake Screen](https://github.com/ShizukuIchi/fake-screen). Their code/assets have not been copied. FakeSystemUpdate describes itself as proprietary, so this project uses an independently written implementation.
