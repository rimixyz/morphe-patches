package app.rimixyz.patches.thecatapult2

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_THECATAPULT2
import app.rimixyz.patches.shared.verifyTarget
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Recompensas de anúncio recebidas sem assistir ao anúncio.
 *
 * A versão anterior substituía o tail de `AppLovinMaxADS.ShowRewardVideo`
 * por uma chamada direta a `GamePurchaseManager.RewardVideoCompleted`, mas
 * os 12 words ocupavam também o bloco de retorno antecipado ("rewarded não
 * pronto") logo abaixo: o `tbz` de not-ready aterrissava no meio do patch
 * (restores pulados, `ret` virado NOP) e chamava `RewardVideoCompleted`
 * com `this` nulo. Além disso, pular o anúncio pulava também o callback
 * `RewardEarned` que limpa o delegate da UI.
 *
 * Correção — replicar o completion legítimo em vez de só o grant:
 * 1. Entrada de `ShowRewardVideo` vira tail-call para `b__66_0` (o handler
 *    real de `OnRewardedAdReceivedRewardEvent`), que chama
 *    `RewardVideoCompleted`, invoca o delegate `RewardEarned` (limpa o
 *    callback one-shot da UI) e roda o helper pós-reward.
 * 2. `RewardVideoIsLoaded` retorna sempre `true`, liberando os gates de
 *    `RewardRequest`/`Check*` e das telas mesmo sem fill de rede.
 * 3. `CheckDonationAdStatus` ignora o timer de rewarded (retorna `true`
 *    quando o anúncio está "carregado" pelo item 2).
 *
 * `loadRewardedAd` não é alterado no DEX: o anúncio continua carregando
 * nos bastidores e pode ser assistido normalmente por quem quiser.
 * Words e VAs validados por capstone no libil2cpp.so exato de 8.3.7.
 */
@Suppress("unused")
val instantAdRewardsInTheCatapult2Patch = patch(
    name = "Instant ad rewards",
    description = "Claims rewarded ad bonuses instantly without watching the ad. Loading of rewarded ads is unchanged.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_THECATAPULT2)

    execute {
        verifyTarget(COMPATIBILITY_THECATAPULT2)

        val soFile = resourceFile("lib/arm64-v8a/libil2cpp.so")
        val bytes = soFile.readBytes()
        claimRewardsInstantly(bytes)
        soFile.writeBytes(bytes)
    }
}

private data class RewardSite(val va: Long, val expected: IntArray, val patched: IntArray)

// ShowRewardVideo @0x1DB4B44: str d8,[sp,#-0x30]! -> b b__66_0(0x1DB5D00)
private val ENTRY_OLD = intArrayOf(0xFC1D0FE8.toInt())
private val ENTRY_NEW = intArrayOf(0x1400046F.toInt())

// RewardVideoIsLoaded tail @0x1DB3E78: mov x1,xzr ; ldr x30,[sp],#0x20 ; b IsReady
// -> mov w0,#1 ; ldr x30,[sp],#0x20 ; ret
private val LOADED_OLD = intArrayOf(0xAA1F03E1.toInt(), 0xF84207FE.toInt(), 0x1462C5CE.toInt())
private val LOADED_NEW = intArrayOf(0x52800020.toInt(), 0xF84207FE.toInt(), 0xD65F03C0.toInt())

// CheckDonationAdStatus @0x23951F4: eor w8,w0,#1 -> mov w8,#1 (ignora o timer)
private val DONATION_OLD = intArrayOf(0x52000008.toInt())
private val DONATION_NEW = intArrayOf(0x52800028.toInt())

private val REWARD_SITES = listOf(
    RewardSite(0x1DB4B44L, ENTRY_OLD, ENTRY_NEW),
    RewardSite(0x1DB3E78L, LOADED_OLD, LOADED_NEW),
    RewardSite(0x23951F4L, DONATION_OLD, DONATION_NEW),
)

private fun claimRewardsInstantly(bytes: ByteArray) {
    val buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
    check(bytes.size >= 64 && buf.get(4).toInt() == 2 && buf.get(5).toInt() == 1) {
        "TheCatapult2: libil2cpp.so não é ELF64 LE"
    }

    val phOff = buf.getLong(32)
    val phEntSize = buf.getShort(54).toInt()
    val phNum = buf.getShort(56).toInt()

    data class Segment(val offset: Long, val vaddr: Long, val fileSize: Long)

    val segments = (0 until phNum).mapNotNull { i ->
        val p = (phOff + i * phEntSize).toInt()
        if (buf.getInt(p) == 1) {
            Segment(buf.getLong(p + 8), buf.getLong(p + 16), buf.getLong(p + 32))
        } else {
            null
        }
    }
    check(segments.isNotEmpty()) { "TheCatapult2: PT_LOAD não encontrado no libil2cpp.so" }

    for (site in REWARD_SITES) {
        val segment = segments.firstOrNull { site.va in it.vaddr until it.vaddr + it.fileSize }
            ?: error("TheCatapult2: VA 0x${site.va.toString(16)} fora dos segmentos carregáveis")
        val offset = (segment.offset + (site.va - segment.vaddr)).toInt()
        check((0 until site.expected.size).all { buf.getInt(offset + it * 4) == site.expected[it] }) {
            "TheCatapult2: bloco de recompensa em 0x${site.va.toString(16)} divergiu do build 8.3.7"
        }
        site.patched.forEachIndexed { i, word -> buf.putInt(offset + i * 4, word) }
    }
}
