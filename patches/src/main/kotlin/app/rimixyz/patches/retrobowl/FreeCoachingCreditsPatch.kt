package app.rimixyz.patches.retrobowl

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_RETRO_BOWL
import app.rimixyz.patches.shared.verifyTarget

private const val BILLING_RESULT = "Lcom/android/billingclient/api/BillingResult;"
private const val STRING = "Ljava/lang/String;"

/**
 * Callback da resposta de `consumeAsync`, no DEX. O runner envia o evento
 * assíncrono 66 (id 12007) com `{"success":true,"purchaseToken":...}` quando
 * o responseCode é 0 — e é esse evento que faz o handler nativo conceder os
 * Coaching Credits via s_award_shop_credits.
 *
 * Como substituímos o corpo inteiro, não precisamos de nenhum fingerprint
 * de instrução interna; registradores = 8 (3 parâmetros, v0-v4 livres).
 */
private object ConsumeResponseFingerprint : app.morphe.patcher.Fingerprint(
    definingClass = "Lcom/newstargames/retrobowl/GooglePlayBillingService\$6\$1;",
    name = "onConsumeResponse",
    returnType = "V",
    parameters = listOf(BILLING_RESULT, STRING),
    filters = listOf(app.morphe.patcher.string("purchaseToken: ")),
)

// Lista de SKUs consumíveis registrados em s_set_up_purchase_ids
// (libyoyo.so, ordem confirmada em código nativo).
private val CREDIT_SKUS = listOf(
    "credits_20", "credits_50", "credits_100", "credits_250",
    "credits_25", "credits_75", "credits_2000",
)

/**
 * Coaching Credits sem pagar.
 *
 * Funcionamento: (1) injeta compras fake de todos os SKUs de créditos na lista
 * de compras dos callbacks de query/conclusão; (2) substitui o callback de
 * consumeAsync por uma resposta de sucesso sintética (evento 12007) — o token
 * fake não existe na Play, então o consume real sempre falharia.
 *
 * AVISO (pendência conhecida, não resolvida): sem dedup. Num fluxo real, o
 * consumeAsync bem-sucedido remove a compra da Play e ela nunca reaparece na
 * query. Com token fake, a compra reaparece em toda query e o handler pode
 * creditar de novo a cada abertura do jogo. Isto é um patch "cosmético" —
 * usar com moderação ou combiná-lo com uma guarda one-shot em aparelho real.
 */
@Suppress("unused")
val freeCoachingCreditsPatch = patch(
    name = "Free Coaching Credits",
    description = "Gives you the paid Coaching Credit packs for free. NOT TESTED on a real phone yet, and I think " +
        "it is less likely to work than Unlock Full Version. It may also give the credits again every time you " +
        "open the game, so use with care.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_RETRO_BOWL)

    execute {
        verifyTarget(COMPATIBILITY_RETRO_BOWL)

        val injections = CREDIT_SKUS.mapIndexed { index, sku ->
            """
                if-eqz p2, :rimipatches_skip_credit_$index
                new-instance v0, Lcom/android/billingclient/api/Purchase;
                const-string v1, "{\"orderId\":\"GPA.4321-8765-1098-7654\",\"packageName\":\"com.newstargames.retrobowl\",\"productId\":\"$sku\",\"purchaseTime\":1735689600000,\"purchaseToken\":\"rimipatches-fake-credit-$sku\",\"acknowledged\":true,\"autoRenewing\":false,\"purchaseState\":1,\"developerPayload\":\"\"}"
                const-string v2, ""
                invoke-direct {v0, v1, v2}, Lcom/android/billingclient/api/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V
                invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
                move-result v0
                :rimipatches_skip_credit_$index
            """.trimIndent()
        }.joinToString("\n")

        QueryPurchasesResponseFingerprint.method.addInstructions(0, injections)
        PurchasesUpdatedFingerprint.method.addInstructions(0, injections)

        // Substitui o corpo de onConsumeResponse para emitir diretamente o
        // evento 12007 de sucesso (id do evento 66 no DSMap).
        ConsumeResponseFingerprint.method.addInstructions(
            0,
            """
                const/4 v4, 0x0
                const/4 v0, 0x1
                new-array v0, v0, [Ljava/lang/String;
                const-string v1, "id"
                aput-object v1, v0, v4
                const/4 v1, 0x1
                new-array v1, v1, [D
                const/16 v2, 0x2ee7
                int-to-double v2, v2
                aput-wide v2, v1, v4
                const/4 v2, 0x0
                invoke-static {v0, v2, v1}, Lcom/yoyogames/runner/RunnerJNILib;->jCreateDsMap([Ljava/lang/String;[Ljava/lang/String;[D)I
                move-result v0
                const-string v1, "response_json"
                const-string v3, "{\"success\":true,\"purchaseToken\":\"rimipatches-fake-credits\"}"
                invoke-static {v0, v1, v3}, Lcom/yoyogames/runner/RunnerJNILib;->DsMapAddString(ILjava/lang/String;Ljava/lang/String;)V
                const/16 v1, 0x42
                invoke-static {v0, v1}, Lcom/yoyogames/runner/RunnerJNILib;->CreateAsynEventWithDSMap(II)V
                return-void
            """.trimIndent(),
        )
    }
}
