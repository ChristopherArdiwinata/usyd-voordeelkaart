package hg;

import android.app.Application;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import df.i;
import df.k;
import ef.f;
import ef.p;
import ef.u;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.DropInOverrideParams;
import sf.b;

/* JADX INFO: compiled from: PaymentMethodAvailabilityProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/app/Application;", "application", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ldf/i;", "checkoutConfiguration", "Lof/k;", "dropInOverrideParams", "Ldf/k;", "callback", "Ll30/j0;", "a", "(Landroid/app/Application;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Lof/k;Ldf/k;)V", "", Action.PAYMENT_METHOD_TYPE, "Lef/u;", "b", "(Ljava/lang/String;Lof/k;)Lef/u;", "drop-in_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final void a(Application application, PaymentMethod paymentMethod, i checkoutConfiguration, DropInOverrideParams dropInOverrideParams, k callback) {
        s.i(application, "application");
        s.i(paymentMethod, "paymentMethod");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(dropInOverrideParams, "dropInOverrideParams");
        s.i(callback, "callback");
        try {
            sf.a aVar = sf.a.VERBOSE;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                companion.a().a(aVar, "CO.checkPaymentMethodAvailability", "Checking availability for type - " + paymentMethod.getType(), null);
            }
            String type = paymentMethod.getType();
            if (type == null) {
                throw new CheckoutException("PaymentMethod type is null", null, 2, null);
            }
            b(type, dropInOverrideParams).b(application, paymentMethod, checkoutConfiguration, callback);
        } catch (CheckoutException e11) {
            sf.a aVar2 = sf.a.ERROR;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar2)) {
                companion2.a().a(aVar2, "CO.checkPaymentMethodAvailability", "Unable to initiate " + paymentMethod.getType(), e11);
            }
            callback.g(false, paymentMethod);
        }
    }

    private static final u<?> b(String str, DropInOverrideParams dropInOverrideParams) {
        Throwable th2;
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        Throwable th3;
        sf.a aVar2;
        sf.b bVarA2;
        StringBuilder sb3;
        int iHashCode = str.hashCode();
        u<?> bVar = null;
        if (iHashCode != 525665560) {
            if (iHashCode != 1200873767) {
                try {
                    bVar = new ih.a(dropInOverrideParams, null, null, 6, null);
                } catch (ClassNotFoundException e11) {
                    th3 = e11;
                    aVar2 = sf.a.WARN;
                    b.Companion companion = sf.b.INSTANCE;
                    if (companion.a().b(aVar2)) {
                        bVarA2 = companion.a();
                        sb3 = new StringBuilder();
                        sb3.append("CO.");
                        sb3.append("runCompileOnly");
                        bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", th3);
                    }
                } catch (NoClassDefFoundError e12) {
                    th3 = e12;
                    aVar2 = sf.a.WARN;
                    b.Companion companion2 = sf.b.INSTANCE;
                    if (companion2.a().b(aVar2)) {
                        bVarA2 = companion2.a();
                        sb3 = new StringBuilder();
                        sb3.append("CO.");
                        sb3.append("runCompileOnly");
                        bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", th3);
                    }
                }
            } else {
                bVar = new ih.a(dropInOverrideParams, null, null, 6, null);
            }
        } else if (str.equals("wechatpaySDK")) {
            try {
                bVar = new dm.b();
            } catch (ClassNotFoundException e13) {
                th2 = e13;
                aVar = sf.a.WARN;
                b.Companion companion3 = sf.b.INSTANCE;
                if (companion3.a().b(aVar)) {
                    bVarA = companion3.a();
                    sb2 = new StringBuilder();
                    sb2.append("CO.");
                    sb2.append("runCompileOnly");
                    bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", th2);
                }
            } catch (NoClassDefFoundError e14) {
                th2 = e14;
                aVar = sf.a.WARN;
                b.Companion companion4 = sf.b.INSTANCE;
                if (companion4.a().b(aVar)) {
                    bVarA = companion4.a();
                    sb2 = new StringBuilder();
                    sb2.append("CO.");
                    sb2.append("runCompileOnly");
                    bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", th2);
                }
            }
        } else {
            bVar = new f();
        }
        return bVar == null ? new p() : bVar;
    }
}
