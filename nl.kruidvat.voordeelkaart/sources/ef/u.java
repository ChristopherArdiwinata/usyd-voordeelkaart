package ef;

import android.app.Application;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import ef.m;
import kotlin.Metadata;

/* JADX INFO: compiled from: PaymentMethodAvailabilityCheck.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lef/u;", "Lef/m;", "ConfigurationT", "", "Landroid/app/Application;", "application", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ldf/i;", "checkoutConfiguration", "Ldf/k;", "callback", "Ll30/j0;", "b", "(Landroid/app/Application;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Ldf/k;)V", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface u<ConfigurationT extends m> {
    void b(Application application, PaymentMethod paymentMethod, df.i checkoutConfiguration, df.k callback);
}
