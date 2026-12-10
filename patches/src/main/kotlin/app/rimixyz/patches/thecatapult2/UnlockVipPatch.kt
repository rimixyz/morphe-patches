package app.rimixyz.patches.thecatapult2

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_THECATAPULT2
import app.rimixyz.patches.shared.verifyTarget
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Concede o estado VIP pago sem compra.
 *
 * O gate é único: `Logic.IAP.Subscription.Subscriptions.get_IsSubscribed`.
 * Seus 36 consumidores cobrem moedas x2, baú diário, segmento Premium da
 * roda, remoção de anúncios e o bônus de 20%. `IAPSubscription.IsSubscribed`
 * e `get_IsPurchased` não têm chamadores BL diretos — só são acessados por
 * despacho virtual dentro do predicado do getter —, então forçar o retorno
 * do getter é suficiente e não exige recibo fabricado.
 *
 * Patch nativo de 8 bytes no `libil2cpp.so` do split arm64: troca o prólogo
 * por `mov w0, #1 ; ret`. VAs e words validados por disassembly do .so exato
 * (SHA-256 c83EE02BEE9C5BA3948E1C69D37DC71D303C727D627C22FFC46EC57AD6AC8DDA)
 * e por A/B no LDPlayer (coroa "VIP" -> "Ativo"). Evidência em
 * APK-Analises/The-Catapult-20261210-172301/analysis/{02,10,11}.
 */
@Suppress("unused")
val unlockVipInTheCatapult2Patch = patch(
    name = "Unlock VIP",
    description = "Grants the paid VIP subscription benefits for free, including double coins, the daily VIP chest, the Premium wheel segment, and ad-free play.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_THECATAPULT2)

    execute {
        verifyTarget(COMPATIBILITY_THECATAPULT2)

        val soFile = resourceFile("lib/arm64-v8a/libil2cpp.so")
        val bytes = soFile.readBytes()
        forceVipSubscribed(bytes)
        soFile.writeBytes(bytes)
    }
}

// VA de Subscriptions.get_IsSubscribed (método IL2CPP 23783).
private const val IS_SUBSCRIBED_VA = 0x2157380L
private const val ORIGINAL_WORD_0 = 0xA9BD5FFE.toInt() // stp x30, x23, [sp, #-0x30]!
private const val ORIGINAL_WORD_1 = 0xA90157F6.toInt() // stp x22, x21, [sp, #0x10]
private const val PATCHED_WORD_0 = 0x52800020.toInt() // mov w0, #1
private const val PATCHED_WORD_1 = 0xD65F03C0.toInt() // ret

private fun forceVipSubscribed(bytes: ByteArray) {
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

    val segment = segments.firstOrNull { IS_SUBSCRIBED_VA in it.vaddr until it.vaddr + it.fileSize }
        ?: error("TheCatapult2: VA 0x${IS_SUBSCRIBED_VA.toString(16)} fora dos segmentos carregáveis")
    val offset = (segment.offset + (IS_SUBSCRIBED_VA - segment.vaddr)).toInt()

    check(buf.getInt(offset) == ORIGINAL_WORD_0 && buf.getInt(offset + 4) == ORIGINAL_WORD_1) {
        "TheCatapult2: prólogo de get_IsSubscribed divergiu do build 8.3.7 " +
            "(0x${buf.getInt(offset).toUInt().toString(16)}, " +
            "0x${buf.getInt(offset + 4).toUInt().toString(16)})"
    }

    buf.putInt(offset, PATCHED_WORD_0)
    buf.putInt(offset + 4, PATCHED_WORD_1)
}
