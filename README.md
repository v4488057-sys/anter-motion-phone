# AnterMotion Phone

Android video editor & motion graphics tool: layers on a timeline, keyframes with easing curves, effects, text, audio, export to MP4/MOV/MKV/WebM/GIF.

A personal fork of the upstream editor with a new name, violet accent, own signing key and release pipeline. No ads, no accounts, no subscriptions.

## Get it

Grab the latest APK from [Releases](../../releases). It's signed with the project's release key, so in-app updates work out of the box.

- Package: `app.anter.motion`
- Android 13+ (minSdk 33), arm64-v8a
- Needs Vulkan 1.1 or OpenGL ES 3.0

## Build

No local Android toolchain needed — CI does everything. Push to `phone` or run the `anter-release` workflow manually: it builds Skia + the native engine, runs `:app:assembleFossRelease`, signs the APK and uploads it to Releases.

## Credits & license

Apache License 2.0 — see `LICENSE` and `NOTICE`.

Forked from [AbsentMotion](https://github.com/Comett1225/AbsentMotion) (Apache-2.0) by the AbsentMotion authors. Modified version, not affiliated with or endorsed by them. Third-party licenses live in `THIRD_PARTY_NOTICES.md` and in the app under About → Licenses.
