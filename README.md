# HIDIVE patches for Morphe

Morphe patches for the [HIDIVE](https://www.hidive.com) anime streaming app (`com.hidive.android`).

They remove client side video ads, keep picture-in-picture available, skip intros and credits
automatically, and switch off the analytics, attribution, marketing and crash reporting SDKs
that the app starts itself.

This project is not affiliated with HIDIVE, AMC Networks, or the Morphe project.

## Add to Morphe

<a href="https://morphe.software/add-source?github=fyfixCOM/hidive">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

Or add the repository by hand in Morphe Manager: `https://github.com/fyfixCOM/hidive`

## Patches

| Patch | Default | What it does |
|---|---|---|
| Disable video ads | On | The player never attaches an ad extension, so Google IMA pre-roll, mid-roll and post-roll ads are never requested. |
| Always allow picture-in-picture | On | The player keeps PiP on even when the app's own configuration turns it off. PiP is still paused while casting. |
| Auto-skip intro & credits | On | The player's skip button is triggered as soon as it appears, for intros, credits and recaps. The marker types can be chosen in the patch options. |
| More playback speeds | On | 2x and 3x are added to the speed selector in the player settings, which the app limits to 0.5x, 1x and 1.5x. |
| Disable analytics & tracking | On | mParticle and AppsFlyer are never started, so sessions, installs and in-app events are not reported. |
| Disable data collection | On | The Firebase Analytics, Firebase Performance and Google Analytics collection flags in the manifest are switched off. |
| Disable player telemetry | On | The player's Conviva plugin is stubbed, so playback quality and ad measurements are not reported. |
| Disable Braze marketing | On | Braze is put into offline mode at startup, so promotional in-app messages and banners stop appearing and Braze push notifications stop working. |
| Disable crash reporting | Off | The Sentry SDK is not initialised, so crash reports and breadcrumbs are not uploaded. |
| Enable nerd stats | Off | The developer section hidden in the player settings is shown, which adds a switch for a live playback statistics overlay. |

## How to use

1. Install [Morphe Manager](https://morphe.software) and add this repository as a patch source.
2. Download HIDIVE **12.6.0** yourself. An `.apkm` bundle or a universal `.apk` both work.
3. Select the bundle in Morphe Manager, choose the patches and patch.
4. Install the patched app. It keeps the original package name, so the unpatched app has to be
   uninstalled first.

## What these patches cannot do

- **Server stitched ads.** If HIDIVE serves a stream with ads already stitched into it (SSAI),
  those ads are part of the video and no on-device patch can remove them.
- **Premium content.** The subscription check happens on HIDIVE's servers, so nothing here unlocks
  paid episodes or features.
- **React Native UI.** HIDIVE draws its screens with a Hermes bytecode bundle. Tabs, banners and
  the shop are rendered there, so they are not touched by these patches. Only the promotional
  pop-ups that Braze renders natively are removed.
- **Trackers inside the bundle.** Analytics that run in the JavaScript bundle instead of a native
  SDK are not covered.

## Development

The patches are built on the [Morphe patches template](https://github.com/MorpheApp/morphe-patches-template)
and target HIDIVE 12.6.0.

```bash
# Requires JDK 21 and a GitHub token with read:packages in GITHUB_ACTOR and GITHUB_TOKEN.
./gradlew buildAndroid
# The bundle is written to patches/build/libs/patches-*.mpp
```

Every hook targets a library class that is not obfuscated: the DICE Doris player, the Vesper SDK,
the app's own `MainApplication`, and the React Native bridge classes of the SDKs. Because of that
the patches also accept other app versions as an experimental target.

## License

GPLv3. See [LICENSE](LICENSE) and [NOTICE](NOTICE).

The patches modify a copy of the app that you supply yourself. This repository does not host or
redistribute HIDIVE or any part of it. Use the patches on your own devices and accounts, and at
your own risk.
