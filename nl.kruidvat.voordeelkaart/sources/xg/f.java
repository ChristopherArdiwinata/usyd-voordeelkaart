package xg;

import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GiftCardConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldf/i;", "Lxg/e;", "a", "(Ldf/i;)Lxg/e;", "giftcard_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final e a(df.i iVar) {
        s.i(iVar, "<this>");
        return (e) iVar.k(GiftCardPaymentMethod.PAYMENT_METHOD_TYPE);
    }
}
