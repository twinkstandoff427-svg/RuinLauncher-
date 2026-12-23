# RuinLauncher

RuinLauncher is an original Android project by RuinStudio. It does not embed or invoke PojavLauncher.

## Current alpha

- Native Android interface with RuinStudio branding.
- Version preference selector (local preference only).
- Local performance preference controls for render distance and memory budget.
- No third-party Android UI libraries.
- Minimum Android version: Android 6.0 (API 23).

## Important status

This is an original launcher foundation, **not yet a Minecraft Java runtime**. It currently does not download game versions/assets, authenticate accounts, bundle a Java runtime, render Minecraft, or launch a game. Version and performance settings are saved locally and are not applied to Minecraft yet.

A real Java Edition runtime requires a compatible Java runtime, game assets/libraries, account authentication, and a supported graphics backend. Those parts will be designed and implemented as separate components and tested on actual devices. No FPS target is promised before that work is complete.

## Build APK in GitHub Actions

1. Open the **Actions** tab.
2. Select **Build RuinLauncher APK**.
3. Choose **Run workflow** on `main`.
4. Open the completed run and download `RuinLauncher-debug-apk`.

The debug APK is for testing and is not a Play Store release build.
