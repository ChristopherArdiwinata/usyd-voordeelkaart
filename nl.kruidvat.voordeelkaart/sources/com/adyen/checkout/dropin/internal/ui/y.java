package com.adyen.checkout.dropin.internal.ui;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/y;", "", "<init>", "()V", "a", "b", "c", "d", "Lcom/adyen/checkout/dropin/internal/ui/y$a;", "Lcom/adyen/checkout/dropin/internal/ui/y$b;", "Lcom/adyen/checkout/dropin/internal/ui/y$c;", "Lcom/adyen/checkout/dropin/internal/ui/y$d;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class y {

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.y$a, reason: from toString */
    /* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/y$a;", "Lcom/adyen/checkout/dropin/internal/ui/y;", "Ldf/o;", "state", "<init>", "(Ldf/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ldf/o;", "()Ldf/o;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class RequestPaymentsCall extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final df.o<?> state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestPaymentsCall(df.o<?> state) {
            super(null);
            kotlin.jvm.internal.s.i(state, "state");
            this.state = state;
        }

        public final df.o<?> a() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestPaymentsCall) && kotlin.jvm.internal.s.e(this.state, ((RequestPaymentsCall) other).state);
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "RequestPaymentsCall(state=" + this.state + ")";
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.y$b, reason: from toString */
    /* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/y$b;", "Lcom/adyen/checkout/dropin/internal/ui/y;", "", "paymentMethodName", "Lkg/u;", "storedPaymentMethodModel", "<init>", "(Ljava/lang/String;Lkg/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lkg/u;", "()Lkg/u;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ShowConfirmationPopup extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String paymentMethodName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final kg.u storedPaymentMethodModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowConfirmationPopup(String paymentMethodName, kg.u storedPaymentMethodModel) {
            super(null);
            kotlin.jvm.internal.s.i(paymentMethodName, "paymentMethodName");
            kotlin.jvm.internal.s.i(storedPaymentMethodModel, "storedPaymentMethodModel");
            this.paymentMethodName = paymentMethodName;
            this.storedPaymentMethodModel = storedPaymentMethodModel;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPaymentMethodName() {
            return this.paymentMethodName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final kg.u getStoredPaymentMethodModel() {
            return this.storedPaymentMethodModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowConfirmationPopup)) {
                return false;
            }
            ShowConfirmationPopup showConfirmationPopup = (ShowConfirmationPopup) other;
            return kotlin.jvm.internal.s.e(this.paymentMethodName, showConfirmationPopup.paymentMethodName) && kotlin.jvm.internal.s.e(this.storedPaymentMethodModel, showConfirmationPopup.storedPaymentMethodModel);
        }

        public int hashCode() {
            return (this.paymentMethodName.hashCode() * 31) + this.storedPaymentMethodModel.hashCode();
        }

        public String toString() {
            return "ShowConfirmationPopup(paymentMethodName=" + this.paymentMethodName + ", storedPaymentMethodModel=" + this.storedPaymentMethodModel + ")";
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.y$c, reason: from toString */
    /* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/y$c;", "Lcom/adyen/checkout/dropin/internal/ui/y;", "Ldf/m;", "componentError", "<init>", "(Ldf/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ldf/m;", "()Ldf/m;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ShowError extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final df.m componentError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowError(df.m componentError) {
            super(null);
            kotlin.jvm.internal.s.i(componentError, "componentError");
            this.componentError = componentError;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final df.m getComponentError() {
            return this.componentError;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowError) && kotlin.jvm.internal.s.e(this.componentError, ((ShowError) other).componentError);
        }

        public int hashCode() {
            return this.componentError.hashCode();
        }

        public String toString() {
            return "ShowError(componentError=" + this.componentError + ")";
        }
    }

    /* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/y$d;", "Lcom/adyen/checkout/dropin/internal/ui/y;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class d extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13775a = new d();

        private d() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 2122174644;
        }

        public String toString() {
            return "ShowStoredPaymentScreen";
        }
    }

    public /* synthetic */ y(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private y() {
    }
}
