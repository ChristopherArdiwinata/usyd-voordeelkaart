package ef;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import ef.b;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: ActionObserverRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Ja\u0010\u0015\u001a\u00020\u00132\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, d2 = {"Lef/e;", "", "Lef/q;", "observerContainer", "<init>", "(Lef/q;)V", "Li70/g;", "Lcom/adyen/checkout/components/core/ActionComponentData;", "detailsFlow", "Lcom/adyen/checkout/core/exception/CheckoutException;", "exceptionFlow", "Lef/w;", "permissionFlow", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lf70/o0;", "coroutineScope", "Lkotlin/Function1;", "Lef/b;", "Ll30/j0;", "callback", "a", "(Li70/g;Li70/g;Li70/g;Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "b", "()V", "Lef/q;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q observerContainer;

    /* JADX INFO: compiled from: ActionObserverRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/components/core/ActionComponentData;", "componentData", "Ll30/j0;", "a", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<ActionComponentData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<ef.b, j0> f26324b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super ef.b, j0> lVar) {
            super(1);
            this.f26324b = lVar;
        }

        public final void a(ActionComponentData componentData) {
            kotlin.jvm.internal.s.i(componentData, "componentData");
            this.f26324b.invoke(new b.a(componentData));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ActionComponentData actionComponentData) {
            a(actionComponentData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ActionObserverRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/core/exception/CheckoutException;", "exception", "Ll30/j0;", "a", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<CheckoutException, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<ef.b, j0> f26325b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z30.l<? super ef.b, j0> lVar) {
            super(1);
            this.f26325b = lVar;
        }

        public final void a(CheckoutException exception) {
            kotlin.jvm.internal.s.i(exception, "exception");
            this.f26325b.invoke(new b.C0375b(new df.m(exception)));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CheckoutException checkoutException) {
            a(checkoutException);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ActionObserverRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lef/w;", "requestData", "Ll30/j0;", "a", "(Lef/w;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<PermissionRequestData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<ef.b, j0> f26326b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.l<? super ef.b, j0> lVar) {
            super(1);
            this.f26326b = lVar;
        }

        public final void a(PermissionRequestData requestData) {
            kotlin.jvm.internal.s.i(requestData, "requestData");
            this.f26326b.invoke(new b.c(requestData.getRequiredPermission(), requestData.getPermissionCallback()));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(PermissionRequestData permissionRequestData) {
            a(permissionRequestData);
            return j0.f45804a;
        }
    }

    public e(q observerContainer) {
        kotlin.jvm.internal.s.i(observerContainer, "observerContainer");
        this.observerContainer = observerContainer;
    }

    public final void a(i70.g<ActionComponentData> detailsFlow, i70.g<? extends CheckoutException> exceptionFlow, i70.g<PermissionRequestData> permissionFlow, LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(callback, "callback");
        q qVar = this.observerContainer;
        qVar.b();
        if (detailsFlow != null) {
            qVar.a(detailsFlow, lifecycleOwner, coroutineScope, new a(callback));
        }
        if (exceptionFlow != null) {
            qVar.a(exceptionFlow, lifecycleOwner, coroutineScope, new b(callback));
        }
        if (permissionFlow != null) {
            qVar.a(permissionFlow, lifecycleOwner, coroutineScope, new c(callback));
        }
    }

    public final void b() {
        this.observerContainer.b();
    }

    public /* synthetic */ e(q qVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new q() : qVar);
    }
}
