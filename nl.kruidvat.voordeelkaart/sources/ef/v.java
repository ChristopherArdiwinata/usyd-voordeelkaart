package ef;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import ef.s;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: PaymentObserverRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Ju\u0010\u0016\u001a\u00020\u0014\"\u0010\b\u0000\u0010\b*\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lef/v;", "", "Lef/q;", "observerContainer", "<init>", "(Lef/q;)V", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "T", "Li70/g;", "stateFlow", "Lcom/adyen/checkout/core/exception/CheckoutException;", "exceptionFlow", "submitFlow", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lf70/o0;", "coroutineScope", "Lkotlin/Function1;", "Lef/s;", "Ll30/j0;", "callback", "a", "(Li70/g;Li70/g;Li70/g;Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "b", "()V", "Lef/q;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q observerContainer;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PaymentObserverRepository.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "T", "it", "Ll30/j0;", "a", "(Ldf/o;)V"}, k = 3, mv = {1, 9, 0})
    static final class a<T> extends kotlin.jvm.internal.u implements z30.l<T, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<s<T>, j0> f26342b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super s<T>, j0> lVar) {
            super(1);
            this.f26342b = lVar;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        public final void a(df.o it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f26342b.invoke(new s.d(it));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Object obj) {
            a((df.o) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentObserverRepository.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "T", "Lcom/adyen/checkout/core/exception/CheckoutException;", "it", "Ll30/j0;", "a", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<CheckoutException, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<s<T>, j0> f26343b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z30.l<? super s<T>, j0> lVar) {
            super(1);
            this.f26343b = lVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void a(CheckoutException it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f26343b.invoke(new s.b(new df.m(it)));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CheckoutException checkoutException) {
            a(checkoutException);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PaymentObserverRepository.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "T", "it", "Ll30/j0;", "a", "(Ldf/o;)V"}, k = 3, mv = {1, 9, 0})
    static final class c<T> extends kotlin.jvm.internal.u implements z30.l<T, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<s<T>, j0> f26344b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.l<? super s<T>, j0> lVar) {
            super(1);
            this.f26344b = lVar;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        public final void a(df.o it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f26344b.invoke(new s.e(it));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Object obj) {
            a((df.o) obj);
            return j0.f45804a;
        }
    }

    public v(q observerContainer) {
        kotlin.jvm.internal.s.i(observerContainer, "observerContainer");
        this.observerContainer = observerContainer;
    }

    public final <T extends df.o<? extends PaymentMethodDetails>> void a(i70.g<? extends T> stateFlow, i70.g<? extends CheckoutException> exceptionFlow, i70.g<? extends T> submitFlow, LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super s<T>, j0> callback) {
        kotlin.jvm.internal.s.i(stateFlow, "stateFlow");
        kotlin.jvm.internal.s.i(submitFlow, "submitFlow");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(callback, "callback");
        q qVar = this.observerContainer;
        qVar.b();
        qVar.a(stateFlow, lifecycleOwner, coroutineScope, new a(callback));
        if (exceptionFlow != null) {
            qVar.a(exceptionFlow, lifecycleOwner, coroutineScope, new b(callback));
        }
        qVar.a(submitFlow, lifecycleOwner, coroutineScope, new c(callback));
    }

    public final void b() {
        this.observerContainer.b();
    }

    public /* synthetic */ v(q qVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new q() : qVar);
    }
}
