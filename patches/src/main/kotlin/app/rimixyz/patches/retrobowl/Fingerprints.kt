package app.rimixyz.patches.retrobowl

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string

private const val BILLING_RESULT = "Lcom/android/billingclient/api/BillingResult;"
private const val PURCHASE_LIST = "Ljava/util/List;"

/**
 * Callback de `queryPurchasesAsync` da ponte YoYo (GooglePlayBillingService$1).
 * O corpo original ignora o BillingResult, cacheia cada Purchase por token,
 * serializa `purchase.getOriginalJson()` num JSONArray e envia ao runner como
 * evento assíncrono 66 (id 12010). É o ponto onde a compra fake entra.
 */
internal object QueryPurchasesResponseFingerprint : Fingerprint(
    definingClass = "Lcom/newstargames/retrobowl/GooglePlayBillingService\$1;",
    name = "onQueryPurchasesResponse",
    returnType = "V",
    parameters = listOf(BILLING_RESULT, PURCHASE_LIST),
    filters = listOf(
        string("Malformed JSON data from queryPurchases."),
    ),
)

/**
 * Listener de conclusão do fluxo de compra (`launchBillingFlow`). Mesmo
 * formato de serialização do callback acima, com id 12010→12001 no DSMap.
 */
internal object PurchasesUpdatedFingerprint : Fingerprint(
    definingClass = "Lcom/newstargames/retrobowl/GooglePlayBillingService\$YYPurchasesUpdatedListener;",
    name = "onPurchasesUpdated",
    returnType = "V",
    parameters = listOf(BILLING_RESULT, PURCHASE_LIST),
    filters = listOf(
        string("onPurchasesUpdated called"),
    ),
)

/**
 * Verificação RSA do recibo (chave pública embutida em
 * RunnerActivity.BASE64_PUBLIC_KEY). No runner, o handler de compras
 * (s_iap_async_android, build YYC) chama GPBilling_Purchase_VerifySignature
 * e, se falso, pula acknowledge/consume e o registro da compra.
 */
internal object VerifyPurchaseFingerprint : Fingerprint(
    definingClass = "Lcom/newstargames/retrobowl/RunnerBillingSecurity;",
    name = "verifyPurchase",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
    filters = listOf(
        string("BILLING: signature does not match data."),
    ),
)
