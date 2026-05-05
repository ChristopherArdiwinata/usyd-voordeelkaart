package pf;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AmountExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/adyen/checkout/components/core/Amount;", "", "a", "(Lcom/adyen/checkout/components/core/Amount;)Z", "isEmpty", "b", "isZero", "components-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final boolean a(Amount amount) {
        s.i(amount, "<this>");
        return s.e(amount.getCurrency(), "NONE") || amount.getValue() == -1;
    }

    public static final boolean b(Amount amount) {
        s.i(amount, "<this>");
        return df.j.INSTANCE.b(amount.getCurrency()) && amount.getValue() == 0;
    }
}
