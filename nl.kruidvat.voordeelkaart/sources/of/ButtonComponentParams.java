package of;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: renamed from: of.e, reason: from toString */
/* JADX INFO: compiled from: ButtonComponentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001dR\u0014\u0010 \u001a\u00020\t8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0014\u0010$\u001a\u00020!8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010\u0017R\u0014\u0010)\u001a\u00020'8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010(¨\u0006*"}, d2 = {"Lof/e;", "Lof/j;", "", "Lof/g;", "commonComponentParams", "", "isSubmitButtonVisible", "<init>", "(Lof/g;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/g;", "b", "Z", "f", "()Z", "Lcom/adyen/checkout/components/core/Amount;", "e", "()Lcom/adyen/checkout/components/core/Amount;", "amount", "Lof/b;", "()Lof/b;", "analyticsParams", "h", "clientKey", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "environment", "c", "isCreatedByDropIn", "Ljava/util/Locale;", "()Ljava/util/Locale;", "shopperLocale", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ButtonComponentParams implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CommonComponentParams commonComponentParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitButtonVisible;

    public ButtonComponentParams(CommonComponentParams commonComponentParams, boolean z11) {
        kotlin.jvm.internal.s.i(commonComponentParams, "commonComponentParams");
        this.commonComponentParams = commonComponentParams;
        this.isSubmitButtonVisible = z11;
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
        if (!(other instanceof ButtonComponentParams)) {
            return false;
        }
        ButtonComponentParams buttonComponentParams = (ButtonComponentParams) other;
        return kotlin.jvm.internal.s.e(this.commonComponentParams, buttonComponentParams.commonComponentParams) && this.isSubmitButtonVisible == buttonComponentParams.isSubmitButtonVisible;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    @Override // of.j
    /* JADX INFO: renamed from: h */
    public String getClientKey() {
        return this.commonComponentParams.getClientKey();
    }

    public int hashCode() {
        return (this.commonComponentParams.hashCode() * 31) + Boolean.hashCode(this.isSubmitButtonVisible);
    }

    public String toString() {
        return "ButtonComponentParams(commonComponentParams=" + this.commonComponentParams + ", isSubmitButtonVisible=" + this.isSubmitButtonVisible + ")";
    }
}
