package nl.kruidvat.customer.app.ui.credentials.reset;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import d90.b;
import f70.o0;
import fa0.UIError;
import java.util.List;
import kc0.FormUIState;
import kc0.d1;
import kotlin.C1424e;
import kotlin.C1873r2;
import kotlin.C2220l;
import kotlin.C3042h7;
import kotlin.C3158t6;
import kotlin.C3238b7;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.Tooltip;
import kotlin.a9;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import kotlin.rg;
import kotlin.yg;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import l6.i;
import n5.g;
import nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordFragment;
import nl.kruidvat.customer.app.ui.credentials.reset.a;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.j;
import t2.x3;
import t2.y;
import v4.r1;
import yb0.a0;
import yb0.z0;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: ResetPasswordFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/credentials/reset/ResetPasswordFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnl/kruidvat/customer/app/core/c;", "a", "Ll30/m;", "I", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lnl/kruidvat/customer/app/ui/credentials/reset/a$a;", "uiState", "Lkc0/b1;", "formUiState", "Ltb0/kh;", "tooltip", "", "showHelpdesk", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ResetPasswordFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m urlManager = n.a(q.SYNCHRONIZED, new d(this, null, null));

    /* JADX INFO: compiled from: ResetPasswordFragment.kt */
    @f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordFragment$onCreateView$1$1$1$1", f = "ResetPasswordFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53147a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53147a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            d80.a.f23479a.e(new b.ForgotPasswordPage(null, null, null, 7, null));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ResetPasswordFragment.kt */
    @f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordFragment$onCreateView$1$1$2$1", f = "ResetPasswordFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ComposeView f53149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<a.ResetPasswordUiState> f53150c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ComposeView composeView, InterfaceC3928t5<a.ResetPasswordUiState> interfaceC3928t5, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f53149b = composeView;
            this.f53150c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f53149b, this.f53150c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53148a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (ResetPasswordFragment.K(this.f53150c).getNavigateBack()) {
                C1873r2.a(this.f53149b).V();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53151a;

        public c(Fragment fragment) {
            this.f53151a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53151a;
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53154c;

        public d(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53152a = componentCallbacks;
            this.f53153b = aVar;
            this.f53154c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53152a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f53153b, this.f53154c);
        }
    }

    private final nl.kruidvat.customer.app.core.c I() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(final ResetPasswordFragment resetPasswordFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        fa0.a cause;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-374691505, i11, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordFragment.onCreateView.<anonymous>.<anonymous> (ResetPasswordFragment.kt:63)");
            }
            j0 j0Var = j0.f45804a;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new a(null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
            ViewModelStore viewModelStore = new c(resetPasswordFragment).invoke().getViewModelStore();
            CreationExtras defaultViewModelCreationExtras = resetPasswordFragment.getDefaultViewModelCreationExtras();
            s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            final nl.kruidvat.customer.app.ui.credentials.reset.a aVar = (nl.kruidvat.customer.app.ui.credentials.reset.a) dk0.b.c(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.credentials.reset.a.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(resetPasswordFragment), null, 4, null);
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(aVar.y(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(aVar.getFormUseCase().l(), null, null, null, interfaceC3901q, 0, 7);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(null, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE4);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE4;
            Boolean boolValueOf = Boolean.valueOf(K(interfaceC3928t5C).getNavigateBack());
            boolean zX = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(composeView);
            Object objE5 = interfaceC3901q.E();
            if (zX || objE5 == companion.a()) {
                objE5 = new b(composeView, interfaceC3928t5C, null);
                interfaceC3901q.w(objE5);
            }
            C3833g1.f(boolValueOf, (p) objE5, interfaceC3901q, 0);
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion2, 0.0f, 1, null);
            e.Companion companion3 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarF);
            g.Companion companion4 = g.INSTANCE;
            z30.a<g> aVarB = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            y yVar = y.f70889a;
            C3238b7.f(x3.f(companion2, 0.0f, 1, null), h4.m.e(-764033595, true, new p() { // from class: yb0.g0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return ResetPasswordFragment.L(this.f90288a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(1640444826, true, new z30.q() { // from class: yb0.h0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ResetPasswordFragment.O(aVar, interfaceC3928t5C, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, interfaceC3928t5C2, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306422, 508);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), companion3.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = k.e(interfaceC3901q, companion2);
            z30.a<g> aVarB2 = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            C2220l.d(t2.j0.f70646a, s.e(K(interfaceC3928t5C).getShowConfirmation(), Boolean.TRUE), null, null, null, null, yb0.s.f90360a.b(), interfaceC3901q, 1572870, 30);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.y();
            if (K(interfaceC3928t5C).getSubmitErrors() == null) {
                interfaceC3901q2.Y(2031374012);
            } else {
                interfaceC3901q2.Y(2031374013);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.server_error_title, interfaceC3901q2, 6);
                UIError submitErrors = K(interfaceC3928t5C).getSubmitErrors();
                String message = (submitErrors == null || (cause = submitErrors.getCause()) == null) ? null : cause.getMessage();
                if (message == null) {
                    message = "";
                }
                String str = message;
                boolean zG = interfaceC3901q2.G(aVar);
                Object objE6 = interfaceC3901q2.E();
                if (zG || objE6 == companion.a()) {
                    objE6 = new z30.a() { // from class: yb0.i0
                        @Override // z30.a
                        public final Object invoke() {
                            return ResetPasswordFragment.S(aVar);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                C3158t6.v(companion2, strB, str, "OK", false, (z30.a) objE6, interfaceC3901q2, 3078, 16);
            }
            interfaceC3901q2.R();
            if (((Boolean) interfaceC3848i2.getValue()).booleanValue()) {
                interfaceC3901q2.Y(-904284610);
                final Tooltip tooltipZ = Z(interfaceC3848i22);
                if (tooltipZ == null) {
                    interfaceC3901q2.Y(2031948163);
                } else {
                    interfaceC3901q2.Y(2031948164);
                    Object objE7 = interfaceC3901q2.E();
                    if (objE7 == companion.a()) {
                        objE7 = new l() { // from class: yb0.j0
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ResetPasswordFragment.T((EnumC3523u7) obj));
                            }
                        };
                        interfaceC3901q2.w(objE7);
                    }
                    C3493s7 c3493s7T = C3430o4.T(true, (l) objE7, interfaceC3901q2, 54, 0);
                    long J = ce0.a.J();
                    Object objE8 = interfaceC3901q2.E();
                    if (objE8 == companion.a()) {
                        objE8 = new z30.a() { // from class: yb0.k0
                            @Override // z30.a
                            public final Object invoke() {
                                return ResetPasswordFragment.U(interfaceC3848i2);
                            }
                        };
                        interfaceC3901q2.w(objE8);
                    }
                    a9.p(null, c3493s7T, null, null, J, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE8, null, null, null, null, h4.m.e(999636792, true, new r() { // from class: yb0.l0
                        @Override // z30.r
                        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                            return ResetPasswordFragment.V(tooltipZ, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                        }
                    }, interfaceC3901q2, 54), interfaceC3901q, 24576, 196608, 6, 1015789);
                    interfaceC3901q2 = interfaceC3901q;
                }
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(2024469817);
            }
            interfaceC3901q2.R();
            boolean zB0 = b0(interfaceC3848i23);
            Object objE9 = interfaceC3901q2.E();
            if (objE9 == companion.a()) {
                objE9 = new z30.a() { // from class: yb0.m0
                    @Override // z30.a
                    public final Object invoke() {
                        return ResetPasswordFragment.X(interfaceC3848i23);
                    }
                };
                interfaceC3901q2.w(objE9);
            }
            a0.f(zB0, (z30.a) objE9, interfaceC3901q2, 48);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a.ResetPasswordUiState K(InterfaceC3928t5<a.ResetPasswordUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(final ResetPasswordFragment resetPasswordFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-764033595, i11, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ResetPasswordFragment.kt:85)");
            }
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_helpdesk, interfaceC3901q, 6);
            long jB = ce0.a.B();
            boolean zG = interfaceC3901q.G(resetPasswordFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: yb0.n0
                    @Override // z30.a
                    public final Object invoke() {
                        return ResetPasswordFragment.M(this.f90344a);
                    }
                };
                interfaceC3901q.w(objE);
            }
            List listE = u.e(new ToolbarItem(cVarC, jB, strB, (z30.a) objE, false, null, 48, null));
            boolean zG2 = interfaceC3901q.G(composeView);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: yb0.o0
                    @Override // z30.a
                    public final Object invoke() {
                        return ResetPasswordFragment.N(composeView);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            rg.h(null, 0L, false, null, null, null, null, 0L, listE, false, null, (z30.a) objE2, interfaceC3901q, z4.c.f91912g << 24, 0, 1791);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(ResetPasswordFragment resetPasswordFragment) {
        resetPasswordFragment.I().C(resetPasswordFragment.getActivity());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(final nl.kruidvat.customer.app.ui.credentials.reset.a aVar, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, InterfaceC3928t5 interfaceC3928t52, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1640444826, i12, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ResetPasswordFragment.kt:104)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarF);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            float f11 = 16;
            o4.m mVarQ = e3.q(companion, i.j(f11), i.j(innerPadding.getTop() + i.j(f11)), i.j(f11), i.j(f11));
            d1 formUseCase = aVar.getFormUseCase();
            String title = K(interfaceC3928t5).getTitle();
            String description = K(interfaceC3928t5).getDescription();
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new l() { // from class: yb0.c0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ResetPasswordFragment.P(interfaceC3848i2, interfaceC3848i22, (Tooltip) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            l lVar = (l) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: yb0.d0
                    @Override // z30.a
                    public final Object invoke() {
                        return ResetPasswordFragment.Q(interfaceC3848i23);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar2 = (z30.a) objE2;
            boolean zG = interfaceC3901q.G(aVar);
            Object objE3 = interfaceC3901q.E();
            if (zG || objE3 == companion3.a()) {
                objE3 = new z30.a() { // from class: yb0.e0
                    @Override // z30.a
                    public final Object invoke() {
                        return ResetPasswordFragment.R(aVar);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z0.q(mVarQ, formUseCase, title, description, lVar, aVar2, (z30.a) objE3, interfaceC3901q, 221184, 0);
            if (K(interfaceC3928t5).getIsLoading() || Y(interfaceC3928t52).getIsLoading()) {
                interfaceC3901q.Y(-1742016954);
                C3042h7.b(n2.j.d(x3.f(companion, 0.0f, 1, null), r1.n(ce0.a.C(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0L, 0.0f, 0.0f, interfaceC3901q, 6, 14);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1747890462);
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Tooltip it) {
        s.i(it, "it");
        a0(interfaceC3848i22, it);
        interfaceC3848i2.setValue(Boolean.TRUE);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q(InterfaceC3848i2 interfaceC3848i2) {
        c0(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(nl.kruidvat.customer.app.ui.credentials.reset.a aVar) {
        aVar.A();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(nl.kruidvat.customer.app.ui.credentials.reset.a aVar) {
        aVar.A();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U(InterfaceC3848i2 interfaceC3848i2) {
        interfaceC3848i2.setValue(Boolean.FALSE);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(Tooltip tooltip, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(999636792, i13, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ResetPasswordFragment.kt:171)");
            }
            o4.m mVarR = e3.r(modifier, 0.0f, 0.0f, 0.0f, i.j(16), 7, null);
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: yb0.f0
                    @Override // z30.a
                    public final Object invoke() {
                        return ResetPasswordFragment.W(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            yg.d(tooltip, mVarR, (z30.a) objE, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(InterfaceC3848i2 interfaceC3848i2) {
        c0(interfaceC3848i2, false);
        return j0.f45804a;
    }

    private static final FormUIState Y(InterfaceC3928t5<FormUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final Tooltip Z(InterfaceC3848i2<Tooltip> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void a0(InterfaceC3848i2<Tooltip> interfaceC3848i2, Tooltip tooltip) {
        interfaceC3848i2.setValue(tooltip);
    }

    private static final boolean b0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void c0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(-374691505, true, new p() { // from class: yb0.b0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return ResetPasswordFragment.J(this.f90263a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
