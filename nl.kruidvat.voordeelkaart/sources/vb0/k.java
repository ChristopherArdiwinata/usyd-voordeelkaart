package vb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import ee0.l0;
import f70.o0;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.i0;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: LoginBottomSheetDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "onLogin", "i", "(Lo4/m;Lz30/a;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: LoginBottomSheetDialog.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.login.LoginBottomSheetDialogKt$LoginBottomSheetDialog$1$1$1$1$1", f = "LoginBottomSheetDialog.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f80456b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C3493s7 c3493s7, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80456b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80456b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f80455a;
            if (i11 == 0) {
                l30.v.b(obj);
                C3493s7 c3493s7 = this.f80456b;
                this.f80455a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LoginBottomSheetDialog.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.login.LoginBottomSheetDialogKt$LoginBottomSheetDialog$1$1$3$1$1", f = "LoginBottomSheetDialog.kt", l = {142}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f80458b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C3493s7 c3493s7, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f80458b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f80458b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f80457a;
            if (i11 == 0) {
                l30.v.b(obj);
                C3493s7 c3493s7 = this.f80458b;
                this.f80457a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final void i(o4.m mVar, final z30.a<j0> onDismissRequest, final z30.a<j0> onLogin, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.s.i(onLogin, "onLogin");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(602359423);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onDismissRequest) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onLogin) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(602359423, i13, -1, "nl.kruidvat.customer.app.ui.credentials.login.LoginBottomSheetDialog (LoginBottomSheetDialog.kt:47)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE);
            }
            final o0 o0Var = (o0) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: vb0.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(k.j((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            final C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE2, interfaceC3901qJ, 54, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            mVar3 = mVar4;
            C3430o4.s(onDismissRequest, mVar3, c3493s7T, 0.0f, false, b3.g.c(l6.i.j(10)), 0L, 0L, 0.0f, 0L, vb0.b.f80425a.b(), null, null, h4.m.e(2077396445, true, new z30.q() { // from class: vb0.d
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return k.k(o0Var, c3493s7T, onDismissRequest, onLogin, (i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, ((i13 >> 3) & 14) | ((i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 3078, 7128);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: vb0.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.q(mVar3, onDismissRequest, onLogin, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(final o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, final z30.a aVar2, i0 ModalBottomSheet, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(ModalBottomSheet, "$this$ModalBottomSheet");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2077396445, i11, -1, "nl.kruidvat.customer.app.ui.credentials.login.LoginBottomSheetDialog.<anonymous> (LoginBottomSheetDialog.kt:66)");
            }
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarQ = e3.q(companion, l6.i.j(f11), l6.i.j(4), l6.i.j(f11), l6.i.j(32));
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarQ);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarA = s4.f.a(j0Var.c(companion, companion2.j()), b3.g.c(l6.i.j(20)));
            boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: vb0.f
                    @Override // z30.a
                    public final Object invoke() {
                        return k.l(o0Var, c3493s7, aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarL = l0.l(mVarA, (z30.a) objE);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.close, interfaceC3901q, 6);
            long jB = ce0.a.B();
            int i12 = z4.c.f91912g;
            C3559x2.e(cVarC, strB, mVarL, jB, interfaceC3901q, i12 | 3072, 0);
            k1.c(s5.d.c(2131165580, interfaceC3901q, 6), "generic login image", x3.h(companion, 0.0f, 1, null), null, null, 0.0f, null, interfaceC3901q, i12 | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            o4.m mVarR = e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_dialog_title, interfaceC3901q, 6);
            long jG = l6.x.g(24);
            long jG2 = l6.x.g(30);
            b6.m mVarA2 = ce0.c.a();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            C3423nc.o(strB2, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion4.k(), null, null, mVarA2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            o4.m mVarR2 = e3.r(companion, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_dialog_hint, interfaceC3901q, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), companion4.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            o4.m mVarC = j0Var.c(x3.i(e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(48)), companion2.g());
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_button_text, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.r(), l6.x.g(21), companion4.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            boolean zX = interfaceC3901q.X(aVar2);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: vb0.g
                    @Override // z30.a
                    public final Object invoke() {
                        return k.n(aVar2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3007e2.h(strB3, textStyle, mVarC, 0L, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q, 805306368, 0, 0, 8388088);
            o4.m mVarC2 = j0Var.c(e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), companion2.g());
            boolean zG2 = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar);
            Object objE3 = interfaceC3901q.E();
            if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: vb0.h
                    @Override // z30.a
                    public final Object invoke() {
                        return k.o(o0Var, c3493s7, aVar);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            o4.m mVarL2 = l0.l(mVarC2, (z30.a) objE3);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_button_abort, interfaceC3901q, 6), mVarL2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), companion4.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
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
    public static final j0 l(o0 o0Var, final C3493s7 c3493s7, final z30.a aVar) {
        f70.k.d(o0Var, null, null, new a(c3493s7, null), 3, null).W0(new z30.l() { // from class: vb0.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return k.m(c3493s7, aVar, (Throwable) obj);
            }
        });
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(C3493s7 c3493s7, z30.a aVar, Throwable th2) {
        if (!c3493s7.p()) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(o0 o0Var, final C3493s7 c3493s7, final z30.a aVar) {
        f70.k.d(o0Var, null, null, new b(c3493s7, null), 3, null).W0(new z30.l() { // from class: vb0.i
            @Override // z30.l
            public final Object invoke(Object obj) {
                return k.p(c3493s7, aVar, (Throwable) obj);
            }
        });
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(C3493s7 c3493s7, z30.a aVar, Throwable th2) {
        if (!c3493s7.p()) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(o4.m mVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
