package wb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import d90.b;
import kc0.a1;
import kc0.d1;
import kotlin.C3042h7;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.Tooltip;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.yg;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import t2.x3;
import x5.TextStyle;
import xb0.c1;
import xb0.h2;
import xb0.o1;

/* JADX INFO: compiled from: RegistrationScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¡\u0001\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001c²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"", "minRegistrationAge", "Lo4/m;", "modifier", "Lkc0/d1;", "formUseCase", "", "isFromCheckout", "Lkotlin/Function0;", "Ll30/j0;", "onCancel", "onOpenLogin", "onSignUp", "onOpenCustomerService", "Lkotlin/Function1;", "", "onClickLink", "Lkc0/a1;", "onSuggestAddress", "u", "(ILo4/m;Lkc0/d1;ZLz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz3/q;II)V", "error", "s", "(Ljava/lang/String;Lz3/q;II)V", "Ltb0/kh;", "tooltip", "showTooltip", "showHelpdesk", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 {

    /* JADX INFO: compiled from: RegistrationScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationScreenKt$RegistrationLoading$1$1$1", f = "RegistrationScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83805a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f83805a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.AccountCreationErrorPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    private static final void A(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(boolean z11, z30.a aVar, z30.a aVar2, int i11, z30.l lVar, z30.l lVar2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, int i12, final a1 formStepUseCase, z30.a onNextStep, final z30.a onBackStep, InterfaceC3901q interfaceC3901q, int i13) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        kotlin.jvm.internal.s.i(onNextStep, "onNextStep");
        kotlin.jvm.internal.s.i(onBackStep, "onBackStep");
        if (C3804c0.m()) {
            C3804c0.q(-958788987, i13, -1, "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationScreen.<anonymous> (RegistrationScreen.kt:78)");
        }
        if (i12 == 0) {
            interfaceC3901q2.Y(2021755928);
            Object objE = interfaceC3901q2.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.l() { // from class: wb0.n0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return o0.C(interfaceC3848i2, interfaceC3848i22, (Tooltip) obj);
                    }
                };
                interfaceC3901q2.w(objE);
            }
            z30.l lVar3 = (z30.l) objE;
            Object objE2 = interfaceC3901q2.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: wb0.x
                    @Override // z30.a
                    public final Object invoke() {
                        return o0.D(interfaceC3848i23);
                    }
                };
                interfaceC3901q2.w(objE2);
            }
            xb0.p.p(formStepUseCase, z11, onNextStep, aVar, lVar3, (z30.a) objE2, aVar2, onBackStep, interfaceC3901q2, ((i13 >> 3) & 14) | 221184 | (i13 & 896) | ((i13 << 12) & 29360128), 0);
            interfaceC3901q2 = interfaceC3901q2;
            interfaceC3901q2.R();
        } else if (i12 == 1) {
            interfaceC3901q2.Y(2021773345);
            Object objE3 = interfaceC3901q2.E();
            if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.l() { // from class: wb0.y
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return o0.E(interfaceC3848i2, interfaceC3848i22, (Tooltip) obj);
                    }
                };
                interfaceC3901q2.w(objE3);
            }
            o1.l(formStepUseCase, false, onNextStep, onBackStep, aVar2, (z30.l) objE3, interfaceC3901q2, ((i13 >> 3) & 14) | 196608 | (i13 & 896) | (i13 & 7168), 2);
            interfaceC3901q2 = interfaceC3901q2;
            interfaceC3901q2.R();
        } else if (i12 != 2) {
            if (i12 != 3) {
                interfaceC3901q2.Y(-1753531395);
            } else {
                interfaceC3901q2.Y(2021793224);
                boolean zG = interfaceC3901q2.G(formStepUseCase) | ((((i13 & 7168) ^ 3072) > 2048 && interfaceC3901q2.X(onBackStep)) || (i13 & 3072) == 2048);
                Object objE4 = interfaceC3901q2.E();
                if (zG || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new z30.a() { // from class: wb0.z
                        @Override // z30.a
                        public final Object invoke() {
                            return o0.F(formStepUseCase, onBackStep);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                z30.a aVar3 = (z30.a) objE4;
                Object objE5 = interfaceC3901q2.E();
                if (objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new z30.l() { // from class: wb0.a0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return o0.G(interfaceC3848i2, interfaceC3848i22, (Tooltip) obj);
                        }
                    };
                    interfaceC3901q2.w(objE5);
                }
                h2.s(formStepUseCase, i11, z11, onNextStep, aVar3, (z30.l) objE5, lVar, aVar2, lVar2, interfaceC3901q2, ((i13 >> 3) & 14) | 196608 | ((i13 << 3) & 7168), 0);
                interfaceC3901q2 = interfaceC3901q2;
            }
            interfaceC3901q2.R();
        } else {
            interfaceC3901q2.Y(2021784967);
            c1.D(formStepUseCase, onNextStep, onBackStep, aVar2, interfaceC3901q2, (i13 >> 3) & 1022, 0);
            interfaceC3901q2.R();
        }
        final Tooltip tooltipQ = Q(interfaceC3848i2);
        if (tooltipQ == null) {
            interfaceC3901q2.Y(-1748256002);
        } else {
            interfaceC3901q2.Y(-1748256001);
            if (x(interfaceC3848i22)) {
                interfaceC3901q2.Y(-829577257);
                long J = ce0.a.J();
                Object objE6 = interfaceC3901q2.E();
                if (objE6 == InterfaceC3901q.INSTANCE.a()) {
                    objE6 = new z30.a() { // from class: wb0.b0
                        @Override // z30.a
                        public final Object invoke() {
                            return o0.H(interfaceC3848i2, interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                a9.p(null, null, null, null, J, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE6, null, null, null, null, h4.m.e(1190941421, true, new z30.r() { // from class: wb0.c0
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return o0.I(tooltipQ, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 24576, 196608, 6, 1015791);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(-834902840);
            }
            interfaceC3901q2.R();
        }
        interfaceC3901q2.R();
        boolean z12 = z(interfaceC3848i23);
        Object objE7 = interfaceC3901q2.E();
        if (objE7 == InterfaceC3901q.INSTANCE.a()) {
            objE7 = new z30.a() { // from class: wb0.d0
                @Override // z30.a
                public final Object invoke() {
                    return o0.K(interfaceC3848i23);
                }
            };
            interfaceC3901q2.w(objE7);
        }
        yb0.a0.f(z12, (z30.a) objE7, interfaceC3901q2, 48);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Tooltip it) {
        kotlin.jvm.internal.s.i(it, "it");
        R(interfaceC3848i2, it);
        y(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(InterfaceC3848i2 interfaceC3848i2) {
        A(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Tooltip it) {
        kotlin.jvm.internal.s.i(it, "it");
        R(interfaceC3848i2, it);
        y(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(a1 a1Var, z30.a aVar) {
        a1Var.h();
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Tooltip it) {
        kotlin.jvm.internal.s.i(it, "it");
        R(interfaceC3848i2, it);
        y(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        R(interfaceC3848i2, null);
        y(interfaceC3848i22, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(Tooltip tooltip, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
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
                C3804c0.q(1190941421, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationScreen.<anonymous>.<anonymous>.<anonymous> (RegistrationScreen.kt:142)");
            }
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: wb0.e0
                    @Override // z30.a
                    public final Object invoke() {
                        return o0.J(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            yg.d(tooltip, modifier, (z30.a) objE, interfaceC3901q, (i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(z30.a aVar) {
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(InterfaceC3848i2 interfaceC3848i2) {
        A(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(int i11, o4.m mVar, d1 d1Var, boolean z11, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.l lVar, z30.l lVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        u(i11, mVar, d1Var, z11, aVar, aVar2, aVar3, aVar4, lVar, lVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(int i11, o4.m mVar, d1 d1Var, boolean z11, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.l lVar, z30.l lVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        u(i11, mVar, d1Var, z11, aVar, aVar2, aVar3, aVar4, lVar, lVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    private static final Tooltip Q(InterfaceC3848i2<Tooltip> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void R(InterfaceC3848i2<Tooltip> interfaceC3848i2, Tooltip tooltip) {
        interfaceC3848i2.setValue(tooltip);
    }

    public static final void s(String str, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final String str2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        String str3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1538525917);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            str2 = str;
        } else if ((i11 & 6) == 0) {
            str2 = str;
            i13 = (interfaceC3901qJ.X(str2) ? 4 : 2) | i11;
        } else {
            str2 = str;
            i13 = i11;
        }
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            String str4 = i14 != 0 ? null : str2;
            if (C3804c0.m()) {
                C3804c0.q(-1538525917, i13, -1, "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationLoading (RegistrationScreen.kt:161)");
            }
            e.b bVarG = o4.e.INSTANCE.g();
            j.f fVarE = t2.j.f70622a.e();
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarD = n2.j.d(x3.f(companion, 0.0f, 1, null), ce0.a.M(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarE, bVarG, interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (str4 != null) {
                interfaceC3901qJ.Y(-1701803718);
                l30.j0 j0Var2 = l30.j0.f45804a;
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a(null);
                    interfaceC3901qJ.w(objE);
                }
                C3833g1.f(j0Var2, (z30.p) objE, interfaceC3901qJ, 6);
                interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.o(str4, x3.w(companion, l6.i.j(280)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, (i13 & 14) | 48, 0, 131068);
                str3 = str4;
                interfaceC3901q2.R();
            } else {
                str3 = str4;
                interfaceC3901qJ.Y(-1701211494);
                C3042h7.b(x3.r(companion, l6.i.j(64)), 0L, 0.0f, 0.0f, interfaceC3901qJ, 6, 14);
                interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_activating_message, interfaceC3901qJ, 6), x3.w(companion, l6.i.j(280)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.q0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(30), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            str2 = str3;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: wb0.m0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return o0.t(str2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(String str, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(str, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(final int r23, o4.m r24, kc0.d1 r25, boolean r26, z30.a<l30.j0> r27, z30.a<l30.j0> r28, z30.a<l30.j0> r29, z30.a<l30.j0> r30, z30.l<? super java.lang.String, l30.j0> r31, final z30.l<? super kc0.a1, l30.j0> r32, kotlin.InterfaceC3901q r33, final int r34, final int r35) {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wb0.o0.u(int, o4.m, kc0.d1, boolean, z30.a, z30.a, z30.a, z30.a, z30.l, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w() {
        return l30.j0.f45804a;
    }

    private static final boolean x(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void y(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean z(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }
}
