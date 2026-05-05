package com.adyen.checkout.dropin.internal.ui;

import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/w;", "", "<init>", "()V", "a", "b", "c", "d", "e", "Lcom/adyen/checkout/dropin/internal/ui/w$a;", "Lcom/adyen/checkout/dropin/internal/ui/w$b;", "Lcom/adyen/checkout/dropin/internal/ui/w$c;", "Lcom/adyen/checkout/dropin/internal/ui/w$d;", "Lcom/adyen/checkout/dropin/internal/ui/w$e;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class w {

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.w$a, reason: from toString */
    /* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/w$a;", "Lcom/adyen/checkout/dropin/internal/ui/w;", "Lcom/adyen/checkout/components/core/ActionComponentData;", "data", "<init>", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adyen/checkout/components/core/ActionComponentData;", "()Lcom/adyen/checkout/components/core/ActionComponentData;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AdditionalDetails extends w {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final ActionComponentData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdditionalDetails(ActionComponentData data) {
            super(null);
            kotlin.jvm.internal.s.i(data, "data");
            this.data = data;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ActionComponentData getData() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdditionalDetails) && kotlin.jvm.internal.s.e(this.data, ((AdditionalDetails) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "AdditionalDetails(data=" + this.data + ")";
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.w$b, reason: from toString */
    /* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/w$b;", "Lcom/adyen/checkout/dropin/internal/ui/w;", "Ldf/o;", "state", "<init>", "(Ldf/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ldf/o;", "()Ldf/o;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class RequestPaymentsCall extends w {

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

    /* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/w$c;", "Lcom/adyen/checkout/dropin/internal/ui/w;", "", "paymentMethodName", "Lkg/u;", "storedPaymentMethodModel", "<init>", "(Ljava/lang/String;Lkg/u;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Lkg/u;", "()Lkg/u;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends w {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String paymentMethodName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final kg.u storedPaymentMethodModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String paymentMethodName, kg.u storedPaymentMethodModel) {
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
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.w$d, reason: from toString */
    /* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/w$d;", "Lcom/adyen/checkout/dropin/internal/ui/w;", "Ldf/m;", "componentError", "<init>", "(Ldf/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ldf/m;", "()Ldf/m;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ShowError extends w {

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

    /* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/w$e;", "Lcom/adyen/checkout/dropin/internal/ui/w;", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "<init>", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "a", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "()Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends w {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final StoredPaymentMethod storedPaymentMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StoredPaymentMethod storedPaymentMethod) {
            super(null);
            kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
            this.storedPaymentMethod = storedPaymentMethod;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final StoredPaymentMethod getStoredPaymentMethod() {
            return this.storedPaymentMethod;
        }
    }

    public /* synthetic */ w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private w() {
    }
}
