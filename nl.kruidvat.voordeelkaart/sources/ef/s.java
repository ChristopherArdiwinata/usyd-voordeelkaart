package ef;

import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import df.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PaymentComponentEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0010\b\u0000\u0010\u0003*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00012\u00020\u0004:\u0005\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lef/s;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "ComponentStateT", "", "<init>", "()V", "a", "b", "c", "d", "e", "Lef/s$a;", "Lef/s$b;", "Lef/s$c;", "Lef/s$d;", "Lef/s$e;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class s<ComponentStateT extends df.o<? extends PaymentMethodDetails>> {

    /* JADX INFO: compiled from: PaymentComponentEvent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0010\b\u0001\u0010\u0003*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lef/s$a;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "ComponentStateT", "Lef/s;", "Lcom/adyen/checkout/components/core/ActionComponentData;", "data", "<init>", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "a", "Lcom/adyen/checkout/components/core/ActionComponentData;", "()Lcom/adyen/checkout/components/core/ActionComponentData;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<ComponentStateT extends df.o<? extends PaymentMethodDetails>> extends s<ComponentStateT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ActionComponentData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActionComponentData data) {
            super(null);
            kotlin.jvm.internal.s.i(data, "data");
            this.data = data;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ActionComponentData getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: PaymentComponentEvent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0010\b\u0001\u0010\u0003*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lef/s$b;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "ComponentStateT", "Lef/s;", "Ldf/m;", "error", "<init>", "(Ldf/m;)V", "a", "Ldf/m;", "()Ldf/m;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<ComponentStateT extends df.o<? extends PaymentMethodDetails>> extends s<ComponentStateT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final df.m error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(df.m error) {
            super(null);
            kotlin.jvm.internal.s.i(error, "error");
            this.error = error;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final df.m getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: PaymentComponentEvent.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0010\b\u0001\u0010\u0003*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lef/s$c;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "ComponentStateT", "Lef/s;", "", "requiredPermission", "Lsf/f;", "permissionCallback", "<init>", "(Ljava/lang/String;Lsf/f;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lsf/f;", "()Lsf/f;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<ComponentStateT extends df.o<? extends PaymentMethodDetails>> extends s<ComponentStateT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String requiredPermission;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final sf.f permissionCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String requiredPermission, sf.f permissionCallback) {
            super(null);
            kotlin.jvm.internal.s.i(requiredPermission, "requiredPermission");
            kotlin.jvm.internal.s.i(permissionCallback, "permissionCallback");
            this.requiredPermission = requiredPermission;
            this.permissionCallback = permissionCallback;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final sf.f getPermissionCallback() {
            return this.permissionCallback;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRequiredPermission() {
            return this.requiredPermission;
        }
    }

    /* JADX INFO: compiled from: PaymentComponentEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0010\b\u0001\u0010\u0003*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lef/s$d;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "ComponentStateT", "Lef/s;", "state", "<init>", "(Ldf/o;)V", "a", "Ldf/o;", "()Ldf/o;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d<ComponentStateT extends df.o<? extends PaymentMethodDetails>> extends s<ComponentStateT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ComponentStateT state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ComponentStateT state) {
            super(null);
            kotlin.jvm.internal.s.i(state, "state");
            this.state = state;
        }

        public final ComponentStateT a() {
            return this.state;
        }
    }

    /* JADX INFO: compiled from: PaymentComponentEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0010\b\u0001\u0010\u0003*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lef/s$e;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "ComponentStateT", "Lef/s;", "state", "<init>", "(Ldf/o;)V", "a", "Ldf/o;", "()Ldf/o;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e<ComponentStateT extends df.o<? extends PaymentMethodDetails>> extends s<ComponentStateT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ComponentStateT state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentStateT state) {
            super(null);
            kotlin.jvm.internal.s.i(state, "state");
            this.state = state;
        }

        public final ComponentStateT a() {
            return this.state;
        }
    }

    public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private s() {
    }
}
