# Epilog (fit.epilog.app) – reverse engineering notes

Own app, source lost; rebuilt from the APK pulled via adb.

- App: fitness tracker, React Native (Hermes bytecode v96), Android pkg `fit.epilog.app`.
- `app.decompiled.js` (here): hermes-dec output of `index.android.bundle` (~2M lines, 51,974 functions). Locals are registers (`r3`), no comments/TS; property names, routes and strings are intact. Mostly libs; grep app strings (`Epilog*`, `/user/`, `/auth/`) to find app code.
- `../decompiled/sources/fit/epilog/app/`: jadx Java of native modules (`EpilogPrivatePhotosModule`, `EpilogSyncFlushWorker`, `EpilogPhotoProvider`, `EpilogThemeModule`, `EpilogAppIconModule`, `EpilogBackgroundSyncModule`, `EpilogMonotonicClockModule`, `EpilogNetworkEnvironmentModule`). Many `MainActivity<Name>` aliases = alternative app icons.
- `../decompiled/resources/`: manifest, assets, fonts. APKs in `../apk/`.
- Backend: `https://api.epilog.fit` (`/auth/*`, `/user/profile`, `/user/checkin/*`, `/user/coach/*`, `/user/premium-codes/redeem`, `/user/auth/subscription/sync`).
- Services: RevenueCat, PostHog, Sentry, Paddle. Libs: reanimated, MMKV, react-navigation, react-native-paper, svg, netinfo.
- Domain: workouts, programs (`EpilogProgramsSheet`), folders (`EpilogFolders`), coach chat, check-ins, Apple Watch bridge (`EpilogWatch*`, live HR).
- Tools: jadx 1.5.7 and hermes-dec (`hbc-decompiler`, `hbc-disassembler`), installed in the session scratchpad.
- Goal: rewrite as clean TypeScript (Expo/RN) screen by screen; the output can't be recompiled as is.
