package j90;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l80.CheckoutAddedShippingInfoEvent;

/* JADX INFO: compiled from: FirebaseCheckoutAddedShippingInfoEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ll80/d;", "Lf90/a;", "a", "(Ll80/d;)Lf90/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final f90.a a(CheckoutAddedShippingInfoEvent checkoutAddedShippingInfoEvent) {
        kotlin.jvm.internal.s.i(checkoutAddedShippingInfoEvent, "<this>");
        return new g(checkoutAddedShippingInfoEvent.getCart());
    }
}
