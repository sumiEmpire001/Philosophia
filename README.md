# Philosophia — Daily Wisdom

Native Java Android app (Android 10+). One quote each day, four-stage multiple-choice recall, floating quizzes, quote origin and biography, save/share PNG, adjustable reminders.

Build: JDK 17, Android SDK 35, Gradle 8.9. Run bash tests/test-engine.sh and gradle :app:assembleDebug. Debug APK: app/build/outputs/apk/debug/app-debug.apk. The Actions workflow uploads it as an artifact.

Enable display over other apps and optional Usage Access in Settings, choose schedule, then enable monitoring. Popups are always dismissible. No cloud service is needed. After reboot or force-stop, reopen and enable monitoring. Android background restrictions and battery management can affect reminders; app detection is best-effort. Sensitive app exclusions are not comprehensive. Device testing is required.

Version 1.0.0 includes 1,000 distinct offline quotations from 26 thinkers. The expanded corpus adapts the Sagius English catalog (https://sagius.app, https://github.com/gmalmeida/philosopher-quotes), licensed CC BY 4.0 (https://creativecommons.org/licenses/by/4.0/). Changes: filtering, deduplication, author biographies, reflection prompts and quiz blanks. The catalog claims public-domain originals; individual translations and original work attributions have not been independently verified. Unverified original sources are explicitly identified. The app uses debug signing; a separately generated debug key may require uninstalling the previous version, which clears local progress. The 1.0.0 APK must be independently tested on-device.
