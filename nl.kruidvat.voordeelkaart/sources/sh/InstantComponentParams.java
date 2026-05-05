package sh;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.AnalyticsParams;
import of.CommonComponentParams;
import of.j;

/* JADX INFO: renamed from: sh.a, reason: from toString */
/* JADX INFO: compiled from: InstantComponentParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001eR\u0014\u0010!\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010\nR\u0014\u0010%\u001a\u00020\"8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00108\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020)8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010*¨\u0006,"}, d2 = {"Lsh/a;", "Lof/j;", "Lof/g;", "commonComponentParams", "Ldf/b;", "actionHandlingMethod", "<init>", "(Lof/g;Ldf/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/g;", "b", "Ldf/b;", "f", "()Ldf/b;", "Lcom/adyen/checkout/components/core/Amount;", "e", "()Lcom/adyen/checkout/components/core/Amount;", "amount", "Lof/b;", "()Lof/b;", "analyticsParams", "h", "clientKey", "Lcom/adyen/checkout/core/Environment;", "d", "()Lcom/adyen/checkout/core/Environment;", "environment", "c", "()Z", "isCreatedByDropIn", "Ljava/util/Locale;", "()Ljava/util/Locale;", "shopperLocale", "instant_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class InstantComponentParams implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CommonComponentParams commonComponentParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final df.b actionHandlingMethod;

    public InstantComponentParams(CommonComponentParams commonComponentParams, df.b actionHandlingMethod) {
        s.i(commonComponentParams, "commonComponentParams");
        s.i(actionHandlingMethod, "actionHandlingMethod");
        this.commonComponentParams = commonComponentParams;
        this.actionHandlingMethod = actionHandlingMethod;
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
        if (!(other instanceof InstantComponentParams)) {
            return false;
        }
        InstantComponentParams instantComponentParams = (InstantComponentParams) other;
        return s.e(this.commonComponentParams, instantComponentParams.commonComponentParams) && this.actionHandlingMethod == instantComponentParams.actionHandlingMethod;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final df.b getActionHandlingMethod() {
        return this.actionHandlingMethod;
    }

    @Override // of.j
    /* JADX INFO: renamed from: h */
    public String getClientKey() {
        return this.commonComponentParams.getClientKey();
    }

    public int hashCode() {
        return (this.commonComponentParams.hashCode() * 31) + this.actionHandlingMethod.hashCode();
    }

    public String toString() {
        return "InstantComponentParams(commonComponentParams=" + this.commonComponentParams + ", actionHandlingMethod=" + this.actionHandlingMethod + ")";
    }
}
