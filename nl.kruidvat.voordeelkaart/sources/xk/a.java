package xk;

import com.adyen.checkout.core.Environment;
import com.adyen.checkout.sessions.core.SessionSetupConfiguration;
import com.adyen.checkout.sessions.core.SessionSetupInstallmentOptions;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.u;
import l30.v;
import l30.z;
import of.SessionInstallmentConfiguration;
import of.SessionInstallmentOptionsParams;
import of.SessionParams;
import sf.b;
import tk.CheckoutSession;
import wk.SessionDetails;
import x60.r;
import xf.d;

/* JADX INFO: compiled from: SessionParamsFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lxk/a;", "", "<init>", "()V", "Lwk/a;", "Lof/r;", "d", "(Lwk/a;)Lof/r;", "", "shopperLocaleString", "Ljava/util/Locale;", "c", "(Ljava/lang/String;)Ljava/util/Locale;", "Ltk/a;", "checkoutSession", "a", "(Ltk/a;)Lof/r;", "sessionDetails", "b", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f87631a = new a();

    private a() {
    }

    private final Locale c(String shopperLocaleString) {
        Object objB;
        Object obj = null;
        if (shopperLocaleString == null) {
            return null;
        }
        try {
            u.Companion companion = u.INSTANCE;
            objB = u.b(d.a(shopperLocaleString));
        } catch (Throwable th2) {
            u.Companion companion2 = u.INSTANCE;
            objB = u.b(v.a(th2));
        }
        if (u.e(objB) == null) {
            obj = objB;
        } else {
            a aVar = f87631a;
            sf.a aVar2 = sf.a.ERROR;
            b.Companion companion3 = b.INSTANCE;
            if (companion3.a().b(aVar2)) {
                String name = aVar.getClass().getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                b bVarA = companion3.a();
                bVarA.a(aVar2, "CO." + name, "Failed to parse sessions locale " + shopperLocaleString, null);
            }
        }
        return (Locale) obj;
    }

    private final SessionParams d(SessionDetails sessionDetails) {
        Map mapS;
        Map<String, SessionSetupInstallmentOptions> installmentOptions;
        Environment environment = sessionDetails.getEnvironment();
        String clientKey = sessionDetails.getClientKey();
        SessionSetupConfiguration sessionSetupConfiguration = sessionDetails.getSessionSetupConfiguration();
        Boolean enableStoreDetails = sessionSetupConfiguration != null ? sessionSetupConfiguration.getEnableStoreDetails() : null;
        SessionSetupConfiguration sessionSetupConfiguration2 = sessionDetails.getSessionSetupConfiguration();
        if (sessionSetupConfiguration2 == null || (installmentOptions = sessionSetupConfiguration2.getInstallmentOptions()) == null) {
            mapS = null;
        } else {
            ArrayList arrayList = new ArrayList(installmentOptions.size());
            for (Map.Entry<String, SessionSetupInstallmentOptions> entry : installmentOptions.entrySet()) {
                String key = entry.getKey();
                SessionSetupInstallmentOptions value = entry.getValue();
                List<String> plans = value != null ? value.getPlans() : null;
                SessionSetupInstallmentOptions value2 = entry.getValue();
                Integer preselectedValue = value2 != null ? value2.getPreselectedValue() : null;
                SessionSetupInstallmentOptions value3 = entry.getValue();
                arrayList.add(z.a(key, new SessionInstallmentOptionsParams(plans, preselectedValue, value3 != null ? value3.getValues() : null)));
            }
            mapS = r0.s(arrayList);
        }
        SessionSetupConfiguration sessionSetupConfiguration3 = sessionDetails.getSessionSetupConfiguration();
        SessionInstallmentConfiguration sessionInstallmentConfiguration = new SessionInstallmentConfiguration(mapS, sessionSetupConfiguration3 != null ? Boolean.valueOf(sessionSetupConfiguration3.getShowInstallmentAmount()) : null);
        SessionSetupConfiguration sessionSetupConfiguration4 = sessionDetails.getSessionSetupConfiguration();
        return new SessionParams(environment, clientKey, enableStoreDetails, sessionInstallmentConfiguration, sessionSetupConfiguration4 != null ? sessionSetupConfiguration4.getShowRemovePaymentMethodButton() : null, sessionDetails.getAmount(), sessionDetails.getReturnUrl(), c(sessionDetails.getShopperLocale()));
    }

    public final SessionParams a(CheckoutSession checkoutSession) {
        s.i(checkoutSession, "checkoutSession");
        return d(wk.b.a(checkoutSession));
    }

    public final SessionParams b(SessionDetails sessionDetails) {
        s.i(sessionDetails, "sessionDetails");
        return d(sessionDetails);
    }
}
