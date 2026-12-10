package app.rimixyz.patches.thecatapult2

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_THECATAPULT2
import app.rimixyz.patches.shared.verifyTarget

/**
 * Concede o efeito do produto pago `buy_noads` bloqueando a ponte Java do
 * plugin MAX. A flag IL2CPP `status_noads` é a autorização local; os quatro
 * estáticos abaixo são o ponto estável onde criação/carga/exibição de
 * interstitial e banner cruzam para o DEX.
 *
 * Não tocar em `loadRewardedAd`/`showRewardedAd`: rewarded é opt-in e segue
 * ativo também na conta paga.
 */
@Suppress("unused")
val removeAdsInTheCatapult2Patch = patch(
    name = "Remove ads",
    description = "Removes interstitial and banner ads, granting the local effect of the paid remove-ads purchase. Rewarded ads are untouched.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_THECATAPULT2)

    execute {
        verifyTarget(COMPATIBILITY_THECATAPULT2)

        LoadInterstitialFingerprint.method.returnEarly()
        ShowInterstitialFingerprint.method.returnEarly()
        LoadBannerFingerprint.method.returnEarly()
        ShowBannerFingerprint.method.returnEarly()
    }
}
