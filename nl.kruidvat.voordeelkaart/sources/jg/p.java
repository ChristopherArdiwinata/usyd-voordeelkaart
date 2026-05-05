package jg;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import sf.b;
import tk.CheckoutSession;

/* JADX INFO: compiled from: DropInSavedStateHandleContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljg/p;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "Ldf/i;", "checkoutConfiguration", "Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;", "paymentMethodsApiResponse", "Landroid/content/ComponentName;", "service", "Ll30/j0;", "b", "(Landroid/content/Intent;Ldf/i;Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;Landroid/content/ComponentName;)V", "Ltk/a;", "checkoutSession", "c", "(Landroid/content/Intent;Ldf/i;Ltk/a;Landroid/content/ComponentName;)V", "Landroid/os/Bundle;", "bundle", "", "a", "(Landroid/os/Bundle;)Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f42136a = new p();

    private p() {
    }

    public final boolean a(Bundle bundle) {
        if (bundle == null) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = p.class.getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Failed to initialize - bundle is null", null);
            }
            return false;
        }
        if (bundle.containsKey("DROP_IN_SERVICE_KEY") && bundle.containsKey("CHECKOUT_CONFIGURATION_KEY")) {
            return true;
        }
        sf.a aVar2 = sf.a.ERROR;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = p.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "Failed to initialize - bundle does not have the required keys", null);
        }
        return false;
    }

    public final void b(Intent intent, df.i checkoutConfiguration, PaymentMethodsApiResponse paymentMethodsApiResponse, ComponentName service) {
        kotlin.jvm.internal.s.i(intent, "intent");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(paymentMethodsApiResponse, "paymentMethodsApiResponse");
        kotlin.jvm.internal.s.i(service, "service");
        intent.putExtra("PAYMENT_METHODS_RESPONSE_KEY", paymentMethodsApiResponse);
        intent.putExtra("CHECKOUT_CONFIGURATION_KEY", checkoutConfiguration);
        intent.putExtra("DROP_IN_SERVICE_KEY", service);
    }

    public final void c(Intent intent, df.i checkoutConfiguration, CheckoutSession checkoutSession, ComponentName service) {
        kotlin.jvm.internal.s.i(intent, "intent");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(checkoutSession, "checkoutSession");
        kotlin.jvm.internal.s.i(service, "service");
        PaymentMethodsApiResponse paymentMethodsApiResponse = checkoutSession.getSessionSetupResponse().getPaymentMethodsApiResponse();
        if (paymentMethodsApiResponse == null) {
            paymentMethodsApiResponse = new PaymentMethodsApiResponse(null, null, 3, null);
        }
        b(intent, checkoutConfiguration, paymentMethodsApiResponse, service);
        intent.putExtra("SESSION_KEY", wk.b.a(checkoutSession));
    }
}
