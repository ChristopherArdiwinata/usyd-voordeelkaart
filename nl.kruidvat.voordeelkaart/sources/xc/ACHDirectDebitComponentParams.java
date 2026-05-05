package xc;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.AnalyticsParams;
import of.CommonComponentParams;
import of.j;
import pl.g;

/* JADX INFO: renamed from: xc.a, reason: from toString */
/* JADX INFO: compiled from: ACHDirectDebitComponentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0016\u0010$\u001a\u0004\u0018\u00010!8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010&R\u0014\u0010)\u001a\u00020\f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010\u000eR\u0014\u0010,\u001a\u00020*8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010+R\u0014\u0010-\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR\u0014\u00100\u001a\u00020.8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010/¨\u00061"}, d2 = {"Lxc/a;", "Lof/j;", "", "Lof/g;", "commonComponentParams", "", "isSubmitButtonVisible", "Lpl/g;", "addressParams", "isStorePaymentFieldVisible", "<init>", "(Lof/g;ZLpl/g;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/g;", "b", "Z", "i", "()Z", "c", "Lpl/g;", "f", "()Lpl/g;", "d", "g", "Lcom/adyen/checkout/components/core/Amount;", "e", "()Lcom/adyen/checkout/components/core/Amount;", "amount", "Lof/b;", "()Lof/b;", "analyticsParams", "h", "clientKey", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "environment", "isCreatedByDropIn", "Ljava/util/Locale;", "()Ljava/util/Locale;", "shopperLocale", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ACHDirectDebitComponentParams implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CommonComponentParams commonComponentParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitButtonVisible;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final g addressParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isStorePaymentFieldVisible;

    public ACHDirectDebitComponentParams(CommonComponentParams commonComponentParams, boolean z11, g addressParams, boolean z12) {
        s.i(commonComponentParams, "commonComponentParams");
        s.i(addressParams, "addressParams");
        this.commonComponentParams = commonComponentParams;
        this.isSubmitButtonVisible = z11;
        this.addressParams = addressParams;
        this.isStorePaymentFieldVisible = z12;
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
        if (!(other instanceof ACHDirectDebitComponentParams)) {
            return false;
        }
        ACHDirectDebitComponentParams aCHDirectDebitComponentParams = (ACHDirectDebitComponentParams) other;
        return s.e(this.commonComponentParams, aCHDirectDebitComponentParams.commonComponentParams) && this.isSubmitButtonVisible == aCHDirectDebitComponentParams.isSubmitButtonVisible && s.e(this.addressParams, aCHDirectDebitComponentParams.addressParams) && this.isStorePaymentFieldVisible == aCHDirectDebitComponentParams.isStorePaymentFieldVisible;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final g getAddressParams() {
        return this.addressParams;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsStorePaymentFieldVisible() {
        return this.isStorePaymentFieldVisible;
    }

    @Override // of.j
    /* JADX INFO: renamed from: h */
    public String getClientKey() {
        return this.commonComponentParams.getClientKey();
    }

    public int hashCode() {
        return (((((this.commonComponentParams.hashCode() * 31) + Boolean.hashCode(this.isSubmitButtonVisible)) * 31) + this.addressParams.hashCode()) * 31) + Boolean.hashCode(this.isStorePaymentFieldVisible);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    public String toString() {
        return "ACHDirectDebitComponentParams(commonComponentParams=" + this.commonComponentParams + ", isSubmitButtonVisible=" + this.isSubmitButtonVisible + ", addressParams=" + this.addressParams + ", isStorePaymentFieldVisible=" + this.isStorePaymentFieldVisible + ")";
    }
}
