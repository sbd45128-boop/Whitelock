# WHITELOCK Android Project

A starter Android app branded WHITE444 / WHITELOCK.

## Build
1. Open this folder in Android Studio (a recent version).
2. Allow Gradle sync and install the Android SDK requested by the project.
3. Select Build > Build Bundle(s) / APK(s) > Build APK(s).
4. The debug APK is normally created at `app/build/outputs/apk/debug/app-debug.apk`.

## Scope and limitations
- The DPI calculator is a math helper; it does not change Android or game sensitivity.
- USB test counts input events delivered to the app. Android does not expose a universal, reliable hardware polling-rate API to ordinary apps.
- Device info reads available RAM and Android version. It does not tune kernel timers or clear standby memory.
- Profiles are stored locally on-device. No cloud account or sync is included.
- No game files, game memory, aim behavior, or anti-cheat protected components are modified.
