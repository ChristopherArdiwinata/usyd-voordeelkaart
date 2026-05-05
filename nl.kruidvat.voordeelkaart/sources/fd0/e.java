package fd0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.result.ActivityResultLauncher;
import com.adyen.threeds2.R;
import kg.SessionDropInResultContractParams;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import tk.CheckoutSession;

/* JADX INFO: compiled from: AdyenPaymentComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltk/a;", "checkoutSession", "Leg/e;", "dropInConfiguration", "Landroidx/activity/result/ActivityResultLauncher;", "Lkg/p;", "caller", "Ll30/j0;", "b", "(Ltk/a;Leg/e;Landroidx/activity/result/ActivityResultLauncher;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: AdyenPaymentComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.AdyenPaymentComposableKt$AdyenPaymentComposable$1$1", f = "AdyenPaymentComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f29869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ActivityResultLauncher<SessionDropInResultContractParams> f29870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CheckoutSession f29871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ eg.e f29872e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, ActivityResultLauncher<SessionDropInResultContractParams> activityResultLauncher, CheckoutSession checkoutSession, eg.e eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29869b = context;
            this.f29870c = activityResultLauncher;
            this.f29871d = checkoutSession;
            this.f29872e = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29869b, this.f29870c, this.f29871d, this.f29872e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29868a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            eg.d.e(this.f29869b, this.f29870c, this.f29871d, this.f29872e, null, 16, null);
            return l30.j0.f45804a;
        }
    }

    public static final void b(CheckoutSession checkoutSession, eg.e dropInConfiguration, ActivityResultLauncher<SessionDropInResultContractParams> caller, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final CheckoutSession checkoutSession2;
        final eg.e eVar;
        final ActivityResultLauncher<SessionDropInResultContractParams> activityResultLauncher;
        Object aVar;
        kotlin.jvm.internal.s.i(checkoutSession, "checkoutSession");
        kotlin.jvm.internal.s.i(dropInConfiguration, "dropInConfiguration");
        kotlin.jvm.internal.s.i(caller, "caller");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(868107825);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(checkoutSession) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(dropInConfiguration) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(caller) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(868107825, i12, -1, "nl.kruidvat.customer.app.ui.payment.AdyenPaymentComposable (AdyenPaymentComposable.kt:17)");
            }
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            l30.j0 j0Var = l30.j0.f45804a;
            boolean zG = interfaceC3901qJ.G(context) | interfaceC3901qJ.G(caller) | interfaceC3901qJ.G(checkoutSession) | interfaceC3901qJ.G(dropInConfiguration);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                checkoutSession2 = checkoutSession;
                eVar = dropInConfiguration;
                activityResultLauncher = caller;
                aVar = new a(context, activityResultLauncher, checkoutSession2, eVar, null);
                interfaceC3901qJ.w(aVar);
            } else {
                checkoutSession2 = checkoutSession;
                eVar = dropInConfiguration;
                aVar = objE;
                activityResultLauncher = caller;
            }
            C3833g1.f(j0Var, (z30.p) aVar, interfaceC3901qJ, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            checkoutSession2 = checkoutSession;
            eVar = dropInConfiguration;
            activityResultLauncher = caller;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: fd0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.c(checkoutSession2, eVar, activityResultLauncher, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(CheckoutSession checkoutSession, eg.e eVar, ActivityResultLauncher activityResultLauncher, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(checkoutSession, eVar, activityResultLauncher, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
