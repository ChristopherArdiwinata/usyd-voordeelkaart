package df;

import com.adyen.checkout.components.core.paymentmethod.ACHDirectDebitPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.BacsDirectDebitPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.BlikPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.CardPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.CashAppPayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.ConvenienceStoresJPPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.DotpayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.EPSPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.EntercashPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.IdealPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.MBWayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingCZPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingJPPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingPLPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingSKPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OpenBankingPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayByBankPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayEasyPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayToPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.SepaPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.SevenElevenPaymentMethod;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: compiled from: PaymentMethodTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0007\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0006\u0010\t¨\u0006\u0011"}, d2 = {"Ldf/p;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "SUPPORTED_PAYMENT_METHODS", "c", "getSUPPORTED_ACTION_ONLY_PAYMENT_METHODS", "getSUPPORTED_ACTION_ONLY_PAYMENT_METHODS$annotations", "SUPPORTED_ACTION_ONLY_PAYMENT_METHODS", "d", "UNSUPPORTED_PAYMENT_METHODS", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f24081a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final List<String> SUPPORTED_PAYMENT_METHODS = u.q(ACHDirectDebitPaymentMethod.PAYMENT_METHOD_TYPE, BacsDirectDebitPaymentMethod.PAYMENT_METHOD_TYPE, "bcmc", BlikPaymentMethod.PAYMENT_METHOD_TYPE, "boletobancario", "boletobancario_bancodobrasil", "boletobancario_bradesco", "boletobancario_hsbc", "boletobancario_itau", "boletobancario_santander", "primeiropay_boleto", CashAppPayPaymentMethod.PAYMENT_METHOD_TYPE, DotpayPaymentMethod.PAYMENT_METHOD_TYPE, "duitnow", PayEasyPaymentMethod.PAYMENT_METHOD_TYPE, OnlineBankingJPPaymentMethod.PAYMENT_METHOD_TYPE, SevenElevenPaymentMethod.PAYMENT_METHOD_TYPE, ConvenienceStoresJPPaymentMethod.PAYMENT_METHOD_TYPE, EntercashPaymentMethod.PAYMENT_METHOD_TYPE, EPSPaymentMethod.PAYMENT_METHOD_TYPE, GiftCardPaymentMethod.PAYMENT_METHOD_TYPE, "googlepay", "paywithgoogle", IdealPaymentMethod.PAYMENT_METHOD_TYPE, MBWayPaymentMethod.PAYMENT_METHOD_TYPE, "mealVoucher_FR_groupeup", "mealVoucher_FR_natixis", "mealVoucher_FR_sodexo", "molpay_ebanking_fpx_MY", "molpay_ebanking_TH", "molpay_ebanking_VN", "multibanco", OnlineBankingCZPaymentMethod.PAYMENT_METHOD_TYPE, OnlineBankingPLPaymentMethod.PAYMENT_METHOD_TYPE, OnlineBankingSKPaymentMethod.PAYMENT_METHOD_TYPE, OpenBankingPaymentMethod.PAYMENT_METHOD_TYPE, PayByBankPaymentMethod.PAYMENT_METHOD_TYPE, "paybybank_AIS_DD", "paynow", PayToPaymentMethod.PAYMENT_METHOD_TYPE, "pix", "promptpay", CardPaymentMethod.PAYMENT_METHOD_TYPE, SepaPaymentMethod.PAYMENT_METHOD_TYPE, "twint", "upi", "upi_collect", "upi_intent", "upi_qr", "wechatpaySDK");

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final List<String> SUPPORTED_ACTION_ONLY_PAYMENT_METHODS = u.q("duitnow", "paynow", "pix", "promptpay", "twint", "wechatpaySDK", "multibanco");

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final List<String> UNSUPPORTED_PAYMENT_METHODS = u.q("afterpay_default", "bcmc_mobile_QR", "doku", "doku_alfamart", "doku_atm_mandiri_va", "doku_bca_va", "doku_bni_va", "doku_bri_va", "doku_cimb_va", "doku_danamon_va", "doku_indomaret", "doku_mandiri_va", "doku_permata_lite_atm", "doku_sinarmas_va", "doku_wallet", "dragonpay_ebanking", "dragonpay_otc_banking", "dragonpay_otc_non_banking", "dragonpay_otc_philippines", "oxxo", "wechatpayMiniProgram", "wechatpayQR", "wechatpayWeb");

    private p() {
    }

    public final List<String> a() {
        return SUPPORTED_PAYMENT_METHODS;
    }

    public final List<String> b() {
        return UNSUPPORTED_PAYMENT_METHODS;
    }
}
