# Philosophia — Daily Wisdom

Native Java Android prototype (Android 10+). One quote each day, four-stage recall, floating quizzes, quote origin and biography, save/share PNG, adjustable reminders.

Build: JDK 17, Android SDK 35, Gradle 8.9. Run bash tests/test-engine.sh and gradle :app:assembleDebug. Debug APK: app/build/outputs/apk/debug/app-debug.apk. The Actions workflow uploads it as an artifact.

Enable display over other apps and optional Usage Access in Settings, choose schedule, then enable monitoring. Popups are always dismissible. No cloud service is needed. After reboot or force-stop, reopen and enable monitoring. Android background restrictions and battery management can affect reminders; app detection is best-effort. Sensitive app exclusions are not comprehensive. Device testing is required.

Six sourced starter quotes, not the intended 1,000-quote collection. Debug signing is intended for testing; Android build and device behavior have not yet been verified.
