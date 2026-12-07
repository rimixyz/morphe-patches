package app.rimixyz.patches.retrobowl

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod.Companion.toMutable
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_RETRO_BOWL
import app.rimixyz.patches.shared.verifyTarget
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.immutable.ImmutableMethod
import com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction10x

private const val SERVICE = "Lcom/newstargames/retrobowl/GooglePlayBillingService;"
private const val CALLBACK = "Lcom/newstargames/retrobowl/GooglePlayBillingService\$1;"
private const val PURCHASE = "Lcom/android/billingclient/api/Purchase;"

private const val FAKE_JSON =
    "{\"orderId\":\"GPA.1234-5678-9012-34567\",\"packageName\":\"com.newstargames.retrobowl\"," +
        "\"productId\":\"rb_full_version\",\"purchaseTime\":1735689600000," +
        "\"purchaseToken\":\"rimipatches-fake-token-rb-full-version\"," +
        "\"acknowledged\":true,\"autoRenewing\":false,\"purchaseState\":1," +
        "\"developerPayload\":\"\"}"

/**
 * Desbloqueia a Full Version (Unlimited) sem depender da Play Store.
 *
 * Em vez de inventar o número do evento, o patch chama o próprio callback
 * original do app (GooglePlayBillingService$1.onQueryPurchasesResponse) com
 * uma compra fake. Esse callback — lido no DEX — ignora o BillingResult e
 * sempre emite o evento 12010 com o JSON da compra. Ou seja: o id do evento
 * continua sendo gerado pelo código original, sem adivinhação.
 *
 * Também marca a loja como conectada, porque no APK re-assinado o
 * startConnection falha e o jogo nem chega a consultar compras.
 *
 * Corpo substituído com 8 registradores (o método original tem 5). Os
 * parâmetros são p0=this (v5) e p1=skuType (v6).
 *
 * Não testado em aparelho — se falhar, o próximo passo é logcat.
 */
@Suppress("unused")
val unlockFullVersionPatch = patch(
    name = "Unlock Full Version",
    description = "Unlocks the Full Version (Unlimited) for free: team and player editor, weather effects, " +
        "kickoff returns and 25 Coaching Credits. NOT TESTED on a real phone yet, but I think it has a good " +
        "chance of working. If it does not unlock, the patched app may just need a different way to trigger it.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_RETRO_BOWL)

    execute {
        verifyTarget(COMPATIBILITY_RETRO_BOWL)

        val clazz = mutableClassDefBy(SERVICE)
        val method = clazz.methods.first { it.name == "queryPurchasesAsync" }
        clazz.methods.remove(method)
        val replacement = ImmutableMethod(
            SERVICE,
            "queryPurchasesAsync",
            method.parameters,
            method.returnType,
            method.accessFlags,
            method.annotations,
            method.hiddenApiRestrictions,
            ImmutableMethodImplementation(
                8,
                listOf(ImmutableInstruction10x(Opcode.NOP)),
                emptyList(),
                emptyList(),
            ),
        ).toMutable()
        clazz.methods.add(replacement)

        // Constroi a lista com a compra fake e chama o callback original.
        // O callback gera o evento 12010 ele mesmo (id confirmado no DEX).
        replacement.addInstructions(
            0,
            """
                const/4 v0, 0x1
                sput-boolean v0, $SERVICE->m_isStoreConnected:Z
                new-instance v1, Ljava/util/ArrayList;
                invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V
                new-instance v2, $PURCHASE;
                const-string v3, "${FAKE_JSON.replace("\"", "\\\"")}"
                const-string v4, ""
                invoke-direct {v2, v3, v4}, $PURCHASE;-><init>(Ljava/lang/String;Ljava/lang/String;)V
                invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
                move-result v0
                new-instance v0, $CALLBACK;
                invoke-direct {v0, p0, p1}, $CALLBACK;-><init>($SERVICE;Ljava/lang/String;)V
                const/4 v2, 0x0
                invoke-virtual {v0, v2, v1}, $CALLBACK;->onQueryPurchasesResponse(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V
                return-void
            """.trimIndent(),
        )
    }
}
