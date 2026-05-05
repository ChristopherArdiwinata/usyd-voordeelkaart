package ef;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import df.AnalyticsConfiguration;
import ef.h;
import ef.m;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseConfigurationBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u00020\u0004B!\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\rJ\u0015\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0000H$¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0011R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\n\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R$\u0010/\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010+\u001a\u0004\b\u001d\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lef/h;", "Lef/m;", "ConfigurationT", "BuilderT", "", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "<init>", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "(Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "h", "(Ljava/util/Locale;)Lef/h;", "b", "()Lef/m;", "a", "Ljava/util/Locale;", "g", "()Ljava/util/Locale;", "setShopperLocale", "(Ljava/util/Locale;)V", "Lcom/adyen/checkout/core/Environment;", "f", "()Lcom/adyen/checkout/core/Environment;", "setEnvironment", "(Lcom/adyen/checkout/core/Environment;)V", "c", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setClientKey", "(Ljava/lang/String;)V", "Ldf/g;", "d", "Ldf/g;", "()Ldf/g;", "setAnalyticsConfiguration", "(Ldf/g;)V", "analyticsConfiguration", "Lcom/adyen/checkout/components/core/Amount;", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "setAmount", "(Lcom/adyen/checkout/components/core/Amount;)V", "amount", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class h<ConfigurationT extends m, BuilderT extends h<ConfigurationT, BuilderT>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Locale shopperLocale;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Environment environment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String clientKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AnalyticsConfiguration analyticsConfiguration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Amount amount;

    public h(Locale locale, Environment environment, String clientKey) {
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(clientKey, "clientKey");
        this.shopperLocale = locale;
        this.environment = environment;
        this.clientKey = clientKey;
        if (!pf.p.f61449a.a(clientKey, environment)) {
            throw new CheckoutException("Client key is not valid.", null, 2, null);
        }
    }

    public final ConfigurationT a() {
        Locale locale = this.shopperLocale;
        if (locale == null || xf.d.b(locale)) {
            return (ConfigurationT) b();
        }
        throw new CheckoutException("Invalid shopper locale: " + this.shopperLocale + ".", null, 2, null);
    }

    protected abstract ConfigurationT b();

    /* JADX INFO: renamed from: c, reason: from getter */
    protected final Amount getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    protected final AnalyticsConfiguration getAnalyticsConfiguration() {
        return this.analyticsConfiguration;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    protected final String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    protected final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    protected final Locale getShopperLocale() {
        return this.shopperLocale;
    }

    public final BuilderT h(Locale shopperLocale) {
        kotlin.jvm.internal.s.i(shopperLocale, "shopperLocale");
        this.shopperLocale = shopperLocale;
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type BuilderT of com.adyen.checkout.components.core.internal.BaseConfigurationBuilder");
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Environment environment, String clientKey) {
        this(null, environment, clientKey);
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(clientKey, "clientKey");
    }
}
