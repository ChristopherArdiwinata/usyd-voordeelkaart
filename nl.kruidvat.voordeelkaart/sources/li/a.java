package li;

import ag.EncryptedCard;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import dh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ol.j;

/* JADX INFO: compiled from: MealVoucherFRProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lli/a;", "Ldh/b;", "<init>", "()V", "Lol/j;", "b", "()Lol/j;", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lag/a;", "encryptedCard", "", PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, PaymentMethodDetails.SDK_DATA, "Lcom/adyen/checkout/components/core/paymentmethod/GiftCardPaymentMethod;", "a", "(Lcom/adyen/checkout/components/core/PaymentMethod;Lag/a;Ljava/lang/String;Ljava/lang/String;)Lcom/adyen/checkout/components/core/paymentmethod/GiftCardPaymentMethod;", "meal-voucher-fr_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements b {
    @Override // dh.b
    public GiftCardPaymentMethod a(PaymentMethod paymentMethod, EncryptedCard encryptedCard, String checkoutAttemptId, String sdkData) {
        s.i(paymentMethod, "paymentMethod");
        s.i(encryptedCard, "encryptedCard");
        return new GiftCardPaymentMethod("mealVoucher_FR", checkoutAttemptId, sdkData, encryptedCard.getEncryptedCardNumber(), encryptedCard.getEncryptedSecurityCode(), encryptedCard.getEncryptedExpiryMonth(), encryptedCard.getEncryptedExpiryYear(), paymentMethod.getType());
    }

    @Override // dh.b
    public j b() {
        return ji.a.f42227c;
    }
}
