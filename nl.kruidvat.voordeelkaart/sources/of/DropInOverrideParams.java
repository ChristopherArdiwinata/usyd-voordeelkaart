package of;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: of.k, reason: from toString */
/* JADX INFO: compiled from: DropInOverrideParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lof/k;", "", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Lof/r;", "sessionParams", "", "isSubmitButtonVisible", "<init>", "(Lcom/adyen/checkout/components/core/Amount;Lof/r;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "b", "Lof/r;", "()Lof/r;", "c", "Z", "()Z", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DropInOverrideParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final SessionParams sessionParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitButtonVisible;

    public DropInOverrideParams(Amount amount, SessionParams sessionParams, boolean z11) {
        this.amount = amount;
        this.sessionParams = sessionParams;
        this.isSubmitButtonVisible = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SessionParams getSessionParams() {
        return this.sessionParams;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropInOverrideParams)) {
            return false;
        }
        DropInOverrideParams dropInOverrideParams = (DropInOverrideParams) other;
        return kotlin.jvm.internal.s.e(this.amount, dropInOverrideParams.amount) && kotlin.jvm.internal.s.e(this.sessionParams, dropInOverrideParams.sessionParams) && this.isSubmitButtonVisible == dropInOverrideParams.isSubmitButtonVisible;
    }

    public int hashCode() {
        Amount amount = this.amount;
        int iHashCode = (amount == null ? 0 : amount.hashCode()) * 31;
        SessionParams sessionParams = this.sessionParams;
        return ((iHashCode + (sessionParams != null ? sessionParams.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSubmitButtonVisible);
    }

    public String toString() {
        return "DropInOverrideParams(amount=" + this.amount + ", sessionParams=" + this.sessionParams + ", isSubmitButtonVisible=" + this.isSubmitButtonVisible + ")";
    }

    public /* synthetic */ DropInOverrideParams(Amount amount, SessionParams sessionParams, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(amount, sessionParams, (i11 & 4) != 0 ? true : z11);
    }
}
