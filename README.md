# Philosophia — Daily Wisdom

Native Java Android app (Android 10+). One quote each day, four-stage multiple-choice recall, floating quizzes, quote origin and biography, save/share PNG, adjustable reminders.

Build: JDK 17, Android SDK 35, Gradle 8.9. Run bash tests/test-engine.sh and gradle :app:assembleDebug. Debug APK: app/build/outputs/apk/debug/app-debug.apk. The Actions workflow uploads it as an artifact.

Enable display over other apps and optional Usage Access in Settings, choose schedule, then enable monitoring. Popups are always dismissible. No cloud service is needed. After reboot or force-stop, reopen and enable monitoring. Android background restrictions and battery management can affect reminders; app detection is best-effort. Sensitive app exclusions are not comprehensive. Device testing is required.

Version 1.0.0 includes 1,000 distinct offline quotations from 26 thinkers. The expanded corpus adapts the Sagius English catalog (https://sagius.app, https://github.com/gmalmeida/philosopher-quotes), licensed CC BY 4.0 (https://creativecommons.org/licenses/by/4.0/). Changes: filtering, deduplication, author biographies, reflection prompts and quiz blanks. The catalog claims public-domain originals; individual translations and original work attributions have not been independently verified. Unverified original sources are explicitly identified. The app uses debug signing; a separately generated debug key may require uninstalling the previous version, which clears local progress. The 1.0.0 APK must be independently tested on-device.

Version 1.0.1 uses a separate application ID to avoid old package signing conflicts. The old application may remain installed, but disable its reminder monitor to avoid duplicate notifications. Progress is independent. CI caches the debug signing key for best-effort continuity; this is not production signing and cache eviction can require another clean install.

Version 1.2.0: Today is read-only; the first floating popup presents the quote, and each subsequent quiz is gated by a persisted due timestamp. Settings offers a real overlay diagnostic that does not change learning progress. Overlay permission and OS restrictions still apply. Test signing is best-effort via CI cache.

Version 1.3.0 retains the package ID and existing SharedPreferences; adds 30 original educational concept cards, daily practical prompts, favorites, private daily reflections and answer statistics. The release pipeline blocks publication unless signing certificates match v1.2.0. Concept review currently occurs in optional all-day mode after the four daily quote questions. Production Play signing remains separate.

1.4.0: six timed stages including definition and scenario; adaptive option count, review gaps 1/3/7/14/30 days on success, 12 schools, 8 scenarios, system TTS, achievements and user-selected JSON backup/restore. Existing quote order and package ID preserved. Backups contain private plaintext journal data. Speech requires installed English TTS voice. Update release blocked if certificate differs from 1.2.0.

## Update signing recovery
The 1.2.0 public APK certificate SHA-256 is 57f4746487424516ad0aaca8c1052119674390b98144fa27a03915064b8e5310. GitHub logs show the original debug-keystore cache was not saved. Do not generate a replacement key and represent it as an update. If the original keystore is recovered, configure repository Actions secrets PHILOSOPHIA_KEYSTORE_BASE64, PHILOSOPHIA_STORE_PASSWORD, PHILOSOPHIA_KEY_ALIAS and PHILOSOPHIA_KEY_PASSWORD via GitHub settings. The workflow verifies the previous APK signature and suppresses APK upload and publication on mismatch. No private signing key belongs in Git or chat. If the original is unrecoverable, a separately authorized migration and permanent new signing key are required. The public certificate alone cannot recover the private key.

1.4.1: user-authorized fresh-install Academy test edition, package com.anempire.philosophia.academy. Independent progress; no old app uninstall required. Dedicated test key cached at an explicit path. Cache is not permanent production signing. Older package signing recovery remains unresolved.
