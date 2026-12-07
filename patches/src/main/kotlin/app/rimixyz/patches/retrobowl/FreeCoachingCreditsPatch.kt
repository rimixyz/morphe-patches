package app.rimixyz.patches.retrobowl

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_RETRO_BOWL
import app.rimixyz.patches.shared.verifyTarget

private const val DS_MAP = "Lcom/yoyogames/runner/RunnerJNILib;"

private val CREDIT_SKUS = listOf(
    "credits_20", "credits_50", "credits_100", "credits_250",
    "credits_25", "credits_75", "credits_2000",
)

private fun fakeCredit(sku: String) =
    "{\"orderId\":\"GPA.4321-8765-1098-7654\",\"packageName\":\"com.newstargames.retrobowl\"," +
        "\"productId\":\"$sku\",\"purchaseTime\":1735689600000," +
        "\"purchaseToken\":\"rimipatches-fake-credit-$sku\"," +
        "\"acknowledged\":true,\"autoRenewing\":false,\"purchaseState\":0," +
        "\"developerPayload\":\"\"}"

/**
 * Coaching Credits sem pagar, também sem depender da Play.
 *
 * Emite diretamente o evento 12010 com as compras de créditos e, em seguida,
 * o evento 12007 de "consume OK" para cada uma — o runner concede os créditos
 * ao processar essa resposta.
 *
 * Não testado. Pode dar os créditos de novo a cada abertura do jogo.
 */
@Suppress("unused")
val freeCoachingCreditsPatch = patch(
    name = "Free Coaching Credits",
    description = "Gives you the paid Coaching Credit packs for free. NOT TESTED yet (the Full Version unlock " +
        "next to it was verified in an emulator). It may also give the credits again every time you open the " +
        "game, so use with care.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_RETRO_BOWL)

    execute {
        verifyTarget(COMPATIBILITY_RETRO_BOWL)

        val purchases = CREDIT_SKUS.joinToString(",") { fakeCredit(it).replace("\"", "\\\"") }

        // Loja "conectada" (evento 12005) + dispara a consulta patcheada.
        // Sem isso, o startConnection falha no APK re-assinado e o handler
        // nunca chega na consulta (verificado em emulador no patch vizinho).
        LoadStoreFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                sput-boolean v0, Lcom/newstargames/retrobowl/GooglePlayBillingService;->m_isStoreConnected:Z
                const/4 v2, 0x0
                const/4 v0, 0x1
                new-array v0, v0, [Ljava/lang/String;
                const-string v1, "id"
                aput-object v1, v0, v2
                const/4 v1, 0x1
                new-array v1, v1, [D
                const/16 v3, 0x2EE5
                int-to-double v3, v3
                aput-wide v3, v1, v2
                const/4 v4, 0x0
                invoke-static {v0, v4, v1}, $DS_MAP;->jCreateDsMap([Ljava/lang/String;[Ljava/lang/String;[D)I
                move-result v0
                const/16 v1, 0x42
                invoke-static {v0, v1}, $DS_MAP;->CreateAsynEventWithDSMap(II)V
                const-string v0, "inapp"
                invoke-virtual {p0, v0}, Lcom/newstargames/retrobowl/GooglePlayBillingService;->queryPurchasesAsync(Ljava/lang/String;)V
                return-void
            """.trimIndent(),
        )

        // Sem cliente de billing, QueryProducts lançaria NPE e abortaria a init.
        QueryProductDetailsFingerprint.method.addInstructions(0, "return-void")

        IsStoreConnectedFingerprint.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")

        val queryEvents = StringBuilder()
        // Evento 12010 com todas as compras de créditos.
        queryEvents.append(
            """
                const/4 v2, 0x0
                const/4 v0, 0x1
                new-array v0, v0, [Ljava/lang/String;
                const-string v1, "id"
                aput-object v1, v0, v2
                const/4 v1, 0x1
                new-array v1, v1, [D
                const/16 v3, 0x2eea
                int-to-double v3, v3
                aput-wide v3, v1, v2
                const/4 v4, 0x0
                invoke-static {v0, v4, v1}, $DS_MAP;->jCreateDsMap([Ljava/lang/String;[Ljava/lang/String;[D)I
                move-result v0
                const-string v1, "response_json"
                const-string v3, "{\"success\":true,\"purchases\":[$purchases]}"
                invoke-static {v0, v1, v3}, $DS_MAP;->DsMapAddString(ILjava/lang/String;Ljava/lang/String;)V
                const-string v1, "sku_type"
                const-string v3, "inapp"
                invoke-static {v0, v1, v3}, $DS_MAP;->DsMapAddString(ILjava/lang/String;Ljava/lang/String;)V
                const/16 v1, 0x42
                invoke-static {v0, v1}, $DS_MAP;->CreateAsynEventWithDSMap(II)V
            """.trimIndent(),
        )
        // Evento 12007 (consume OK) por SKU.
        CREDIT_SKUS.forEach { sku ->
            queryEvents.append(
                """
                    const/4 v2, 0x0
                    const/4 v0, 0x1
                    new-array v0, v0, [Ljava/lang/String;
                    const-string v1, "id"
                    aput-object v1, v0, v2
                    const/4 v1, 0x1
                    new-array v1, v1, [D
                    const/16 v3, 0x2ee7
                    int-to-double v3, v3
                    aput-wide v3, v1, v2
                    const/4 v4, 0x0
                    invoke-static {v0, v4, v1}, $DS_MAP;->jCreateDsMap([Ljava/lang/String;[Ljava/lang/String;[D)I
                    move-result v0
                    const-string v1, "response_json"
                    const-string v3, "{\"success\":true,\"purchaseToken\":\"rimipatches-fake-credit-$sku\"}"
                    invoke-static {v0, v1, v3}, $DS_MAP;->DsMapAddString(ILjava/lang/String;Ljava/lang/String;)V
                    const/16 v1, 0x42
                    invoke-static {v0, v1}, $DS_MAP;->CreateAsynEventWithDSMap(II)V
                """.trimIndent(),
            )
        }
        queryEvents.append("\nreturn-void")

        QueryPurchasesAsyncFingerprint.method.addInstructions(0, queryEvents.toString())
    }
}
