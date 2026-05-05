package jg;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: jg.p0, reason: from toString */
/* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljg/p0;", "", "Lkg/u;", "storedPaymentMethodModel", "Lcom/adyen/checkout/dropin/internal/ui/d;", "buttonState", "<init>", "(Lkg/u;Lcom/adyen/checkout/dropin/internal/ui/d;)V", "a", "(Lkg/u;Lcom/adyen/checkout/dropin/internal/ui/d;)Ljg/p0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkg/u;", "d", "()Lkg/u;", "b", "Lcom/adyen/checkout/dropin/internal/ui/d;", "c", "()Lcom/adyen/checkout/dropin/internal/ui/d;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PreselectedStoredState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final kg.u storedPaymentMethodModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final com.adyen.checkout.dropin.internal.ui.d buttonState;

    public PreselectedStoredState(kg.u storedPaymentMethodModel, com.adyen.checkout.dropin.internal.ui.d buttonState) {
        kotlin.jvm.internal.s.i(storedPaymentMethodModel, "storedPaymentMethodModel");
        kotlin.jvm.internal.s.i(buttonState, "buttonState");
        this.storedPaymentMethodModel = storedPaymentMethodModel;
        this.buttonState = buttonState;
    }

    public static /* synthetic */ PreselectedStoredState b(PreselectedStoredState preselectedStoredState, kg.u uVar, com.adyen.checkout.dropin.internal.ui.d dVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            uVar = preselectedStoredState.storedPaymentMethodModel;
        }
        if ((i11 & 2) != 0) {
            dVar = preselectedStoredState.buttonState;
        }
        return preselectedStoredState.a(uVar, dVar);
    }

    public final PreselectedStoredState a(kg.u storedPaymentMethodModel, com.adyen.checkout.dropin.internal.ui.d buttonState) {
        kotlin.jvm.internal.s.i(storedPaymentMethodModel, "storedPaymentMethodModel");
        kotlin.jvm.internal.s.i(buttonState, "buttonState");
        return new PreselectedStoredState(storedPaymentMethodModel, buttonState);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final com.adyen.checkout.dropin.internal.ui.d getButtonState() {
        return this.buttonState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final kg.u getStoredPaymentMethodModel() {
        return this.storedPaymentMethodModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreselectedStoredState)) {
            return false;
        }
        PreselectedStoredState preselectedStoredState = (PreselectedStoredState) other;
        return kotlin.jvm.internal.s.e(this.storedPaymentMethodModel, preselectedStoredState.storedPaymentMethodModel) && kotlin.jvm.internal.s.e(this.buttonState, preselectedStoredState.buttonState);
    }

    public int hashCode() {
        return (this.storedPaymentMethodModel.hashCode() * 31) + this.buttonState.hashCode();
    }

    public String toString() {
        return "PreselectedStoredState(storedPaymentMethodModel=" + this.storedPaymentMethodModel + ", buttonState=" + this.buttonState + ")";
    }
}
