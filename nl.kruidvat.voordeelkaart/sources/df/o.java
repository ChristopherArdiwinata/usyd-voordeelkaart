package df;

import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PaymentComponentState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "PaymentMethodDetailsT", "", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "getData", "()Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "", "e", "()Z", "isInputValid", "a", "isReady", "isValid", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface o<PaymentMethodDetailsT extends PaymentMethodDetails> {

    /* JADX INFO: compiled from: PaymentComponentState.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <PaymentMethodDetailsT extends PaymentMethodDetails> boolean a(o<PaymentMethodDetailsT> oVar) {
            return oVar.e() && oVar.a();
        }
    }

    boolean a();

    boolean e();

    PaymentComponentData<PaymentMethodDetailsT> getData();

    boolean isValid();
}
