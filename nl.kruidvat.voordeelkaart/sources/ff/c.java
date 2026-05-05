package ff;

import android.app.Application;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.AnalyticsParams;

/* JADX INFO: compiled from: AnalyticsManagerFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJY\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lff/c;", "", "<init>", "()V", "Lof/j;", "componentParams", "Landroid/app/Application;", "application", "Lff/f;", "source", "", "sessionId", "Lff/b;", "b", "(Lof/j;Landroid/app/Application;Lff/f;Ljava/lang/String;)Lff/b;", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "clientKey", "Lof/b;", "analyticsParams", "", "isCreatedByDropIn", "Lcom/adyen/checkout/components/core/Amount;", "amount", "a", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Lof/b;ZLcom/adyen/checkout/components/core/Amount;Landroid/app/Application;Lff/f;Ljava/lang/String;)Lff/b;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public final b a(Locale shopperLocale, Environment environment, String clientKey, AnalyticsParams analyticsParams, boolean isCreatedByDropIn, Amount amount, Application application, f source, String sessionId) {
        s.i(shopperLocale, "shopperLocale");
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        s.i(analyticsParams, "analyticsParams");
        s.i(application, "application");
        s.i(source, "source");
        return new h(new gf.b(new hf.c(), new hf.d(), new hf.b(), new jf.d(new kf.a(tf.d.f73714a.a(environment), null, 2, null), clientKey, 50, 5, 5), new jf.e(application, shopperLocale, isCreatedByDropIn, analyticsParams.getLevel(), amount, source, sessionId), new jf.c()), analyticsParams, null, 4, null);
    }

    public final b b(of.j componentParams, Application application, f source, String sessionId) {
        s.i(componentParams, "componentParams");
        s.i(application, "application");
        s.i(source, "source");
        return a(componentParams.getShopperLocale(), componentParams.getEnvironment(), componentParams.getClientKey(), componentParams.getAnalyticsParams(), componentParams.getIsCreatedByDropIn(), componentParams.getAmount(), application, source, sessionId);
    }
}
