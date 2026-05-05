package ef;

import android.app.Application;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlwaysAvailablePaymentMethod.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lef/f;", "Lef/u;", "Lef/m;", "<init>", "()V", "Landroid/app/Application;", "application", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ldf/i;", "checkoutConfiguration", "Ldf/k;", "callback", "Ll30/j0;", "b", "(Landroid/app/Application;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Ldf/k;)V", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements u<m> {
    @Override // ef.u
    public void b(Application application, PaymentMethod paymentMethod, df.i checkoutConfiguration, df.k callback) {
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(callback, "callback");
        callback.g(true, paymentMethod);
    }
}
