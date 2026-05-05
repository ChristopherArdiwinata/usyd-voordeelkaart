package vb0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import d90.b;
import ee0.l0;
import f70.o0;
import kc0.q2;
import kotlin.C3007e2;
import kotlin.C3042h7;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.rg;
import l30.j0;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.ui.main.LoginState;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.j;
import t2.x3;
import u5.g0;
import u5.i0;
import x5.TextStyle;

/* JADX INFO: compiled from: LoginPasswordScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ae\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f²\u0006\u000e\u0010\u000e\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/a;", "state", "", "isFromCheckout", "Lkotlin/Function1;", "", "Ll30/j0;", "onSubmitPassword", "Lkotlin/Function0;", "onForgottenPassword", "onBack", "onOpenCustomerService", "m", "(Lnl/kruidvat/customer/app/ui/main/a;ZLz30/l;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "password", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {

    /* JADX INFO: compiled from: LoginPasswordScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordScreenKt$LoginPasswordScreen$4$1", f = "LoginPasswordScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f80434b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80434b = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80434b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f80433a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f80434b) {
                d80.a.f23479a.e(new b.CheckoutMemberLoginPage(null, null, null, 7, null));
            } else {
                d80.a.f23479a.e(new b.LoginPage(null, null, null, 7, null));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LoginPasswordScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordScreenKt$LoginPasswordScreen$5$1", f = "LoginPasswordScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginState f80436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p4.q f80437c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(LoginState loginState, p4.q qVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f80436b = loginState;
            this.f80437c = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f80436b, this.f80437c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p4.q qVar;
            q30.b.f();
            if (this.f80435a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (kotlin.jvm.internal.s.e(this.f80436b.getIsSuccessful(), kotlin.coroutines.jvm.internal.b.a(true)) && (qVar = this.f80437c) != null) {
                qVar.b();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LoginPasswordScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordScreenKt$LoginPasswordScreen$7$1$1$1$1", f = "LoginPasswordScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80438a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f80438a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.LoginErrorPage(null, null, null, 7, null));
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(r(interfaceC3848i2));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(final nl.kruidvat.customer.app.ui.main.LoginState r23, boolean r24, z30.l<? super java.lang.String, l30.j0> r25, z30.a<l30.j0> r26, z30.a<l30.j0> r27, final z30.a<l30.j0> r28, kotlin.InterfaceC3901q r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vb0.d0.m(nl.kruidvat.customer.app.ui.main.a, boolean, z30.l, z30.a, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(LoginState loginState, boolean z11, z30.l lVar, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        m(loginState, z11, lVar, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q() {
        return j0.f45804a;
    }

    private static final String r(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void s(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(z30.a aVar, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1003100501, i11, -1, "nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordScreen.<anonymous> (LoginPasswordScreen.kt:83)");
            }
            rg.h(null, 0L, false, null, null, null, null, 0L, kotlin.collections.u.e(new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_helpdesk, interfaceC3901q, 6), aVar, false, null, 48, null)), false, null, aVar2, interfaceC3901q, z4.c.f91912g << 24, 0, 1791);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(LoginState loginState, final z30.a aVar, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        float f11;
        Object obj;
        InterfaceC3901q interfaceC3901q2;
        m.Companion companion;
        int i13;
        int i14;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-348226570, i12, -1, "nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordScreen.<anonymous> (LoginPasswordScreen.kt:96)");
            }
            float f12 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f12));
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarI = v2.i(x3.f(e3.l(n2.j.d(companion2, ce0.a.c(), null, 2, null), it), 0.0f, 1, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, companion3.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarI);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (loginState.getIsLoading()) {
                interfaceC3901q.Y(1968753978);
                f11 = f12;
                obj = null;
                C3042h7.b(j0Var.c(companion2, companion3.g()), 0L, 0.0f, 0.0f, interfaceC3901q, 0, 14);
                interfaceC3901q.R();
                j0 j0Var2 = j0.f45804a;
                interfaceC3901q2 = interfaceC3901q;
                companion = companion2;
                i13 = 16;
                i14 = 6;
            } else {
                f11 = f12;
                obj = null;
                interfaceC3901q.Y(1968935514);
                LoginState.Error error = loginState.getError();
                if (error == null) {
                    interfaceC3901q.Y(1968935513);
                    interfaceC3901q.R();
                    interfaceC3901q2 = interfaceC3901q;
                    companion = companion2;
                    i13 = 16;
                    i14 = 6;
                } else {
                    interfaceC3901q.Y(1968935514);
                    if (error.a() == null) {
                        interfaceC3901q.Y(-2091979609);
                        interfaceC3901q2 = interfaceC3901q;
                        i13 = 16;
                        companion = companion2;
                        eg.t(null, error.getMessage(), null, l6.i.j(0), 0.0f, l6.i.j(f11), 0.0f, 0.0f, null, interfaceC3901q2, 199680, 469);
                    } else {
                        interfaceC3901q2 = interfaceC3901q;
                        companion = companion2;
                        i13 = 16;
                        interfaceC3901q2.Y(-2096435735);
                    }
                    interfaceC3901q2.R();
                    j0 j0Var3 = j0.f45804a;
                    Object objE = interfaceC3901q2.E();
                    if (objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new c(null);
                        interfaceC3901q2.w(objE);
                    }
                    i14 = 6;
                    C3833g1.f(j0Var3, (z30.p) objE, interfaceC3901q2, 6);
                    interfaceC3901q2.R();
                }
                interfaceC3901q2.R();
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_password_title, interfaceC3901q2, i14);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(800), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null);
            m.Companion companion5 = companion;
            o4.m mVarN = e3.n(companion5, l6.i.j(f11));
            Object objE2 = interfaceC3901q2.E();
            InterfaceC3901q.Companion companion6 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion6.a()) {
                objE2 = new z30.l() { // from class: vb0.z
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return d0.v((i0) obj2);
                    }
                };
                interfaceC3901q2.w(objE2);
            }
            o4.m mVarD = u5.w.d(mVarN, false, (z30.l) objE2, 1, obj);
            int i15 = i14;
            Object obj2 = obj;
            C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_password_header, interfaceC3901q, i15);
            TextStyle textStyle2 = new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            o4.m mVarP = e3.p(companion5, l6.i.j(f11), 0.0f, 2, obj2);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion6.a()) {
                objE3 = new z30.l() { // from class: vb0.a0
                    @Override // z30.l
                    public final Object invoke(Object obj3) {
                        return d0.w((i0) obj3);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            C3423nc.o(strB2, u5.w.d(mVarP, false, (z30.l) objE3, 1, obj2), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle2, interfaceC3901q, 0, 0, 131068);
            String strR = r(interfaceC3848i2);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_password_input_hint, interfaceC3901q, i15);
            boolean z11 = !loginState.getIsLoading();
            p4.x xVarB = p4.x.INSTANCE.b();
            o4.m mVarP2 = e3.p(companion5, l6.i.j(f11), 0.0f, 2, null);
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion6.a()) {
                objE4 = new z30.l() { // from class: vb0.b0
                    @Override // z30.l
                    public final Object invoke(Object obj3) {
                        return d0.x(interfaceC3848i2, (String) obj3);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            q2.o(strR, strB3, mVarP2, z11, null, null, null, null, true, null, null, null, null, null, xVarB, (z30.l) objE4, null, interfaceC3901q, 100688256, 196608, 81632);
            String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_password_forgotten, interfaceC3901q, i15);
            TextStyle textStyle3 = new TextStyle(ce0.a.s0(), l6.x.g(i13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16642008, null);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE5 = interfaceC3901q.E();
            if (zX || objE5 == companion6.a()) {
                objE5 = new z30.a() { // from class: vb0.c0
                    @Override // z30.a
                    public final Object invoke() {
                        return d0.y(aVar);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            o4.m mVarO = e3.o(l0.l(companion5, (z30.a) objE5), l6.i.j(f11), l6.i.j(32));
            Object objE6 = interfaceC3901q.E();
            if (objE6 == companion6.a()) {
                objE6 = new z30.l() { // from class: vb0.s
                    @Override // z30.l
                    public final Object invoke(Object obj3) {
                        return d0.z((i0) obj3);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            C3423nc.o(strB4, u5.w.d(mVarO, false, (z30.l) objE6, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle3, interfaceC3901q, 0, 0, 131068);
            boolean z12 = (x60.r.q0(r(interfaceC3848i2)) || loginState.getIsLoading()) ? false : true;
            String strB5 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_password_action, interfaceC3901q, i15);
            TextStyle textStyle4 = new TextStyle(ce0.a.r(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
            o4.m mVarP3 = e3.p(x3.h(companion5, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null);
            boolean zX2 = interfaceC3901q.X(lVar);
            Object objE7 = interfaceC3901q.E();
            if (zX2 || objE7 == companion6.a()) {
                objE7 = new z30.a() { // from class: vb0.t
                    @Override // z30.a
                    public final Object invoke() {
                        return d0.A(lVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            C3007e2.h(strB5, textStyle4, mVarP3, 0L, 0L, 0L, 0.0f, null, z12, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE7, interfaceC3901q, 384, 0, 0, 8387832);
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
    public static final j0 v(i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(InterfaceC3848i2 interfaceC3848i2, String value) {
        kotlin.jvm.internal.s.i(value, "value");
        s(interfaceC3848i2, value);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }
}
