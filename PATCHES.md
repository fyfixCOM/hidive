# Patches

> Generated from `patches-list.json` — **v1.0.0** (`main`) · **7 patches** across **1 app** · back to [README](README.md)

---

## HIDIVE (com.hidive.android)

**Supported versions:** `12.6.0`

| Patch | Details |
|---|---|
| **Always allow picture-in-picture** | Keeps picture-in-picture available even when the app's own player configuration turns it off, so leaving the app while a video plays keeps it in a floating window. PiP is still paused while casting, and the device must support it. |
| **Disable Braze marketing** | Puts Braze into offline mode at startup. Marketing events are no longer sent, promotional in-app messages and banners stop appearing, and push notifications delivered through Braze stop working. |
| **Disable analytics &amp; tracking** | Stops mParticle and AppsFlyer from starting, so sessions, installs and in-app events are no longer reported. Firebase and Google Analytics are covered by the 'Disable data collection' patch, and trackers that run inside the app's JavaScript bundle are not covered. |
| **Disable crash reporting** | Stops the Sentry SDK from initialising, so crash reports and breadcrumbs are no longer uploaded. This is off by default because crash reports are also what developers use to fix bugs. |
| **Disable data collection** | Switches off the Firebase Analytics, Firebase Performance and Google Analytics collection and consent flags in the app manifest, so automatic events, advertising IDs, consent signals and performance traces are no longer collected. Playback, sign-in and push messaging through Firebase are left alone. |
| **Disable player telemetry** | Stops the player's Conviva analytics plugin, so playback quality, viewer and ad measurements are no longer reported. |
| **Disable video ads** | Stops the player from loading client side video ads (Google IMA pre-roll, mid-roll and post-roll), so ad requests are never sent. Ads that the streaming server stitches into the video stream itself cannot be removed by any on-device patch. |

---
