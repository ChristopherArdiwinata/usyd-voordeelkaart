package of;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: renamed from: of.r, reason: from toString */
/* JADX INFO: compiled from: SessionParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b&\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001a\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b'\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b*\u0010,¨\u0006-"}, d2 = {"Lof/r;", "", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "", "enableStoreDetails", "Lof/p;", "installmentConfiguration", "showRemovePaymentMethodButton", "Lcom/adyen/checkout/components/core/Amount;", "amount", "returnUrl", "Ljava/util/Locale;", "shopperLocale", "<init>", "(Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Ljava/lang/Boolean;Lof/p;Ljava/lang/Boolean;Lcom/adyen/checkout/components/core/Amount;Ljava/lang/String;Ljava/util/Locale;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "b", "Ljava/lang/String;", "c", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lof/p;", "e", "()Lof/p;", "h", "f", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "g", "Ljava/util/Locale;", "()Ljava/util/Locale;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SessionParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String clientKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean enableStoreDetails;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final SessionInstallmentConfiguration installmentConfiguration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean showRemovePaymentMethodButton;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String returnUrl;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Locale shopperLocale;

    public SessionParams(Environment environment, String clientKey, Boolean bool, SessionInstallmentConfiguration sessionInstallmentConfiguration, Boolean bool2, Amount amount, String str, Locale locale) {
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(clientKey, "clientKey");
        this.environment = environment;
        this.clientKey = clientKey;
        this.enableStoreDetails = bool;
        this.installmentConfiguration = sessionInstallmentConfiguration;
        this.showRemovePaymentMethodButton = bool2;
        this.amount = amount;
        this.returnUrl = str;
        this.shopperLocale = locale;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getEnableStoreDetails() {
        return this.enableStoreDetails;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SessionInstallmentConfiguration getInstallmentConfiguration() {
        return this.installmentConfiguration;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionParams)) {
            return false;
        }
        SessionParams sessionParams = (SessionParams) other;
        return kotlin.jvm.internal.s.e(this.environment, sessionParams.environment) && kotlin.jvm.internal.s.e(this.clientKey, sessionParams.clientKey) && kotlin.jvm.internal.s.e(this.enableStoreDetails, sessionParams.enableStoreDetails) && kotlin.jvm.internal.s.e(this.installmentConfiguration, sessionParams.installmentConfiguration) && kotlin.jvm.internal.s.e(this.showRemovePaymentMethodButton, sessionParams.showRemovePaymentMethodButton) && kotlin.jvm.internal.s.e(this.amount, sessionParams.amount) && kotlin.jvm.internal.s.e(this.returnUrl, sessionParams.returnUrl) && kotlin.jvm.internal.s.e(this.shopperLocale, sessionParams.shopperLocale);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getReturnUrl() {
        return this.returnUrl;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Locale getShopperLocale() {
        return this.shopperLocale;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getShowRemovePaymentMethodButton() {
        return this.showRemovePaymentMethodButton;
    }

    public int hashCode() {
        int iHashCode = ((this.environment.hashCode() * 31) + this.clientKey.hashCode()) * 31;
        Boolean bool = this.enableStoreDetails;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        SessionInstallmentConfiguration sessionInstallmentConfiguration = this.installmentConfiguration;
        int iHashCode3 = (iHashCode2 + (sessionInstallmentConfiguration == null ? 0 : sessionInstallmentConfiguration.hashCode())) * 31;
        Boolean bool2 = this.showRemovePaymentMethodButton;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Amount amount = this.amount;
        int iHashCode5 = (iHashCode4 + (amount == null ? 0 : amount.hashCode())) * 31;
        String str = this.returnUrl;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Locale locale = this.shopperLocale;
        return iHashCode6 + (locale != null ? locale.hashCode() : 0);
    }

    public String toString() {
        return "SessionParams(environment=" + this.environment + ", clientKey=" + this.clientKey + ", enableStoreDetails=" + this.enableStoreDetails + ", installmentConfiguration=" + this.installmentConfiguration + ", showRemovePaymentMethodButton=" + this.showRemovePaymentMethodButton + ", amount=" + this.amount + ", returnUrl=" + this.returnUrl + ", shopperLocale=" + this.shopperLocale + ")";
    }
}
