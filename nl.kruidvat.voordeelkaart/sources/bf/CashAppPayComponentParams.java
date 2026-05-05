package bf;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.AnalyticsParams;
import of.CommonComponentParams;
import of.j;

/* JADX INFO: renamed from: bf.b, reason: from toString */
/* JADX INFO: compiled from: CashAppPayComponentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b)\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b*\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010\u0012R\u0016\u0010/\u001a\u0004\u0018\u00010-8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010.R\u0014\u00102\u001a\u0002008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u00101R\u0014\u00103\u001a\u00020\t8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010\u0012R\u0014\u00106\u001a\u0002048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u00105R\u0014\u00107\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010\u001fR\u0014\u0010:\u001a\u0002088\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u00109¨\u0006;"}, d2 = {"Lbf/b;", "Lof/j;", "", "Lof/g;", "commonComponentParams", "", "isSubmitButtonVisible", "Lxe/e;", "cashAppPayEnvironment", "", "returnUrl", "showStorePaymentField", "storePaymentMethod", "clientId", "scopeId", "<init>", "(Lof/g;ZLxe/e;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "m", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/g;", "b", "Z", "l", "()Z", "c", "Lxe/e;", "f", "()Lxe/e;", "d", "Ljava/lang/String;", "g", "e", "j", "k", "getClientId", "h", "i", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "amount", "Lof/b;", "()Lof/b;", "analyticsParams", "clientKey", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "environment", "isCreatedByDropIn", "Ljava/util/Locale;", "()Ljava/util/Locale;", "shopperLocale", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CashAppPayComponentParams implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CommonComponentParams commonComponentParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitButtonVisible;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final xe.e cashAppPayEnvironment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String returnUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showStorePaymentField;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean storePaymentMethod;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String clientId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String scopeId;

    public CashAppPayComponentParams(CommonComponentParams commonComponentParams, boolean z11, xe.e cashAppPayEnvironment, String str, boolean z12, boolean z13, String str2, String str3) {
        s.i(commonComponentParams, "commonComponentParams");
        s.i(cashAppPayEnvironment, "cashAppPayEnvironment");
        this.commonComponentParams = commonComponentParams;
        this.isSubmitButtonVisible = z11;
        this.cashAppPayEnvironment = cashAppPayEnvironment;
        this.returnUrl = str;
        this.showStorePaymentField = z12;
        this.storePaymentMethod = z13;
        this.clientId = str2;
        this.scopeId = str3;
    }

    @Override // of.j
    /* JADX INFO: renamed from: a */
    public Locale getShopperLocale() {
        return this.commonComponentParams.getShopperLocale();
    }

    @Override // of.j
    /* JADX INFO: renamed from: b */
    public AnalyticsParams getAnalyticsParams() {
        return this.commonComponentParams.getAnalyticsParams();
    }

    @Override // of.j
    /* JADX INFO: renamed from: c */
    public boolean getIsCreatedByDropIn() {
        return this.commonComponentParams.getIsCreatedByDropIn();
    }

    @Override // of.j
    /* JADX INFO: renamed from: d */
    public Environment getEnvironment() {
        return this.commonComponentParams.getEnvironment();
    }

    @Override // of.j
    /* JADX INFO: renamed from: e */
    public Amount getAmount() {
        return this.commonComponentParams.getAmount();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashAppPayComponentParams)) {
            return false;
        }
        CashAppPayComponentParams cashAppPayComponentParams = (CashAppPayComponentParams) other;
        return s.e(this.commonComponentParams, cashAppPayComponentParams.commonComponentParams) && this.isSubmitButtonVisible == cashAppPayComponentParams.isSubmitButtonVisible && this.cashAppPayEnvironment == cashAppPayComponentParams.cashAppPayEnvironment && s.e(this.returnUrl, cashAppPayComponentParams.returnUrl) && this.showStorePaymentField == cashAppPayComponentParams.showStorePaymentField && this.storePaymentMethod == cashAppPayComponentParams.storePaymentMethod && s.e(this.clientId, cashAppPayComponentParams.clientId) && s.e(this.scopeId, cashAppPayComponentParams.scopeId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final xe.e getCashAppPayEnvironment() {
        return this.cashAppPayEnvironment;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getReturnUrl() {
        return this.returnUrl;
    }

    @Override // of.j
    /* JADX INFO: renamed from: h */
    public String getClientKey() {
        return this.commonComponentParams.getClientKey();
    }

    public int hashCode() {
        int iHashCode = ((((this.commonComponentParams.hashCode() * 31) + Boolean.hashCode(this.isSubmitButtonVisible)) * 31) + this.cashAppPayEnvironment.hashCode()) * 31;
        String str = this.returnUrl;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showStorePaymentField)) * 31) + Boolean.hashCode(this.storePaymentMethod)) * 31;
        String str2 = this.clientId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scopeId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getScopeId() {
        return this.scopeId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getShowStorePaymentField() {
        return this.showStorePaymentField;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getStorePaymentMethod() {
        return this.storePaymentMethod;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    public final String m() {
        String str = this.clientId;
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public String toString() {
        return "CashAppPayComponentParams(commonComponentParams=" + this.commonComponentParams + ", isSubmitButtonVisible=" + this.isSubmitButtonVisible + ", cashAppPayEnvironment=" + this.cashAppPayEnvironment + ", returnUrl=" + this.returnUrl + ", showStorePaymentField=" + this.showStorePaymentField + ", storePaymentMethod=" + this.storePaymentMethod + ", clientId=" + this.clientId + ", scopeId=" + this.scopeId + ")";
    }
}
