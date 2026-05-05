package dh;

import ag.EncryptedCard;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import ol.j;

/* JADX INFO: compiled from: GiftCardProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ldh/b;", "", "Lol/j;", "b", "()Lol/j;", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lag/a;", "encryptedCard", "", PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, PaymentMethodDetails.SDK_DATA, "Lcom/adyen/checkout/components/core/paymentmethod/GiftCardPaymentMethod;", "a", "(Lcom/adyen/checkout/components/core/PaymentMethod;Lag/a;Ljava/lang/String;Ljava/lang/String;)Lcom/adyen/checkout/components/core/paymentmethod/GiftCardPaymentMethod;", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {
    GiftCardPaymentMethod a(PaymentMethod paymentMethod, EncryptedCard encryptedCard, String checkoutAttemptId, String sdkData);

    j b();
}
