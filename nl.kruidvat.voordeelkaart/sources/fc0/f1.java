package fc0;

import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import da0.j;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.main.LoginState;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import t2.x3;

/* JADX INFO: compiled from: WelcomeSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u000b²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002"}, d2 = {"", "isWishlist", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "g", "(ZLz30/a;Lz3/q;II)V", "Lnl/kruidvat/customer/app/ui/main/a;", "state", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f1 {

    /* JADX INFO: compiled from: WelcomeSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.enrollment.WelcomeSheetKt$WelcomeSheet$1$1", f = "WelcomeSheet.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f29664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<User> f29665c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z30.a<l30.j0> aVar, InterfaceC3928t5<User> interfaceC3928t5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29664b = aVar;
            this.f29665c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29664b, this.f29665c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29663a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (f1.j(this.f29665c) != null) {
                this.f29664b.invoke();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"fc0/f1$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ pc0.z0 f29666a;

        public b(pc0.z0 z0Var) {
            this.f29666a = z0Var;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f29666a.c0();
        }
    }

    public static final void g(boolean z11, z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final boolean z12;
        int i13;
        final z30.a<l30.j0> onDismiss = aVar;
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(192609311);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            z12 = z11;
        } else if ((i11 & 6) == 0) {
            z12 = z11;
            i13 = (interfaceC3901qJ.b(z12) ? 4 : 2) | i11;
        } else {
            z12 = z11;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 19) != 18, i15 & 1)) {
            final boolean z13 = i14 != 0 ? false : z12;
            if (C3804c0.m()) {
                C3804c0.q(192609311, i15, -1, "nl.kruidvat.customer.app.ui.enrollment.WelcomeSheet (WelcomeSheet.kt:31)");
            }
            Object objQ = interfaceC3901qJ.Q(d0.f.a());
            final MainTabActivity mainTabActivity = objQ instanceof MainTabActivity ? (MainTabActivity) objQ : null;
            if (mainTabActivity == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    interfaceC3878m4M.a(new z30.p() { // from class: fc0.z0
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return f1.h(z13, onDismiss, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3901qJ.Y(-1614864554);
            androidx.view.d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(pc0.z0.class), mainTabActivity.getViewModelStore(), null, dk0.a.a(mainTabActivity), null, ij0.f.i(interfaceC3901qJ, 0), null);
            interfaceC3901qJ.R();
            final pc0.z0 z0Var = (pc0.z0) d1VarB;
            final InterfaceC3928t5 interfaceC3928t5B = C3837g5.b(z0Var.O(), null, interfaceC3901qJ, 0, 1);
            InterfaceC3928t5 interfaceC3928t5A = C3837g5.a(C1408o.a(KVApp.INSTANCE.get().getUser()), null, null, interfaceC3901qJ, 48, 2);
            User userJ = j(interfaceC3928t5A);
            boolean zX = interfaceC3901qJ.X(interfaceC3928t5A) | ((i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(onDismiss, interfaceC3928t5A, null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(userJ, (z30.p) objE, interfaceC3901qJ, 0);
            l30.j0 j0Var = l30.j0.f45804a;
            boolean zG = interfaceC3901qJ.G(z0Var);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: fc0.a1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return f1.k(z0Var, (C3812d1) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.c(j0Var, (z30.l) objE2, interfaceC3901qJ, 6);
            boolean z14 = z13;
            a9.p(null, null, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close2, interfaceC3901qJ, 6), null, ce0.a.Q(), 0L, null, null, ce0.a.C(), 0.0f, false, l6.i.j(48), false, null, null, aVar, null, null, null, null, h4.m.e(-619926505, true, new z30.r() { // from class: fc0.b1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return f1.l(z13, mainTabActivity, interfaceC3928t5B, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, (z4.c.f91912g << 6) | 102260736, ((i15 << 12) & 458752) | 48, 6, 1013419);
            onDismiss = aVar;
            interfaceC3901qJ = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            z12 = z14;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901qJ.m();
        if (interfaceC3878m4M2 != null) {
            interfaceC3878m4M2.a(new z30.p() { // from class: fc0.c1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f1.o(z12, onDismiss, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final LoginState i(InterfaceC3928t5<LoginState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final User j(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 k(pc0.z0 z0Var, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new b(z0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(boolean z11, final MainTabActivity mainTabActivity, InterfaceC3928t5 interfaceC3928t5, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-619926505, i12, -1, "nl.kruidvat.customer.app.ui.enrollment.WelcomeSheet.<anonymous> (WelcomeSheet.kt:58)");
            }
            o4.m mVarF = x3.f(modifier, 0.0f, 1, null);
            LoginState loginStateI = i(interfaceC3928t5);
            boolean zG = interfaceC3901q.G(mainTabActivity);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fc0.d1
                    @Override // z30.a
                    public final Object invoke() {
                        return f1.m(mainTabActivity);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            boolean z12 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE2 = interfaceC3901q.E();
            if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fc0.e1
                    @Override // z30.a
                    public final Object invoke() {
                        return f1.n(aVar);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            dd0.p.g(mVarF, loginStateI, z11, aVar2, (z30.a) objE2, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.A1(j.k.f23733a);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.a aVar) {
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
