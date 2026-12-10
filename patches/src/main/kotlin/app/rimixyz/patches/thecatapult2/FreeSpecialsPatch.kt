package app.rimixyz.patches.thecatapult2

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_THECATAPULT2
import app.rimixyz.patches.shared.verifyTarget
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Itens Especiais (`special_1`..`special_13`, os bônus de torre/armas da
 * aba Especial) concedidos sem pagamento — nem via Play Billing, nem
 * gastando jóias no caminho alternativo de compra com gems.
 *
 * O caminho de compra real (botão USD do popup) é:
 * `DonatePanelSpecialControl._TryPurchaseItem` localiza o item pelo id e
 * despacha o virtual de compra do item, que abre o fluxo de billing; no
 * retorno do Play, `ProcessPurchase` casa o sku `special_N` e chama
 * `OnItemPurchaseComplete` do manager de bônus (tipo 3748), que resolve o
 * item (`TypeToIndex`), confere se já foi desbloqueado
 * (`IsItemUnblocked`) e concede via `ReceiveReward`.
 *
 * O patch reescreve os dois `_TryPurchaseItem` (31 words cada) para fazer
 * exatamente a parte do grant, sem billing e sem o dispatch virtual:
 * singleton IAP -> manager `[iap+0x28]` -> `TypeToIndex` -> guarda de já
 * desbloqueado -> `ReceiveReward(idx, 1, 0)`. Se o id não resolver no
 * manager, retorna `false` sem conceder nada (mesma falha do original).
 *
 * O caminho alternativo de compra com jóias
 * (`BuyBonusIAPItem` do tipo 3748, chamado pelos `BuyButtonClick` dos
 * popups) gastava gems via `TrySpend`/`commit` de `GameCurrencyManager`
 * antes do mesmo `ReceiveReward`. Os dois call sites são neutralizados
 * (`mov w0,#1` no check e `nop` no commit) só dentro desse método, então
 * o grant por gems também sai de graça — sem afetar outros gastos.
 *
 * Words validados por capstone/keystone no libil2cpp.so de 8.3.7.
 */
@Suppress("unused")
val freeSpecialsInTheCatapult2Patch = patch(
    name = "Free specials",
    description = "Makes the paid special items free: tapping a special grants it locally without opening the Play billing flow or spending gems.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_THECATAPULT2)

    execute {
        verifyTarget(COMPATIBILITY_THECATAPULT2)

        val soFile = resourceFile("lib/arm64-v8a/libil2cpp.so")
        val bytes = soFile.readBytes()
        grantSpecialsFree(bytes)
        soFile.writeBytes(bytes)
    }
}

private data class SpecialSite(val va: Long, val expected: IntArray, val patched: IntArray)

// _TryPurchaseItem (slot 0x178) @0x23E96DC e (slot 0x188) @0x23E982C — corpo inteiro (31 words)
private val TRY_A_OLD = intArrayOf(0xf81f0ffe.toInt(), 0xf9401008.toInt(), 0xb4000388.toInt(), 0xb9401909.toInt(), 0x7100053f.toInt(), 0x540001ab.toInt(), 0x2a1f03ea.toInt(), 0x6b09015f.toInt(), 0x540002a2.toInt(), 0x8b2acd0b.toInt(), 0xf9401160.toInt(), 0xb4000260.toInt(), 0xb940200b.toInt(), 0x6b01017f.toInt(), 0x540000e0.toInt(), 0x1100054a.toInt(), 0x6b09015f.toInt(), 0x54fffecb.toInt(), 0x2a1f03e0.toInt(), 0xf84107fe.toInt(), 0xd65f03c0.toInt(), 0xf9400008.toInt(), 0x12000069.toInt(), 0x2a0203e1.toInt(), 0x2a0903e2.toInt(), 0xa957a104.toInt(), 0xaa0803e3.toInt(), 0xf84107fe.toInt(), 0xd61f0080.toInt(), 0x97e2d332.toInt(), 0x97e2d32f.toInt())
private val TRY_A_NEW = intArrayOf(0xf81d0ffe.toInt(), 0xa9014ff4.toInt(), 0x2a0103f3.toInt(), 0xb0010b68.toInt(), 0xf9429908.toInt(), 0xf9400108.toInt(), 0xf9405d08.toInt(), 0xf9400100.toInt(), 0xb4000280.toInt(), 0xf9401414.toInt(), 0xb4000234.toInt(), 0x910023e2.toInt(), 0xaa1403e0.toInt(), 0x2a1303e1.toInt(), 0x97f57e42.toInt(), 0x360001a0.toInt(), 0xaa1403e0.toInt(), 0x2a1303e1.toInt(), 0x97f57e61.toInt(), 0x37000100.toInt(), 0xb9400be1.toInt(), 0x52800022.toInt(), 0x2a1f03e3.toInt(), 0xaa1403e0.toInt(), 0x97f57ae7.toInt(), 0x52800020.toInt(), 0x14000002.toInt(), 0x2a1f03e0.toInt(), 0xa9414ff4.toInt(), 0xf84307fe.toInt(), 0xd65f03c0.toInt())
private val TRY_B_OLD = intArrayOf(0xf81f0ffe.toInt(), 0xf9401008.toInt(), 0xb4000388.toInt(), 0xb9401909.toInt(), 0x7100053f.toInt(), 0x540001ab.toInt(), 0x2a1f03ea.toInt(), 0x6b09015f.toInt(), 0x540002a2.toInt(), 0x8b2acd0b.toInt(), 0xf9401160.toInt(), 0xb4000260.toInt(), 0xb940200b.toInt(), 0x6b01017f.toInt(), 0x540000e0.toInt(), 0x1100054a.toInt(), 0x6b09015f.toInt(), 0x54fffecb.toInt(), 0x2a1f03e0.toInt(), 0xf84107fe.toInt(), 0xd65f03c0.toInt(), 0xf9400008.toInt(), 0x12000069.toInt(), 0x2a0203e1.toInt(), 0x2a0903e2.toInt(), 0xa958a104.toInt(), 0xaa0803e3.toInt(), 0xf84107fe.toInt(), 0xd61f0080.toInt(), 0x97e2d2de.toInt(), 0x97e2d2db.toInt())
private val TRY_B_NEW = intArrayOf(0xf81d0ffe.toInt(), 0xa9014ff4.toInt(), 0x2a0103f3.toInt(), 0xb0010b68.toInt(), 0xf9429908.toInt(), 0xf9400108.toInt(), 0xf9405d08.toInt(), 0xf9400100.toInt(), 0xb4000280.toInt(), 0xf9401414.toInt(), 0xb4000234.toInt(), 0x910023e2.toInt(), 0xaa1403e0.toInt(), 0x2a1303e1.toInt(), 0x97f57dee.toInt(), 0x360001a0.toInt(), 0xaa1403e0.toInt(), 0x2a1303e1.toInt(), 0x97f57e0d.toInt(), 0x37000100.toInt(), 0xb9400be1.toInt(), 0x52800022.toInt(), 0x2a1f03e3.toInt(), 0xaa1403e0.toInt(), 0x97f57a93.toInt(), 0x52800020.toInt(), 0x14000002.toInt(), 0x2a1f03e0.toInt(), 0xa9414ff4.toInt(), 0xf84307fe.toInt(), 0xd65f03c0.toInt())

// BuyBonusIAPItem (tipo 3748): check de saldo de gems -> sempre true; commit do gasto -> nop
private val SPEND_CHECK_OLD = intArrayOf(0x940c2b3a.toInt())
private val SPEND_CHECK_NEW = intArrayOf(0x52800020.toInt())
private val SPEND_COMMIT_OLD = intArrayOf(0x940c2b7c.toInt())
private val SPEND_COMMIT_NEW = intArrayOf(0xd503201f.toInt())

private val SPECIAL_SITES = listOf(
    SpecialSite(0x23E96DCL, TRY_A_OLD, TRY_A_NEW),
    SpecialSite(0x23E982CL, TRY_B_OLD, TRY_B_NEW),
    SpecialSite(0x2148E38L, SPEND_CHECK_OLD, SPEND_CHECK_NEW),
    SpecialSite(0x2148E78L, SPEND_COMMIT_OLD, SPEND_COMMIT_NEW),
)

private fun grantSpecialsFree(bytes: ByteArray) {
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

    for (site in SPECIAL_SITES) {
        val segment = segments.firstOrNull { site.va in it.vaddr until it.vaddr + it.fileSize }
            ?: error("TheCatapult2: VA 0x${site.va.toString(16)} fora dos segmentos carregáveis")
        val offset = (segment.offset + (site.va - segment.vaddr)).toInt()
        check((0 until site.expected.size).all { buf.getInt(offset + it * 4) == site.expected[it] }) {
            "TheCatapult2: bloco de especiais em 0x${site.va.toString(16)} divergiu do build 8.3.7"
        }
        site.patched.forEachIndexed { i, word -> buf.putInt(offset + i * 4, word) }
    }
}
