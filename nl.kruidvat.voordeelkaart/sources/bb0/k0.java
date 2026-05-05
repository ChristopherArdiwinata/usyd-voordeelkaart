package bb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kc0.a1;
import kotlin.C3027g2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.gh;
import n5.g;
import o4.m;
import t2.e3;
import t2.j;
import t2.x3;

/* JADX INFO: compiled from: BabyClubEditExpectedChildSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f9995a = new k0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.t<Integer, a1, z30.a<l30.j0>, z30.a<l30.j0>, InterfaceC3901q, Integer, l30.j0> f9996b = h4.m.c(-353730794, false, new z30.t() { // from class: bb0.f0
        @Override // z30.t
        public final Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return k0.g(((Integer) obj).intValue(), (a1) obj2, (z30.a) obj3, (z30.a) obj4, (InterfaceC3901q) obj5, ((Integer) obj6).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(int i11, final a1 formStepUseCase, z30.a onNextStep, z30.a onBackStep, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        kotlin.jvm.internal.s.i(onNextStep, "onNextStep");
        kotlin.jvm.internal.s.i(onBackStep, "onBackStep");
        if (C3804c0.m()) {
            C3804c0.q(-353730794, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.ComposableSingletons$BabyClubEditExpectedChildSheetKt.lambda$-353730794.<anonymous> (BabyClubEditExpectedChildSheet.kt:178)");
        }
        if (i11 == 0) {
            interfaceC3901q.Y(1855892057);
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(formStepUseCase.o(), null, null, null, interfaceC3901q, 0, 7);
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion);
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
            gh.h(null, null, h4.m.e(467676949, true, new z30.r() { // from class: bb0.g0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return k0.i(formStepUseCase, interfaceC3928t5C, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 384, 3);
            C3027g2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_action, interfaceC3901q, 6), e3.n(x3.h(companion, 0.0f, 1, null), l6.i.j(f11)), null, h(interfaceC3928t5C).getIsStepValidated(), null, false, 0.0f, 0.0f, 0.0f, onNextStep, interfaceC3901q, ((i12 << 21) & 1879048192) | 48, 500);
            interfaceC3901q.y();
            interfaceC3901q.R();
        } else if (i11 != 1) {
            interfaceC3901q.Y(1847305708);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(1858366415);
            final InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(formStepUseCase.o(), null, null, null, interfaceC3901q, 0, 7);
            float f12 = 16;
            j.f fVarR2 = t2.j.f70622a.r(l6.i.j(f12));
            m.Companion companion3 = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(fVarR2, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, companion3);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB2 = companion4.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            gh.h(null, null, h4.m.e(-624679746, true, new z30.r() { // from class: bb0.h0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return k0.l(formStepUseCase, interfaceC3928t5C2, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 384, 3);
            C3027g2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_action, interfaceC3901q, 6), e3.n(x3.h(companion3, 0.0f, 1, null), l6.i.j(f12)), null, k(interfaceC3928t5C2).getIsStepValidated(), null, false, 0.0f, 0.0f, 0.0f, onNextStep, interfaceC3901q, ((i12 << 21) & 1879048192) | 48, 500);
            interfaceC3901q.y();
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    private static final FormStepUIState h(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(final a1 a1Var, InterfaceC3928t5 interfaceC3928t5, t2.x KVTooltipScreen, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(onTooltip) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(467676949, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.ComposableSingletons$BabyClubEditExpectedChildSheetKt.lambda$-353730794.<anonymous>.<anonymous>.<anonymous> (BabyClubEditExpectedChildSheet.kt:185)");
            }
            List<Field> listD = h(interfaceC3928t5).d();
            Step stepC = h(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = h(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = h(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: bb0.i0
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.j(a1Var, (Field) obj, obj2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            kc0.j0.y(listD, mVarP, title, null, null, listF, mapK, null, null, null, null, null, null, onTooltip, (z30.p) objE, null, null, interfaceC3901q, 48, (i12 << 6) & 7168, 106392);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    private static final FormStepUIState k(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(final a1 a1Var, InterfaceC3928t5 interfaceC3928t5, t2.x KVTooltipScreen, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(onTooltip) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-624679746, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.ComposableSingletons$BabyClubEditExpectedChildSheetKt.lambda$-353730794.<anonymous>.<anonymous>.<anonymous> (BabyClubEditExpectedChildSheet.kt:220)");
            }
            List<Field> listD = k(interfaceC3928t5).d();
            Step stepC = k(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = k(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = k(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: bb0.j0
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.m(a1Var, (Field) obj, obj2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            kc0.j0.y(listD, mVarP, title, null, null, listF, mapK, null, null, null, null, null, null, onTooltip, (z30.p) objE, null, null, interfaceC3901q, 48, (i12 << 6) & 7168, 106392);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    public final z30.t<Integer, a1, z30.a<l30.j0>, z30.a<l30.j0>, InterfaceC3901q, Integer, l30.j0> f() {
        return f9996b;
    }
}
