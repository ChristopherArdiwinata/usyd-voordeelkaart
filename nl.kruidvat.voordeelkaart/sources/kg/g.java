package kg;

import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DropInPaymentMethodInformation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/adyen/checkout/components/core/PaymentMethod;", "Lkg/f;", "information", "Ll30/j0;", "a", "(Lcom/adyen/checkout/components/core/PaymentMethod;Lkg/f;)V", "drop-in_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final void a(PaymentMethod paymentMethod, DropInPaymentMethodInformation information) {
        kotlin.jvm.internal.s.i(paymentMethod, "<this>");
        kotlin.jvm.internal.s.i(information, "information");
        paymentMethod.setName(information.getName());
    }
}
