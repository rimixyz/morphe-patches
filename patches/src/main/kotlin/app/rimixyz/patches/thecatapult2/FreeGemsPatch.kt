package app.rimixyz.patches.thecatapult2

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_THECATAPULT2
import app.rimixyz.patches.shared.verifyTarget
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Pacotes de Jóias (moeda premium paga) creditados sem compra.
 *
 * `DonatePanelJewelControl.TryPurchaseItem` carrega o índice do produto em
 * `[item+0x30]`/`[item+0x34]` (seleção pelo bool de desconto), mas a quantia
 * creditada pelo callback de compra real (`PurchaseCallback`) é `[item+0x1C]`.
 * O patch lê `[item+0x1C]` e chama `GameCurrencyManager.AddCurrency` com o
 * singleton do mesmo slot usado pelo callback real (`0x4556000+0xCF0`, com o
 * deref duplo `[[slot]+0xB8]`), tipo `2` (jóias) e essa quantia. Nenhum recibo
 * fabricado: o BillingClient sequer é acionado e o crédito passa pelo helper
 * legítimo.
 *
 * Dois blocos (o normal e o de desconto) são reescritos; o bônus
 * "Assistir AD +300" não é tocado. Words validados por capstone no
 * libil2cpp.so exato de 8.3.7.
 */
@Suppress("unused")
val freeGemsInTheCatapult2Patch = patch(
    name = "Free gems",
    description = "Makes paid gem packs free: tapping a pack credits the gems locally without opening Play billing. Rewarded ad bonus untouched.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_THECATAPULT2)

    execute {
        verifyTarget(COMPATIBILITY_THECATAPULT2)

        val soFile = resourceFile("lib/arm64-v8a/libil2cpp.so")
        val bytes = soFile.readBytes()
        creditGemsDirectly(bytes)
        soFile.writeBytes(bytes)
    }
}

private data class GemBlock(val va: Long, val expected: IntArray, val patched: IntArray)

// ldr w19,[x21,#0x1c] ; adrp x8,0x4556000 ; ldr x8,[x8,#0xcf0] ; ldr x8,[x8]
// ldr x8,[x8,#0xb8] ; ldr x0,[x8] ; mov w1,#2 ; mov w2,w19 ; mov x3,xzr ; bl AddCurrency(0x2453b4c)
// ... NOPs ... ; mov w0,#1 (mantido no primeiro bloco)
private val SITE1_OLD = intArrayOf(0x37000054.toInt(), 0xb94032b3.toInt(), 0xd0010b74.toInt(), 0xf9429a94.toInt(), 0xf9400280.toInt(), 0xb940e008.toInt(), 0x35000048.toInt(), 0x97e2d4c6.toInt(), 0xf0012635.toInt(), 0x396322a8.toInt(), 0x350000c8.toInt(), 0xd0010b60.toInt(), 0xf9429800.toInt(), 0x97e2d474.toInt(), 0x52800028.toInt(), 0x392322a8.toInt(), 0xf9400280.toInt(), 0xb940e008.toInt(), 0x35000068.toInt(), 0x97e2d4ba.toInt(), 0xf9400280.toInt(), 0xf9405c08.toInt(), 0xf9400100.toInt(), 0xb4000120.toInt(), 0x2a1303e1.toInt(), 0xaa1f03e2.toInt(), 0x97e7b80c.toInt(), 0x52800020.toInt())
private val SITE1_NEW = intArrayOf(0xb9401eb3.toInt(), 0xd0010b68.toInt(), 0xf9467908.toInt(), 0xf9400108.toInt(), 0xf9405d08.toInt(), 0xf9400100.toInt(), 0x52800041.toInt(), 0x2a1303e2.toInt(), 0xaa1f03e3.toInt(), 0x9401aadc.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0x52800020.toInt())
private val SITE2_OLD = intArrayOf(0x36000094.toInt(), 0xb9403aa8.toInt(), 0x7100011f.toInt(), 0x5400004c.toInt(), 0xb94032b3.toInt(), 0xb0010b74.toInt(), 0xf9429a94.toInt(), 0xf9400280.toInt(), 0xb940e008.toInt(), 0x35000048.toInt(), 0x97e2d478.toInt(), 0xd0012635.toInt(), 0x396322a8.toInt(), 0x350000c8.toInt(), 0xb0010b60.toInt(), 0xf9429800.toInt(), 0x97e2d426.toInt(), 0x52800028.toInt(), 0x392322a8.toInt(), 0xf9400280.toInt(), 0xb940e008.toInt(), 0x35000068.toInt(), 0x97e2d46c.toInt(), 0xf9400280.toInt(), 0xf9405c08.toInt(), 0xf9400100.toInt(), 0xb4000120.toInt(), 0x2a1303e1.toInt(), 0xaa1f03e2.toInt(), 0x97e7b7be.toInt())
private val SITE2_NEW = intArrayOf(0xb9401eb3.toInt(), 0xb0010b68.toInt(), 0xf9467908.toInt(), 0xf9400108.toInt(), 0xf9405d08.toInt(), 0xf9400100.toInt(), 0x52800041.toInt(), 0x2a1303e2.toInt(), 0xaa1f03e3.toInt(), 0x9401aa91.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt(), 0xd503201f.toInt())

private val GEM_BLOCKS = listOf(
    GemBlock(0x23E8FB8L, SITE1_OLD, SITE1_NEW),
    GemBlock(0x23E90E4L, SITE2_OLD, SITE2_NEW),
)

private fun creditGemsDirectly(bytes: ByteArray) {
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

    for (block in GEM_BLOCKS) {
        val segment = segments.firstOrNull { block.va in it.vaddr until it.vaddr + it.fileSize }
            ?: error("TheCatapult2: VA 0x${block.va.toString(16)} fora dos segmentos carregáveis")
        val offset = (segment.offset + (block.va - segment.vaddr)).toInt()
        check((0 until block.expected.size).all { buf.getInt(offset + it * 4) == block.expected[it] }) {
            "TheCatapult2: bloco de jóias em 0x${block.va.toString(16)} divergiu do build 8.3.7"
        }
        block.patched.forEachIndexed { i, word -> buf.putInt(offset + i * 4, word) }
    }
}
