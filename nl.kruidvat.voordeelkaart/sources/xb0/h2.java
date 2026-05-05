package xb0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.FieldType;
import d90.b;
import j$.time.LocalDate;
import j$.time.Period;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kotlin.C3027g2;
import kotlin.C3350j;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.Tooltip;
import kotlin.coroutines.Continuation;
import kotlin.qf;
import kotlin.rg;
import n2.v2;
import n5.g;
import o4.m;
import t2.e3;
import t2.h3;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: SignupPersonalDataScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0099\u0001\u0010\u0011\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0017²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lkc0/a1;", "formStepUseCase", "", "minRegistrationAge", "", "isFromCheckout", "Lkotlin/Function0;", "Ll30/j0;", "onContinue", "onBack", "Lkotlin/Function1;", "Ltb0/kh;", "onTooltip", "", "onClickLink", "onOpenCustomerService", "onSuggestAddress", "s", "(Lkc0/a1;IZLz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz3/q;II)V", "Lkc0/y0;", "state", "showAgeAlert", "trackingSent", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h2 {

    /* JADX INFO: compiled from: SignupPersonalDataScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupPersonalDataScreenKt$SignupPersonalDataScreen$6$1", f = "SignupPersonalDataScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f86680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<FormStepUIState> f86681c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3928t5<FormStepUIState> interfaceC3928t5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f86680b = interfaceC3848i2;
            this.f86681c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f86680b, this.f86681c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f86679a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (h2.v(this.f86680b)) {
                return l30.j0.f45804a;
            }
            List<Field> listD = h2.N(this.f86681c).d();
            if (listD == null || !listD.isEmpty()) {
                Iterator<T> it = listD.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.s.e(((Field) it.next()).getName(), "offersFrequencyToggler")) {
                        d80.a.f23479a.e(new b.ClubMemberRegistrationPage(null, null, null, 7, null));
                        break;
                    }
                }
                d80.a.f23479a.e(new b.NotMemberRegistrationPage(null, null, null, 7, null));
            } else {
                d80.a.f23479a.e(new b.NotMemberRegistrationPage(null, null, null, 7, null));
            }
            h2.w(this.f86680b, true);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(boolean z11, z30.l lVar, kc0.a1 a1Var, Field field) {
        kotlin.jvm.internal.s.i(field, "field");
        if (aa0.f.f1293a.d() && (kotlin.jvm.internal.s.e(field.getName(), "postalCode") || (kotlin.jvm.internal.s.e(field.getName(), "line2") && z11))) {
            lVar.invoke(a1Var);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(final kc0.a1 a1Var, final int i11, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i2) {
        a1Var.A("gender", "NOTTOSAY");
        a1Var.D(new z30.l() { // from class: xb0.v1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return h2.C(a1Var, i11, aVar, interfaceC3848i2, ((Boolean) obj).booleanValue());
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(kc0.a1 a1Var, int i11, z30.a aVar, InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        LocalDate localDateG;
        if (z11) {
            Object objL = a1Var.l(FieldType.DATE);
            String str = objL instanceof String ? (String) objL : null;
            if (str != null && (localDateG = new kc0.j().g(str)) != null) {
                if (Period.between(localDateG, LocalDate.now()).getYears() < i11) {
                    P(interfaceC3848i2, true);
                } else {
                    aVar.invoke();
                }
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(InterfaceC3848i2 interfaceC3848i2) {
        P(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(final z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1569425924, i11, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupPersonalDataScreen.<anonymous>.<anonymous> (SignupPersonalDataScreen.kt:199)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_personaldata_birthdate_accept, interfaceC3901q, 6);
            m.Companion companion = o4.m.INSTANCE;
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xb0.w1
                    @Override // z30.a
                    public final Object invoke() {
                        return h2.F(aVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3423nc.o(strB, e3.p(ee0.l0.l(companion, (z30.a) objE), l6.i.j(16), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262140);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        P(interfaceC3848i2, false);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-300827906, i11, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupPersonalDataScreen.<anonymous>.<anonymous> (SignupPersonalDataScreen.kt:210)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_personaldata_birthdate_deny, interfaceC3901q, 6);
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xb0.x1
                    @Override // z30.a
                    public final Object invoke() {
                        return h2.H(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3423nc.o(strB, e3.p(ee0.l0.l(companion, (z30.a) objE), l6.i.j(16), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262140);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(InterfaceC3848i2 interfaceC3848i2) {
        P(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(967770112, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupPersonalDataScreen.<anonymous>.<anonymous> (SignupPersonalDataScreen.kt:186)");
            }
            String strValueOf = String.valueOf(i11);
            if (strValueOf == null) {
                strValueOf = "";
            }
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.registration_personaldata_age_alert_title, new Object[]{strValueOf}, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262142);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(kc0.a1 a1Var, int i11, boolean z11, z30.a aVar, z30.a aVar2, z30.l lVar, z30.l lVar2, z30.a aVar3, z30.l lVar3, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        s(a1Var, i11, z11, aVar, aVar2, lVar, lVar2, aVar3, lVar3, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(Tooltip tooltip) {
        kotlin.jvm.internal.s.i(tooltip, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(kc0.a1 a1Var, int i11, boolean z11, z30.a aVar, z30.a aVar2, z30.l lVar, z30.l lVar2, z30.a aVar3, z30.l lVar3, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        s(a1Var, i11, z11, aVar, aVar2, lVar, lVar2, aVar3, lVar3, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FormStepUIState N(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean O(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void P(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(final kc0.a1 r22, final int r23, boolean r24, z30.a<l30.j0> r25, z30.a<l30.j0> r26, z30.l<? super kotlin.Tooltip, l30.j0> r27, z30.l<? super java.lang.String, l30.j0> r28, final z30.a<l30.j0> r29, final z30.l<? super kc0.a1, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xb0.h2.s(kc0.a1, int, boolean, z30.a, z30.a, z30.l, z30.l, z30.a, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.a aVar, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1114583260, i11, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupPersonalDataScreen.<anonymous> (SignupPersonalDataScreen.kt:89)");
            }
            rg.h(null, 0L, false, null, null, null, null, 0L, kotlin.collections.u.e(new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_helpdesk, interfaceC3901q, 6), aVar, false, null, 48, null)), false, null, aVar2, interfaceC3901q, z4.c.f91912g << 24, 0, 1791);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(z30.l lVar, final kc0.a1 a1Var, z30.l lVar2, final boolean z11, final z30.l lVar3, final int i11, final z30.a aVar, InterfaceC3928t5 interfaceC3928t5, InterfaceC3848i2 interfaceC3848i2, h3 it, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        final InterfaceC3848i2 interfaceC3848i22;
        Float fValueOf = Float.valueOf(0.48f);
        kotlin.jvm.internal.s.i(it, "it");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2048582895, i13, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.SignupPersonalDataScreen.<anonymous> (SignupPersonalDataScreen.kt:106)");
            }
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarI = v2.i(e3.n(e3.l(x3.f(n2.j.d(companion, ce0.a.c(), null, 2, null), 0.0f, 1, null), it), l6.i.j(f11)), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarI);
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
            List<Field> listD = N(interfaceC3928t5).d();
            Step stepC = N(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = N(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = N(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            Map mapL = z11 ? kotlin.collections.r0.l(l30.z.a("line2", fValueOf), l30.z.a("pobox", fValueOf)) : kotlin.collections.r0.i();
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: xb0.f2
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return h2.z(a1Var, (Field) obj, obj2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.p pVar = (z30.p) objE;
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(lVar3) | interfaceC3901q.G(a1Var);
            Object objE2 = interfaceC3901q.E();
            if (zB || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: xb0.g2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return h2.A(z11, lVar3, a1Var, (Field) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            kc0.j0.y(listD, null, title, null, null, listF, mapK, mapL, null, null, null, null, null, lVar, pVar, lVar2, (z30.l) objE2, interfaceC3901q, 0, 0, 7962);
            qf.e(s5.f.b(nl.kruidvat.voordeelkaart.R.string.privacy_policy_link, interfaceC3901q, 6), new TextStyle(ce0.a.u0(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16646104, null), null, lVar2, interfaceC3901q, 0, 4);
            boolean isStepValidated = N(interfaceC3928t5).getIsStepValidated();
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_personaldata_action, interfaceC3901q, 6);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, null, null, null, 14, null);
            o4.m mVarP = e3.p(x3.h(companion, 0.0f, 1, null), 0.0f, l6.i.j(f11), 1, null);
            boolean zG2 = interfaceC3901q.G(a1Var) | interfaceC3901q.d(i11) | interfaceC3901q.X(aVar);
            Object objE3 = interfaceC3901q.E();
            if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                interfaceC3848i22 = interfaceC3848i2;
                objE3 = new z30.a() { // from class: xb0.q1
                    @Override // z30.a
                    public final Object invoke() {
                        return h2.B(a1Var, i11, aVar, interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE3);
            } else {
                interfaceC3848i22 = interfaceC3848i2;
            }
            C3027g2.b(strB, mVarP, null, isStepValidated, accessibleIconParams, false, 0.0f, 0.0f, 0.0f, (z30.a) objE3, interfaceC3901q, 48, 484);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.y();
            if (O(interfaceC3848i22)) {
                interfaceC3901q2.Y(2145865497);
                Object objE4 = interfaceC3901q2.E();
                if (objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new z30.a() { // from class: xb0.r1
                        @Override // z30.a
                        public final Object invoke() {
                            return h2.D(interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                C3350j.b((z30.a) objE4, h4.m.e(-1569425924, true, new z30.p() { // from class: xb0.s1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return h2.E(aVar, interfaceC3848i22, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q2, 54), null, h4.m.e(-300827906, true, new z30.p() { // from class: xb0.t1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return h2.G(interfaceC3848i22, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q2, 54), null, h4.m.e(967770112, true, new z30.p() { // from class: xb0.u1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return h2.I(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q2, 54), r.f86767a.b(), null, 0L, 0L, 0L, 0L, 0.0f, null, interfaceC3901q, 1772598, 0, 16276);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(2138513971);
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
    public static final l30.j0 z(kc0.a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }
}
