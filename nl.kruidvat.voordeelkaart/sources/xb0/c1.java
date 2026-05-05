package xb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Label;
import com.ovolab.asw.consumer2.forms.models.constraint.FieldType;
import d90.b;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kc0.FormStepUIState;
import kotlin.C3027g2;
import kotlin.C3047i2;
import kotlin.C3067k2;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.rg;
import n5.g;
import o4.m;
import t2.e3;
import t2.h3;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: SignupLoyaltyScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aI\u0010\u0007\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0017²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00158\n@\nX\u008a\u008e\u0002"}, d2 = {"Lkc0/a1;", "formStepUseCase", "Lkotlin/Function0;", "Ll30/j0;", "onContinue", "onBack", "onOpenCustomerService", m20.a.f49006c, "(Lkc0/a1;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "Lkc0/y0;", "state", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "Lcom/ovolab/asw/consumer2/forms/models/Label;", "onClickLoyalty", "y", "(Lkc0/y0;Lz30/p;Lz3/q;I)V", "loyaltyCardField", "", "showPhysicalCardBottomSheet", "useCamera", "", "scannedCardNumber", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c1 {

    /* JADX INFO: compiled from: SignupLoyaltyScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupLoyaltyScreenKt$SignupLoyaltyScreen$5$1", f = "SignupLoyaltyScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86639a;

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
            if (this.f86639a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.NotMemberRegistrationPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SignupLoyaltyScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        b(Object obj) {
            super(0, obj, kc0.a1.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((kc0.a1) this.receiver).g();
        }
    }

    /* JADX INFO: compiled from: SignupLoyaltyScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        c(Object obj) {
            super(0, obj, kc0.a1.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((kc0.a1) this.receiver).g();
        }
    }

    /* JADX INFO: compiled from: SignupLoyaltyScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86640a;

        static {
            int[] iArr = new int[FieldType.values().length];
            try {
                iArr[FieldType.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f86640a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(z30.p pVar, Field field, Label label) {
        pVar.invoke(field, label);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(z30.p pVar, Field field, Label label) {
        pVar.invoke(field, label);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(FormStepUIState formStepUIState, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        y(formStepUIState, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void D(final kc0.a1 r19, z30.a<l30.j0> r20, z30.a<l30.j0> r21, z30.a<l30.j0> r22, kotlin.InterfaceC3901q r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xb0.c1.D(kc0.a1, z30.a, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F() {
        return l30.j0.f45804a;
    }

    private static final void G(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean H(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void I(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(z30.a aVar, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1895871956, i11, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupLoyaltyScreen.<anonymous> (SignupLoyaltyScreen.kt:92)");
            }
            rg.h(null, ce0.a.j0(), false, null, null, null, null, 0L, kotlin.collections.u.e(new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_helpdesk, interfaceC3901q, 6), aVar, false, null, 48, null)), false, null, aVar2, interfaceC3901q, (z4.c.f91912g << 24) | 48, 0, 1789);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(final kc0.a1 a1Var, final z30.a aVar, final InterfaceC3928t5 interfaceC3928t5, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, final InterfaceC3928t5 interfaceC3928t52, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        final InterfaceC3848i2 interfaceC3848i23;
        InterfaceC3901q interfaceC3901q2;
        final InterfaceC3848i2 interfaceC3848i24;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1744221409, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupLoyaltyScreen.<anonymous> (SignupLoyaltyScreen.kt:107)");
            }
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = e3.r(n2.j.d(x3.f(companion, 0.0f, 1, null), ce0.a.j0(), null, 2, null), 0.0f, it.getTop(), 0.0f, 0.0f, 13, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarR);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_loyalty_title, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(32), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(38), null, null, null, 0, 0, null, 16646104, null);
            o4.m mVarR2 = e3.r(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new z30.l() { // from class: xb0.a1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return c1.L((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3423nc.o(strB, u5.w.d(mVarR2, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.enrollment_promoter_description, interfaceC3901q, 6), e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            fc0.s0.b(t2.i0.e(j0Var, companion, 1.0f, false, 2, null), interfaceC3901q, 0, 0);
            FormStepUIState formStepUIStateC0 = c0(interfaceC3928t5);
            boolean zG = interfaceC3901q.G(a1Var) | interfaceC3901q.X(aVar);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == companion3.a()) {
                interfaceC3848i23 = interfaceC3848i2;
                objE2 = new z30.p() { // from class: xb0.b1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return c1.M(a1Var, interfaceC3848i23, aVar, (Field) obj, (Label) obj2);
                    }
                };
                interfaceC3901q.w(objE2);
            } else {
                interfaceC3848i23 = interfaceC3848i2;
            }
            y(formStepUIStateC0, (z30.p) objE2, interfaceC3901q, 0);
            interfaceC3901q.y();
            if (f0(interfaceC3848i23)) {
                interfaceC3901q.Y(-1583456096);
                Object objE3 = interfaceC3901q.E();
                if (objE3 == companion3.a()) {
                    objE3 = C3886n5.e(null, null, 2, null);
                    interfaceC3901q.w(objE3);
                }
                final InterfaceC3848i2 interfaceC3848i25 = (InterfaceC3848i2) objE3;
                Object objE4 = interfaceC3901q.E();
                if (objE4 == companion3.a()) {
                    objE4 = new z30.l() { // from class: xb0.f0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(c1.Q((EnumC3523u7) obj));
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE4, interfaceC3901q, 54, 0);
                long jU = H(interfaceC3848i22) ? ce0.a.u() : ce0.a.J();
                z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close2, interfaceC3901q, 6);
                long jC = H(interfaceC3848i22) ? ce0.a.C() : ce0.a.B();
                Object objE5 = interfaceC3901q.E();
                if (objE5 == companion3.a()) {
                    interfaceC3848i24 = interfaceC3848i22;
                    objE5 = new z30.a() { // from class: xb0.g0
                        @Override // z30.a
                        public final Object invoke() {
                            return c1.R(interfaceC3848i25, interfaceC3848i24);
                        }
                    };
                    interfaceC3901q.w(objE5);
                } else {
                    interfaceC3848i24 = interfaceC3848i22;
                }
                z30.a aVar2 = !H(interfaceC3848i24) ? (z30.a) objE5 : null;
                Object objE6 = interfaceC3901q.E();
                if (objE6 == companion3.a()) {
                    objE6 = new z30.a() { // from class: xb0.h0
                        @Override // z30.a
                        public final Object invoke() {
                            return c1.S(interfaceC3848i23, interfaceC3848i25, interfaceC3848i24);
                        }
                    };
                    interfaceC3901q.w(objE6);
                }
                final InterfaceC3848i2 interfaceC3848i26 = interfaceC3848i24;
                a9.p(null, c3493s7T, cVarC, null, jU, 0L, null, null, jC, 0.0f, false, 0.0f, true, null, aVar2, (z30.a) objE6, null, null, null, null, h4.m.e(-221998228, true, new z30.r() { // from class: xb0.i0
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return c1.T(a1Var, aVar, interfaceC3848i26, interfaceC3928t5, interfaceC3928t52, interfaceC3848i25, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q, 54), interfaceC3901q, (z4.c.f91912g << 6) | 1572864, 196992, 6, 994985);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(-1590156157);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(kc0.a1 a1Var, InterfaceC3848i2 interfaceC3848i2, final z30.a aVar, Field field, Label label) {
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(label, "label");
        a1Var.y(field, label.getName());
        if (x60.r.Z(label.getName(), "physical", true)) {
            G(interfaceC3848i2, true);
        } else {
            a1Var.D(new z30.l() { // from class: xb0.j0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return c1.N(aVar, ((Boolean) obj).booleanValue());
                }
            });
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(z30.a aVar, boolean z11) {
        if (z11) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    private static final String O(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void P(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        P(interfaceC3848i2, null);
        I(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23) {
        G(interfaceC3848i2, false);
        P(interfaceC3848i22, null);
        I(interfaceC3848i23, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(final kc0.a1 a1Var, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3928t5 interfaceC3928t52, final InterfaceC3848i2 interfaceC3848i22, o4.m modifier, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        FormError formErrorPrevious;
        FormError formErrorPrevious2;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-221998228, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupLoyaltyScreen.<anonymous>.<anonymous> (SignupLoyaltyScreen.kt:197)");
            }
            String message = null;
            if (H(interfaceC3848i2)) {
                interfaceC3901q.Y(700541031);
                List<FormError> listF = c0(interfaceC3928t5).f();
                if (listF != null) {
                    ListIterator<FormError> listIterator = listF.listIterator(listF.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            formErrorPrevious2 = null;
                            break;
                        }
                        formErrorPrevious2 = listIterator.previous();
                        FormError formError = formErrorPrevious2;
                        String fieldName = formError.getFieldName();
                        Field fieldE0 = e0(interfaceC3928t52);
                        if (kotlin.jvm.internal.s.e(fieldName, fieldE0 != null ? fieldE0.getName() : null) && formError.getViolated()) {
                            break;
                        }
                    }
                    FormError formError2 = formErrorPrevious2;
                    if (formError2 != null) {
                        message = formError2.getMessage();
                    }
                }
                boolean zG = interfaceC3901q.G(a1Var);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new b(a1Var);
                    interfaceC3901q.w(objE);
                }
                g40.g gVar = (g40.g) objE;
                boolean zG2 = interfaceC3901q.G(a1Var) | interfaceC3901q.X(aVar);
                Object objE2 = interfaceC3901q.E();
                if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: xb0.k0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return c1.U(a1Var, interfaceC3928t52, aVar, (String) obj);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.l lVar = (z30.l) objE2;
                Object objE3 = interfaceC3901q.E();
                if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: xb0.l0
                        @Override // z30.a
                        public final Object invoke() {
                            return c1.W(interfaceC3848i22, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                hc0.c.c(modifier, message, lVar, (z30.a) objE3, (z30.a) gVar, interfaceC3901q, (i12 & 14) | 3072, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(701621939);
                String strO = O(interfaceC3848i22);
                List<FormError> listF2 = c0(interfaceC3928t5).f();
                if (listF2 != null) {
                    ListIterator<FormError> listIterator2 = listF2.listIterator(listF2.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            formErrorPrevious = null;
                            break;
                        }
                        formErrorPrevious = listIterator2.previous();
                        FormError formError3 = formErrorPrevious;
                        String fieldName2 = formError3.getFieldName();
                        Field fieldE02 = e0(interfaceC3928t52);
                        if (kotlin.jvm.internal.s.e(fieldName2, fieldE02 != null ? fieldE02.getName() : null) && formError3.getViolated()) {
                            break;
                        }
                    }
                    FormError formError4 = formErrorPrevious;
                    if (formError4 != null) {
                        message = formError4.getMessage();
                    }
                }
                boolean zG3 = interfaceC3901q.G(a1Var);
                Object objE4 = interfaceC3901q.E();
                if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new c(a1Var);
                    interfaceC3901q.w(objE4);
                }
                g40.g gVar2 = (g40.g) objE4;
                boolean zG4 = interfaceC3901q.G(a1Var) | interfaceC3901q.X(aVar);
                Object objE5 = interfaceC3901q.E();
                if (zG4 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new z30.l() { // from class: xb0.m0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return c1.X(a1Var, interfaceC3928t52, aVar, (String) obj);
                        }
                    };
                    interfaceC3901q.w(objE5);
                }
                ic0.g.g(modifier, strO, message, 0, (z30.l) objE5, (z30.a) gVar2, interfaceC3901q, i12 & 14, 8);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(kc0.a1 a1Var, InterfaceC3928t5 interfaceC3928t5, final z30.a aVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        Field fieldE0 = e0(interfaceC3928t5);
        if (fieldE0 != null) {
            a1Var.y(fieldE0, it);
        }
        a1Var.D(new z30.l() { // from class: xb0.s0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c1.V(aVar, ((Boolean) obj).booleanValue());
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(z30.a aVar, boolean z11) {
        if (z11) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        P(interfaceC3848i2, null);
        I(interfaceC3848i22, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(kc0.a1 a1Var, InterfaceC3928t5 interfaceC3928t5, final z30.a aVar, String card) {
        kotlin.jvm.internal.s.i(card, "card");
        Field fieldE0 = e0(interfaceC3928t5);
        if (fieldE0 != null) {
            a1Var.y(fieldE0, card);
        }
        a1Var.D(new z30.l() { // from class: xb0.t0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c1.Y(aVar, ((Boolean) obj).booleanValue());
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(z30.a aVar, boolean z11) {
        if (z11) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(kc0.a1 a1Var, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        D(a1Var, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(kc0.a1 a1Var, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        D(a1Var, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final FormStepUIState c0(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field d0(InterfaceC3928t5 interfaceC3928t5) {
        Object next;
        Iterator<T> it = c0(interfaceC3928t5).d().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Field) next).getType() == FieldType.LOYALTY_CARD) {
                break;
            }
        }
        return (Field) next;
    }

    private static final Field e0(InterfaceC3928t5<Field> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean f0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void y(final FormStepUIState formStepUIState, final z30.p<? super Field, ? super Label, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901q2;
        Iterator it;
        int i12;
        int i13;
        int i14;
        float f11;
        Label label;
        InterfaceC3901q interfaceC3901q3;
        Iterator it2;
        int i15;
        int i16;
        int i17;
        Label label2;
        float f12;
        Field field;
        InterfaceC3901q interfaceC3901q4;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1298607483);
        int i18 = (i11 & 6) == 0 ? i11 | (interfaceC3901qJ.G(formStepUIState) ? 4 : 2) : i11;
        if ((i11 & 48) == 0) {
            i18 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        int i19 = 1;
        if (interfaceC3901qJ.q((i18 & 19) != 18, i18 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1298607483, i18, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignUpLoyaltyFormRenderer (SignupLoyaltyScreen.kt:249)");
            }
            float f13 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f13));
            float f14 = 0.0f;
            Label label3 = null;
            float f15 = 10;
            o4.m mVarO = e3.o(n2.j.c(x3.h(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.c0(), b3.g.e(l6.i.j(f15), l6.i.j(f15), 0.0f, 0.0f, 12, null)), l6.i.j(f13), l6.i.j(24));
            int i21 = 6;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarO);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            interfaceC3901qJ.Y(1018732861);
            Iterator it3 = formStepUIState.d().iterator();
            while (it3.hasNext()) {
                final Field field2 = (Field) it3.next();
                FieldType type = field2.getType();
                if ((type == null ? -1 : d.f86640a[type.ordinal()]) == i19) {
                    interfaceC3901qJ.Y(733235719);
                    List<Label> values = field2.getValues();
                    if (values == null) {
                        interfaceC3901qJ.Y(733235718);
                        interfaceC3901qJ.R();
                        it = it3;
                        i12 = i18;
                        i13 = i21;
                        i14 = i19;
                        f11 = f14;
                        label = label3;
                        interfaceC3901q3 = interfaceC3901qJ;
                    } else {
                        interfaceC3901qJ.Y(733235719);
                        for (final Label label4 : values) {
                            if (kotlin.jvm.internal.s.e(label4.getName(), field2.getDefaultValue())) {
                                interfaceC3901qJ.Y(518047956);
                                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_loyalty_option_digital, interfaceC3901qJ, i21);
                                o4.m mVarH = x3.h(o4.m.INSTANCE, f14, i19, label3);
                                int i22 = ((i18 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 ? i19 : 0) | (interfaceC3901qJ.G(field2) ? 1 : 0) | (interfaceC3901qJ.G(label4) ? 1 : 0);
                                Object objE = interfaceC3901qJ.E();
                                if (i22 != 0 || objE == InterfaceC3901q.INSTANCE.a()) {
                                    objE = new z30.a() { // from class: xb0.n0
                                        @Override // z30.a
                                        public final Object invoke() {
                                            return c1.z(pVar, field2, label4);
                                        }
                                    };
                                    interfaceC3901qJ.w(objE);
                                }
                                interfaceC3901q4 = interfaceC3901qJ;
                                i15 = i18;
                                field = field2;
                                it2 = it3;
                                i16 = 6;
                                i17 = i19;
                                label2 = label3;
                                C3027g2.b(strB, mVarH, null, false, null, false, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q4, 48, 508);
                                interfaceC3901q4.R();
                            } else {
                                it2 = it3;
                                i15 = i18;
                                final Field field3 = field2;
                                i16 = i21;
                                i17 = i19;
                                label2 = label3;
                                InterfaceC3901q interfaceC3901q5 = interfaceC3901qJ;
                                List<Label> values2 = field3.getValues();
                                if (kotlin.jvm.internal.s.e(label4, values2 != null ? (Label) kotlin.collections.u.G0(values2) : label2)) {
                                    interfaceC3901q5.Y(519005577);
                                    String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_loyalty_option_none, interfaceC3901q5, i16);
                                    TextStyle textStyle = new TextStyle(ce0.a.s(), l6.x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(24), null, null, null, 0, 0, null, 16613336, null);
                                    o4.m mVarH2 = x3.h(o4.m.INSTANCE, 0.0f, i17, label2);
                                    int i23 = ((i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 ? i17 : 0) | (interfaceC3901q5.G(field3) ? 1 : 0) | (interfaceC3901q5.G(label4) ? 1 : 0);
                                    Object objE2 = interfaceC3901q5.E();
                                    if (i23 != 0 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                                        objE2 = new z30.a() { // from class: xb0.q0
                                            @Override // z30.a
                                            public final Object invoke() {
                                                return c1.B(pVar, field3, label4);
                                            }
                                        };
                                        interfaceC3901q5.w(objE2);
                                    }
                                    f12 = 0.0f;
                                    field = field3;
                                    C3067k2.b(strB2, mVarH2, textStyle, 0L, 0L, false, 0.0f, 0.0f, (z30.a) objE2, interfaceC3901q5, 48, 248);
                                    interfaceC3901q4 = interfaceC3901q5;
                                    interfaceC3901q4.R();
                                    i21 = i16;
                                    i19 = i17;
                                    label3 = label2;
                                    interfaceC3901qJ = interfaceC3901q4;
                                    i18 = i15;
                                    field2 = field;
                                    f14 = f12;
                                    it3 = it2;
                                } else {
                                    interfaceC3901q5.Y(518533137);
                                    String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_loyalty_option_physical, interfaceC3901q5, i16);
                                    o4.m mVarH3 = x3.h(o4.m.INSTANCE, 0.0f, i17, label2);
                                    int i24 = ((i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 ? i17 : 0) | (interfaceC3901q5.G(field3) ? 1 : 0) | (interfaceC3901q5.G(label4) ? 1 : 0);
                                    Object objE3 = interfaceC3901q5.E();
                                    if (i24 != 0 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                                        objE3 = new z30.a() { // from class: xb0.o0
                                            @Override // z30.a
                                            public final Object invoke() {
                                                return c1.A(pVar, field3, label4);
                                            }
                                        };
                                        interfaceC3901q5.w(objE3);
                                    }
                                    field = field3;
                                    C3047i2.b(strB3, mVarH3, null, false, null, false, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE3, interfaceC3901q5, 48, 0, 1020);
                                    interfaceC3901q4 = interfaceC3901q5;
                                    interfaceC3901q4.R();
                                }
                            }
                            f12 = 0.0f;
                            i21 = i16;
                            i19 = i17;
                            label3 = label2;
                            interfaceC3901qJ = interfaceC3901q4;
                            i18 = i15;
                            field2 = field;
                            f14 = f12;
                            it3 = it2;
                        }
                        it = it3;
                        i12 = i18;
                        i13 = i21;
                        i14 = i19;
                        f11 = f14;
                        label = label3;
                        interfaceC3901q3 = interfaceC3901qJ;
                        interfaceC3901q3.R();
                        l30.j0 j0Var2 = l30.j0.f45804a;
                    }
                    interfaceC3901q3.R();
                } else {
                    it = it3;
                    i12 = i18;
                    i13 = i21;
                    i14 = i19;
                    f11 = f14;
                    label = label3;
                    interfaceC3901q3 = interfaceC3901qJ;
                    interfaceC3901q3.Y(2101926872);
                    interfaceC3901q3.R();
                    l30.j0 j0Var3 = l30.j0.f45804a;
                }
                i21 = i13;
                i19 = i14;
                label3 = label;
                interfaceC3901qJ = interfaceC3901q3;
                i18 = i12;
                f14 = f11;
                it3 = it;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xb0.r0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return c1.C(formStepUIState, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(z30.p pVar, Field field, Label label) {
        pVar.invoke(field, label);
        return l30.j0.f45804a;
    }
}
