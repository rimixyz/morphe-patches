package app.rimixyz.patches.thecatapult2

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string

/**
 * Fingerprints ancoradas no base.apk de com.byv.TheCatapult2 8.3.7 (247),
 * SHA-256 81367F4660215A6D3CB49470F80896B0700DAE12DC76D1B72870E699C2F21537.
 *
 * Os quatro métodos são estáticos do plugin AppLovin MAX (Max-Unity-8.6.2)
 * e têm overload único. Os literais de log inlinados no guard de inicialização
 * confirmam o corpo neste build (REA/JADX). Sem PairIP: DEX legível.
 */
internal object LoadInterstitialFingerprint : Fingerprint(
    definingClass = "Lcom/applovin/mediation/unity/MaxUnityPlugin;",
    name = "loadInterstitial",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
    isStatic = true,
    filters = listOf(
        string("LoadInterstitial"),
    ),
)

internal object ShowInterstitialFingerprint : Fingerprint(
    definingClass = "Lcom/applovin/mediation/unity/MaxUnityPlugin;",
    name = "showInterstitial",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;"),
    isStatic = true,
    filters = listOf(
        string("ShowInterstitial"),
    ),
)

internal object LoadBannerFingerprint : Fingerprint(
    definingClass = "Lcom/applovin/mediation/unity/MaxUnityPlugin;",
    name = "loadBanner",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
    isStatic = true,
    filters = listOf(
        string("LoadBanner"),
    ),
)

internal object ShowBannerFingerprint : Fingerprint(
    definingClass = "Lcom/applovin/mediation/unity/MaxUnityPlugin;",
    name = "showBanner",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
    isStatic = true,
    filters = listOf(
        string("ShowBanner"),
    ),
)
