package kg;

import android.os.Bundle;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import of.AnalyticsParams;

/* JADX INFO: renamed from: kg.d, reason: from toString */
/* JADX INFO: compiled from: DropInParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b \b\u0080\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0084\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b+\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b&\u00101\u001a\u0004\b4\u00103R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\"\u00107\u001a\u0004\b(\u00108R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b2\u00109\u001a\u0004\b5\u0010:¨\u0006;"}, d2 = {"Lkg/d;", "", "Ljava/util/Locale;", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "Lof/b;", "analyticsParams", "Lcom/adyen/checkout/components/core/Amount;", "amount", "", "showPreselectedStoredPaymentMethod", "skipListWhenSinglePaymentMethod", "isRemovingStoredPaymentMethodsEnabled", "Landroid/os/Bundle;", "additionalDataForDropInService", "", "Lkg/f;", "overriddenPaymentMethodInformation", "<init>", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Lof/b;Lcom/adyen/checkout/components/core/Amount;ZZZLandroid/os/Bundle;Ljava/util/Map;)V", "a", "(Ljava/util/Locale;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Lof/b;Lcom/adyen/checkout/components/core/Amount;ZZZLandroid/os/Bundle;Ljava/util/Map;)Lkg/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Locale;", "i", "()Ljava/util/Locale;", "b", "Lcom/adyen/checkout/core/Environment;", "g", "()Lcom/adyen/checkout/core/Environment;", "c", "Ljava/lang/String;", "f", "d", "Lof/b;", "e", "()Lof/b;", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "Z", "j", "()Z", "k", "h", "l", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "Ljava/util/Map;", "()Ljava/util/Map;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DropInParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String clientKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final AnalyticsParams analyticsParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showPreselectedStoredPaymentMethod;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean skipListWhenSinglePaymentMethod;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRemovingStoredPaymentMethodsEnabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final Bundle additionalDataForDropInService;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, DropInPaymentMethodInformation> overriddenPaymentMethodInformation;

    public DropInParams(Locale shopperLocale, Environment environment, String clientKey, AnalyticsParams analyticsParams, Amount amount, boolean z11, boolean z12, boolean z13, Bundle bundle, Map<String, DropInPaymentMethodInformation> overriddenPaymentMethodInformation) {
        kotlin.jvm.internal.s.i(shopperLocale, "shopperLocale");
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(clientKey, "clientKey");
        kotlin.jvm.internal.s.i(analyticsParams, "analyticsParams");
        kotlin.jvm.internal.s.i(overriddenPaymentMethodInformation, "overriddenPaymentMethodInformation");
        this.shopperLocale = shopperLocale;
        this.environment = environment;
        this.clientKey = clientKey;
        this.analyticsParams = analyticsParams;
        this.amount = amount;
        this.showPreselectedStoredPaymentMethod = z11;
        this.skipListWhenSinglePaymentMethod = z12;
        this.isRemovingStoredPaymentMethodsEnabled = z13;
        this.additionalDataForDropInService = bundle;
        this.overriddenPaymentMethodInformation = overriddenPaymentMethodInformation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DropInParams b(DropInParams dropInParams, Locale locale, Environment environment, String str, AnalyticsParams analyticsParams, Amount amount, boolean z11, boolean z12, boolean z13, Bundle bundle, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            locale = dropInParams.shopperLocale;
        }
        if ((i11 & 2) != 0) {
            environment = dropInParams.environment;
        }
        if ((i11 & 4) != 0) {
            str = dropInParams.clientKey;
        }
        if ((i11 & 8) != 0) {
            analyticsParams = dropInParams.analyticsParams;
        }
        if ((i11 & 16) != 0) {
            amount = dropInParams.amount;
        }
        if ((i11 & 32) != 0) {
            z11 = dropInParams.showPreselectedStoredPaymentMethod;
        }
        if ((i11 & 64) != 0) {
            z12 = dropInParams.skipListWhenSinglePaymentMethod;
        }
        if ((i11 & 128) != 0) {
            z13 = dropInParams.isRemovingStoredPaymentMethodsEnabled;
        }
        if ((i11 & 256) != 0) {
            bundle = dropInParams.additionalDataForDropInService;
        }
        if ((i11 & 512) != 0) {
            map = dropInParams.overriddenPaymentMethodInformation;
        }
        Bundle bundle2 = bundle;
        Map map2 = map;
        boolean z14 = z12;
        boolean z15 = z13;
        Amount amount2 = amount;
        boolean z16 = z11;
        return dropInParams.a(locale, environment, str, analyticsParams, amount2, z16, z14, z15, bundle2, map2);
    }

    public final DropInParams a(Locale shopperLocale, Environment environment, String clientKey, AnalyticsParams analyticsParams, Amount amount, boolean showPreselectedStoredPaymentMethod, boolean skipListWhenSinglePaymentMethod, boolean isRemovingStoredPaymentMethodsEnabled, Bundle additionalDataForDropInService, Map<String, DropInPaymentMethodInformation> overriddenPaymentMethodInformation) {
        kotlin.jvm.internal.s.i(shopperLocale, "shopperLocale");
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(clientKey, "clientKey");
        kotlin.jvm.internal.s.i(analyticsParams, "analyticsParams");
        kotlin.jvm.internal.s.i(overriddenPaymentMethodInformation, "overriddenPaymentMethodInformation");
        return new DropInParams(shopperLocale, environment, clientKey, analyticsParams, amount, showPreselectedStoredPaymentMethod, skipListWhenSinglePaymentMethod, isRemovingStoredPaymentMethodsEnabled, additionalDataForDropInService, overriddenPaymentMethodInformation);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Bundle getAdditionalDataForDropInService() {
        return this.additionalDataForDropInService;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final AnalyticsParams getAnalyticsParams() {
        return this.analyticsParams;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropInParams)) {
            return false;
        }
        DropInParams dropInParams = (DropInParams) other;
        return kotlin.jvm.internal.s.e(this.shopperLocale, dropInParams.shopperLocale) && kotlin.jvm.internal.s.e(this.environment, dropInParams.environment) && kotlin.jvm.internal.s.e(this.clientKey, dropInParams.clientKey) && kotlin.jvm.internal.s.e(this.analyticsParams, dropInParams.analyticsParams) && kotlin.jvm.internal.s.e(this.amount, dropInParams.amount) && this.showPreselectedStoredPaymentMethod == dropInParams.showPreselectedStoredPaymentMethod && this.skipListWhenSinglePaymentMethod == dropInParams.skipListWhenSinglePaymentMethod && this.isRemovingStoredPaymentMethodsEnabled == dropInParams.isRemovingStoredPaymentMethodsEnabled && kotlin.jvm.internal.s.e(this.additionalDataForDropInService, dropInParams.additionalDataForDropInService) && kotlin.jvm.internal.s.e(this.overriddenPaymentMethodInformation, dropInParams.overriddenPaymentMethodInformation);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    public final Map<String, DropInPaymentMethodInformation> h() {
        return this.overriddenPaymentMethodInformation;
    }

    public int hashCode() {
        int iHashCode = ((((((this.shopperLocale.hashCode() * 31) + this.environment.hashCode()) * 31) + this.clientKey.hashCode()) * 31) + this.analyticsParams.hashCode()) * 31;
        Amount amount = this.amount;
        int iHashCode2 = (((((((iHashCode + (amount == null ? 0 : amount.hashCode())) * 31) + Boolean.hashCode(this.showPreselectedStoredPaymentMethod)) * 31) + Boolean.hashCode(this.skipListWhenSinglePaymentMethod)) * 31) + Boolean.hashCode(this.isRemovingStoredPaymentMethodsEnabled)) * 31;
        Bundle bundle = this.additionalDataForDropInService;
        return ((iHashCode2 + (bundle != null ? bundle.hashCode() : 0)) * 31) + this.overriddenPaymentMethodInformation.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Locale getShopperLocale() {
        return this.shopperLocale;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getShowPreselectedStoredPaymentMethod() {
        return this.showPreselectedStoredPaymentMethod;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getSkipListWhenSinglePaymentMethod() {
        return this.skipListWhenSinglePaymentMethod;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsRemovingStoredPaymentMethodsEnabled() {
        return this.isRemovingStoredPaymentMethodsEnabled;
    }

    public String toString() {
        return "DropInParams(shopperLocale=" + this.shopperLocale + ", environment=" + this.environment + ", clientKey=" + this.clientKey + ", analyticsParams=" + this.analyticsParams + ", amount=" + this.amount + ", showPreselectedStoredPaymentMethod=" + this.showPreselectedStoredPaymentMethod + ", skipListWhenSinglePaymentMethod=" + this.skipListWhenSinglePaymentMethod + ", isRemovingStoredPaymentMethodsEnabled=" + this.isRemovingStoredPaymentMethodsEnabled + ", additionalDataForDropInService=" + this.additionalDataForDropInService + ", overriddenPaymentMethodInformation=" + this.overriddenPaymentMethodInformation + ")";
    }
}
