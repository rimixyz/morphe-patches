package app.rimixyz.patches.retrobowl

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.rimixyz.patches.shared.Constants.COMPATIBILITY_RETRO_BOWL
import app.rimixyz.patches.shared.verifyTarget

// Compra fake de rb_full_version injetada na lista de compras dos callbacks.
// O handler nativo (s_iap_async_android, build YYC) lê productId/purchaseState/
// acknowledged/purchaseToken do JSON e, para rb_full_version com purchaseState=1,
// grava map_options["fullversion"]=1 (persistido via ds_map_secure_save), concede
// 25 coaching credits uma única vez e libera op_weather/op_replays/op_kickoffs.
// acknowledged=true evita o acknowledge posterior (token fake não existe na Play).
// As aspas escapadas abaixo são para o parser de smali dentro do raw string.

/**
 * Desbloqueia a Full Version (Unlimited) do Retro Bowl sem compra real.
 *
 * O jogo é GameMaker YYC: a autorização real mora no runner nativo, que lê a
 * chave "fullversion" do ds_map map_options (persistido com
 * ds_map_secure_save). Quem grava a chave é s_iap_async_android ao processar a
 * resposta de queryPurchasesAsync (evento 66/id 12010) — e esse caminho NÃO
 * verifica assinatura; já o caminho de conclusão de compra (12001) chama
 * GPBilling_Purchase_VerifySignature e pula tudo se falso.
 *
 * Por isso o patch atua na ponte DEX (GooglePlayBillingService):
 * 1. adiciona uma Purchase fake de rb_full_version (purchaseState=1,
 *    acknowledged=true) à lista recebida pelos dois callbacks — o código
 *    original serializa getOriginalJson() normalmente e o handler concede;
 * 2. força RunnerBillingSecurity.verifyPurchase → true, cobrindo o caminho
 *    12001 (e o ramo "assinatura vazia já passa" nem é necessário).
 *
 * Registradores: a injeção roda na entrada, quando os locais ainda estão
 * mortos. onQueryPurchasesResponse tem 8 registradores/5 locais (p2=v7) e
 * onPurchasesUpdated 13/10 (p2=v12); v0-v2 são livres nas duas. A guarda de
 * nulo cobre o list==null tratado no listener de compra.
 *
 * Riscos conhecidos: a lista do BillingClient é mutável (ArrayList) nos dois
 * callbacks; sob re-assinatura a loja pode ficar sem preços (ProductDetails),
 * mas o grant via query não depende disso. Sem servidor de entitlement: nada
 * fora do aparelho valida a compra.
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

        val injectFakePurchase = """
            if-eqz p2, :rimipatches_skip_fake_purchase
            new-instance v0, Lcom/android/billingclient/api/Purchase;
            const-string v1, "{\"orderId\":\"GPA.1234-5678-9012-34567\",\"packageName\":\"com.newstargames.retrobowl\",\"productId\":\"rb_full_version\",\"purchaseTime\":1735689600000,\"purchaseToken\":\"rimipatches-fake-token-rb-full-version\",\"acknowledged\":true,\"autoRenewing\":false,\"purchaseState\":1,\"developerPayload\":\"\"}"
            const-string v2, ""
            invoke-direct {v0, v1, v2}, Lcom/android/billingclient/api/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V
            invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
            move-result v0
            :rimipatches_skip_fake_purchase
        """.trimIndent()

        QueryPurchasesResponseFingerprint.method.addInstructions(0, injectFakePurchase)
        PurchasesUpdatedFingerprint.method.addInstructions(0, injectFakePurchase)

        VerifyPurchaseFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent(),
        )
    }
}
