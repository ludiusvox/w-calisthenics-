# Soviet "W" Wave — Calisthenics & Street Jump Trainer

A hybrid workout app for the Soviet "W" Wave training protocol:

- **Web app (React + Vite + Tailwind)** — the main trainer: 5-set W-wave rep/RPE
  logging with rest timers for three routines:
  1. **Sandbag** — fixed-weight sandbag movements (deadlift, floor press, lunges,
     swings, burpee-to-clean, rows, plank pull-throughs, overhead press, deficit push-ups)
  2. **Bodyweight** — pattern-matched no-equipment equivalents using household leverage
  3. **Med Ball + Push-Up Bar** — dedicated upper-body session (overhead press, pike /
     bar / archer push-ups, chest pass, Russian twist, prone Y-T-W)
- **Native Android shell (Kotlin + Compose)** — `MainActivity` hosts the web app in a
  WebView; `StreetJumpActivity` is a native 60-foot street-grid hopscotch workout game
  with accelerometer jump detection, voice cues (TTS + pre-recorded audio), and a
  SQLite workout log.

## Web app

```bash
npm install
npm run dev        # dev server on :3000
npm run lint       # tsc --noEmit
npm run build      # production build to dist/
npm run sync:android  # build + copy dist/ into app/src/main/assets/
```

Set logging persists to `localStorage`; nothing leaves the device.

## Android app

```bash
./gradlew.bat :app:assembleDebug     # debug build
./gradlew.bat :app:assembleRelease   # release build (needs signing below)
```

### Release signing

Signing credentials are **not** in the repo. Copy `keystore.properties.example` to
`keystore.properties` (gitignored) and fill in real values:

```
storeFile=../../google-key.jks
storePassword=***
keyAlias=...
keyPassword=***
```

`app/build.gradle.kts` reads that file at configuration time. Never commit
`keystore.properties` or any `.jks`/`.keystore` file.

## Notes

- The WebView only loads bundled `file:///android_asset` content; the app declares no
  internet permission and makes no network calls.
- `StreetJumpActivity` jump detection uses the accelerometer with a tunable force
  threshold and cooldown (Data & DB tab), persisted in SharedPreferences.

## Releases

- **v1.0.1**: Initial release with full hybrid WebApp + Native Android Street Jump Game, sensor jump tracking, SQLite workout history, and GitHub release automation.
