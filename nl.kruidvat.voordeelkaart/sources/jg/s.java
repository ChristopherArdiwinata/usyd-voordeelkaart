package jg;

import android.app.Application;
import androidx.view.AbstractC1385a;
import androidx.view.ComponentActivity;
import androidx.view.d1;
import androidx.view.s0;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import ff.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kg.DropInParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import of.AnalyticsParams;
import wk.SessionDetails;

/* JADX INFO: compiled from: DropInViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0017\u001a\u00028\u0000\"\b\b\u0000\u0010\u0010*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001e¨\u0006 "}, d2 = {"Ljg/s;", "Landroidx/lifecycle/a;", "Landroidx/activity/ComponentActivity;", "activity", "Lxf/c;", "localeProvider", "<init>", "(Landroidx/activity/ComponentActivity;Lxf/c;)V", "Ldf/i;", "checkoutConfiguration", "Lwk/a;", "sessionDetails", "Lkg/d;", "g", "(Ldf/i;Lwk/a;)Lkg/d;", "Landroidx/lifecycle/d1;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/s0;", "handle", "f", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/s0;)Landroidx/lifecycle/d1;", "Ljava/util/Locale;", "e", "Ljava/util/Locale;", "deviceLocale", "Landroid/app/Application;", "Landroid/app/Application;", "application", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s extends AbstractC1385a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Locale deviceLocale;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    public /* synthetic */ s(ComponentActivity componentActivity, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(componentActivity, (i11 & 2) != 0 ? new xf.c() : cVar);
    }

    private final DropInParams g(df.i checkoutConfiguration, SessionDetails sessionDetails) {
        return new kg.e().c(checkoutConfiguration, this.deviceLocale, sessionDetails != null ? xk.a.f87631a.b(sessionDetails) : null);
    }

    @Override // androidx.view.AbstractC1385a
    protected <T extends d1> T f(String key, Class<T> modelClass, s0 handle) {
        List listN;
        List<PaymentMethod> paymentMethods;
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(modelClass, "modelClass");
        kotlin.jvm.internal.s.i(handle, "handle");
        r rVar = new r(handle);
        df.i iVarC = rVar.c();
        if (iVarC == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        DropInParams dropInParamsG = g(iVarC, rVar.g());
        t.a(rVar, dropInParamsG.h());
        PaymentMethodsApiResponse paymentMethodsApiResponseE = rVar.e();
        if (paymentMethodsApiResponseE == null || (paymentMethods = paymentMethodsApiResponseE.getPaymentMethods()) == null) {
            listN = null;
        } else {
            listN = new ArrayList();
            Iterator<T> it = paymentMethods.iterator();
            while (it.hasNext()) {
                String type = ((PaymentMethod) it.next()).getType();
                if (type != null) {
                    listN.add(type);
                }
            }
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        kf.d dVar = new kf.d(new kf.e(tf.d.f73714a.b(dropInParamsG.getEnvironment()), null, 2, null));
        ff.c cVar = new ff.c();
        Locale shopperLocale = dropInParamsG.getShopperLocale();
        Environment environment = dropInParamsG.getEnvironment();
        String clientKey = dropInParamsG.getClientKey();
        AnalyticsParams analyticsParams = dropInParamsG.getAnalyticsParams();
        Amount amount = dropInParamsG.getAmount();
        Application application = this.application;
        f.DropIn dropIn = new f.DropIn(listN);
        SessionDetails sessionDetailsG = rVar.g();
        return new com.adyen.checkout.dropin.internal.ui.g(rVar, dVar, cVar.a(shopperLocale, environment, clientKey, analyticsParams, true, amount, application, dropIn, sessionDetailsG != null ? sessionDetailsG.getId() : null), dropInParamsG, new q(), null, 32, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ComponentActivity activity, xf.c localeProvider) {
        super(activity, activity.getIntent().getExtras());
        kotlin.jvm.internal.s.i(activity, "activity");
        kotlin.jvm.internal.s.i(localeProvider, "localeProvider");
        this.deviceLocale = localeProvider.a(activity);
        Application application = activity.getApplication();
        kotlin.jvm.internal.s.h(application, "getApplication(...)");
        this.application = application;
    }
}
