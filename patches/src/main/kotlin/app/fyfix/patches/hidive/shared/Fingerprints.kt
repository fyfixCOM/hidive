package app.fyfix.patches.hidive.shared

import app.morphe.patcher.Fingerprint

/**
 * Fingerprints for HIDIVE 12.6.0.
 *
 * HIDIVE is a React Native app on top of the DICE "Doris" player and the
 * Vesper SDK. The UI lives in a Hermes bundle, but the player, the ad
 * extensions and every third party SDK are ordinary bytecode, and none of
 * those library classes are obfuscated. That is what these fingerprints
 * target.
 */
object Fingerprints {
    /**
     * Doris attaches every kind of ad extension here: Google IMA client side
     * (VOD and live), IMA DAI, AWS MediaTailor and Yospace. When the source
     * has no ad type the method already returns the dummy extension, so
     * forcing that return value removes all client side ad requests.
     */
    object DorisCreateExtensionFingerprint : Fingerprint(
        definingClass = "Lcom/diceplatform/doris/ui/DorisExtensionProvider;",
        name = "createExtension",
        returnType = "Lcom/diceplatform/doris/extension/ExoDorisExtension;",
        parameters = listOf(
            "Lcom/diceplatform/doris/ExoDoris;",
            "Lcom/diceplatform/doris/service/ServiceContainer;",
            "Lcom/diceplatform/doris/entity/Source;",
        ),
    )

    /**
     * The React Native layer passes the app's picture-in-picture setting
     * here, and it can be false. Forcing the argument to true keeps PiP
     * available without touching the cast handling in DorisGlue.
     */
    object SetPipEnabledFingerprint : Fingerprint(
        definingClass = "Lcom/vesper/sdk/android/ui/PlayerManagerConfigToggles;",
        name = "setPipEnabled",
        returnType = "V",
        parameters = listOf("Z"),
    )

    /**
     * MainApplication calls this reflectively on startup to start mParticle.
     */
    object MParticleInitFingerprint : Fingerprint(
        definingClass = "Lcom/imggaming/dicemobile/MParticleIntegration;",
        name = "initMParticle",
        returnType = "V",
        parameters = listOf(
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
        ),
    )

    /**
     * react-native-appsflyer starts the AppsFlyer SDK here. The promise of
     * initSdkWithPromise is resolved by callSdkInternal itself, so stubbing
     * this method does not leave the JavaScript side waiting.
     */
    object AppsFlyerStartSdkFingerprint : Fingerprint(
        definingClass = "Lcom/appsflyer/reactnative/RNAppsFlyerModule;",
        name = "startSdk",
        returnType = "V",
    )

    /**
     * Application.onCreate, used to put Braze into offline mode before
     * anything else runs.
     */
    object MainApplicationOnCreateFingerprint : Fingerprint(
        definingClass = "Lcom/imggaming/dicemobile/MainApplication;",
        name = "onCreate",
        returnType = "V",
    )

    /**
     * SentryInitProvider starts the SDK with this overload at process start,
     * because the manifest does not set io.sentry.auto-init to false.
     */
    object SentryAutoInitFingerprint : Fingerprint(
        definingClass = "Lio/sentry/android/core/SentryAndroid;",
        name = "init",
        returnType = "V",
        parameters = listOf(
            "Landroid/content/Context;",
            "Lio/sentry/ILogger;",
        ),
    )

    /**
     * react-native-sentry then initialises the native SDK again from
     * JavaScript with this overload and the app's options.
     */
    object SentryInitFingerprint : Fingerprint(
        definingClass = "Lio/sentry/android/core/SentryAndroid;",
        name = "init",
        returnType = "V",
        parameters = listOf(
            "Landroid/content/Context;",
            "Lio/sentry/Sentry\$OptionsConfiguration;",
        ),
    )

    /**
     * The player resolves the skip marker that covers the current position
     * and hands it to this method. It runs on every position update, but
     * only reaches its show branch when a different marker becomes active,
     * which is where the skip button appears.
     */
    object SetActiveMarkerFingerprint : Fingerprint(
        definingClass = "Lcom/diceplatform/doris/ui/view/components/shared/skipmarker/base/BaseSkipMarkerView;",
        name = "setActiveMarker",
        returnType = "V",
        parameters = listOf("Ljava/lang/Object;"),
    )
}
