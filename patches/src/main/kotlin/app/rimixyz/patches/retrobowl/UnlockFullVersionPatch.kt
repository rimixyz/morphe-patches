package app.rimixyz.patches.retrobowl

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_RETRO_BOWL
import app.rimixyz.patches.shared.verifyTarget

private const val DS_MAP = "Lcom/yoyogames/runner/RunnerJNILib;"

private const val FAKE_PURCHASE =
    "{\"orderId\":\"GPA.1234-5678-9012-34567\",\"packageName\":\"com.newstargames.retrobowl\"," +
        "\"productId\":\"rb_full_version\",\"purchaseTime\":1735689600000," +
        "\"purchaseToken\":\"rimipatches-fake-token-rb-full-version\"," +
        "\"acknowledged\":true,\"autoRenewing\":false,\"purchaseState\":1," +
        "\"developerPayload\":\"\"}"

/**
 * Desbloqueia a Full Version (Unlimited) sem depender da Play Store.
 *
 * O patched APK tem certificado diferente, então o startConnection falha e o
 * jogo nem chega a consultar compras. Por isso o patch:
 * 1. marca a loja como conectada (campo m_isStoreConnected + isStoreConnected);
 * 2. emite o evento 12005 de "conexão OK" direto na entrada de loadStore;
 * 3. emite o evento 12010 com uma compra fake de rb_full_version direto na
 *    entrada de queryPurchasesAsync — sem chamar BillingClient;
 * 4. força verifyPurchase → true, cobrindo o caminho de conclusão de compra.
 *
 * O runner (código nativo YYC) lê productId/purchaseState/acknowledged do JSON
 * e grava map_options["fullversion"]=1, que persiste no save do jogo.
 *
 * Não testado em aparelho — se ainda falhar, o próximo passo é logcat.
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

        // 1 + 2: loja "conectada" e evento 12005 sem falar com a Play.
        LoadStoreFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                sput-boolean v0, Lcom/newstargames/retrobowl/GooglePlayBillingService;->m_isStoreConnected:Z
                const/4 v0, 0x1
                new-array v0, v0, [Ljava/lang/String;
                const-string v1, "id"
                const/4 v2, 0x0
                aput-object v1, v0, v2
                const/4 v1, 0x1
                new-array v1, v1, [D
                const/16 v3, 0x2ef5
                int-to-double v3, v3
                aput-wide v3, v1, v2
                const/4 v4, 0x0
                invoke-static {v0, v4, v1}, $DS_MAP;->jCreateDsMap([Ljava/lang/String;[Ljava/lang/String;[D)I
                move-result v0
                const/16 v1, 0x42
                invoke-static {v0, v1}, $DS_MAP;->CreateAsynEventWithDSMap(II)V
                return-void
            """.trimIndent(),
        )

        IsStoreConnectedFingerprint.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")

        // 3: resposta de compras sintética (evento 12010), sem callback da Play.
        QueryPurchasesAsyncFingerprint.method.addInstructions(
            0,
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
                const-string v3, "{\"success\":true,\"purchases\":[${FAKE_PURCHASE.replace("\"", "\\\"")}]}"
                invoke-static {v0, v1, v3}, $DS_MAP;->DsMapAddString(ILjava/lang/String;Ljava/lang/String;)V
                const-string v1, "sku_type"
                const-string v3, "inapp"
                invoke-static {v0, v1, v3}, $DS_MAP;->DsMapAddString(ILjava/lang/String;Ljava/lang/String;)V
                const/16 v1, 0x42
                invoke-static {v0, v1}, $DS_MAP;->CreateAsynEventWithDSMap(II)V
                return-void
            """.trimIndent(),
        )

        // 4: caminho de conclusão de compra (evento 12001).
        VerifyPurchaseFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent(),
        )
    }
}
