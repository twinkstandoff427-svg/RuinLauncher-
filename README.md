# RuinLauncher

A lightweight Android launcher shell for RuinStudio, with a blue/cyan interface intended for entry-level Android devices.

## Build an APK

1. Open the **Actions** tab.
2. Select **Build RuinLauncher APK**.
3. Press **Run workflow** on the `main` branch.
4. Open the completed run and download the `RuinLauncher-debug-apk` artifact.

Pushing changes to the Android app also triggers a build. The APK is a debug build and is not signed for Play Store release.

## Current functionality

- Native Android home screen with RuinLauncher branding.
- Play button attempts to open an already installed compatible PojavLauncher package.
- Link to the PojavLauncher project.
- Lightweight UI with no third-party Android UI libraries.

## Important limitations

This initial APK is a launcher **shell**, not a complete Minecraft distribution. It does not download Minecraft assets or game versions, manage accounts, install Java runtimes, or launch the game by itself. The Play button requires a compatible Minecraft launcher to already be installed. The original Horizon source archive has not yet been integrated into this build.

Performance depends on the phone, Minecraft version and settings; 60 FPS cannot be guaranteed on a Redmi 9A.
