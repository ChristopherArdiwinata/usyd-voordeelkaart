package yb0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kc0.a1;
import kc0.d1;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.Tooltip;
import n5.g;
import o4.m;
import t2.e3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: ResetPasswordScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001am\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lo4/m;", "modifier", "Lkc0/d1;", "formUseCase", "", OTUXParamsKeys.OT_UX_TITLE, OTUXParamsKeys.OT_UX_DESCRIPTION, "Lkotlin/Function1;", "Ltb0/kh;", "Ll30/j0;", "onTooltip", "Lkotlin/Function0;", "onForgottenEmailClick", "onSubmit", "q", "(Lo4/m;Lkc0/d1;Ljava/lang/String;Ljava/lang/String;Lz30/l;Lz30/a;Lz30/a;Lz3/q;II)V", "Lkc0/a1;", "formStepUseCase", "onContinue", "k", "(Lo4/m;Lkc0/a1;Lz30/a;Lz30/l;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 {
    private static final void k(o4.m mVar, final a1 a1Var, final z30.a<l30.j0> aVar, final z30.l<? super Tooltip, l30.j0> lVar, final z30.a<l30.j0> aVar2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        o4.m mVar4;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1819795363);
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
            i13 |= interfaceC3901qJ.G(a1Var) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(aVar2) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar5 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1819795363, i13, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordForm (ResetPasswordScreen.kt:111)");
            }
            if (a1Var == null) {
                interfaceC3901qJ.Y(-1848217698);
                interfaceC3901qJ.R();
                interfaceC3901q2 = interfaceC3901qJ;
                mVar4 = mVar5;
            } else {
                interfaceC3901qJ.Y(-1848217697);
                int i15 = i13;
                InterfaceC3928t5 interfaceC3928t5C = v8.a.c(a1Var.o(), null, null, null, interfaceC3901qJ, 0, 7);
                Step stepJ = a1Var.j();
                List<Field> fields = stepJ != null ? stepJ.getFields() : null;
                if (fields == null) {
                    fields = kotlin.collections.u.n();
                }
                List<Field> list = fields;
                m.Companion companion = o4.m.INSTANCE;
                o4.m mVarF = x3.f(companion, 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarF);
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
                float f11 = 16;
                o4.m mVarR = e3.r(mVar5, 0.0f, l6.i.j(f11), 0.0f, l6.i.j(f11), 5, null);
                mVar4 = mVar5;
                Object objE = interfaceC3901qJ.E();
                InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
                if (objE == companion3.a()) {
                    objE = new z30.l() { // from class: yb0.u0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return z0.l((u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                o4.m mVarD = u5.w.d(mVarR, false, (z30.l) objE, 1, null);
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.reset_password_enter_email_hint, interfaceC3901qJ, 6), mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
                List<FormError> listF = ((FormStepUIState) interfaceC3928t5C.getValue()).f();
                if (listF == null) {
                    listF = kotlin.collections.u.n();
                }
                List<FormError> list2 = listF;
                Map mapK = ((FormStepUIState) interfaceC3928t5C.getValue()).k();
                if (mapK == null) {
                    mapK = new HashMap();
                }
                Map map = mapK;
                boolean zG = interfaceC3901qJ.G(a1Var);
                Object objE2 = interfaceC3901qJ.E();
                if (zG || objE2 == companion3.a()) {
                    objE2 = new z30.p() { // from class: yb0.v0
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return z0.m(a1Var, (Field) obj, obj2);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                kc0.j0.y(list, null, null, null, null, list2, map, null, null, null, null, null, null, lVar, (z30.p) objE2, null, null, interfaceC3901qJ, 0, i15 & 7168, 106398);
                o4.m mVarR2 = e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
                boolean z11 = (57344 & i15) == 16384;
                Object objE3 = interfaceC3901qJ.E();
                if (z11 || objE3 == companion3.a()) {
                    objE3 = new z30.a() { // from class: yb0.w0
                        @Override // z30.a
                        public final Object invoke() {
                            return z0.n(aVar2);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                o4.m mVarP = n2.f0.p(mVarR2, false, null, null, null, (z30.a) objE3, 15, null);
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.reset_password_email_forgot, interfaceC3901qJ, 6), mVarP, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.Q(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16642008, null), interfaceC3901qJ, 0, 0, 131068);
                o4.m mVarR3 = e3.r(x3.h(companion, 0.0f, 1, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(f11), 5, null);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.reset_password_proceed_button, interfaceC3901qJ, 6);
                AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
                float fJ = l6.i.j(0);
                boolean isStepValidated = ((FormStepUIState) interfaceC3928t5C.getValue()).getIsStepValidated();
                long jQ = ce0.a.Q();
                TextStyle textStyle = new TextStyle(ce0.a.r(), l6.x.g(21), FontWeight.INSTANCE.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
                boolean z12 = (i15 & 896) == 256;
                Object objE4 = interfaceC3901qJ.E();
                if (z12 || objE4 == companion3.a()) {
                    objE4 = new z30.a() { // from class: yb0.x0
                        @Override // z30.a
                        public final Object invoke() {
                            return z0.o(aVar);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                C3007e2.h(strB, textStyle, mVarR3, jQ, 0L, 0L, fJ, null, isStepValidated, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE4, interfaceC3901qJ, 1575936, 0, 0, 8387760);
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.y();
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: yb0.y0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return z0.p(mVar3, a1Var, aVar, lVar, aVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(o4.m mVar, a1 a1Var, z30.a aVar, z30.l lVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, a1Var, aVar, lVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(o4.m r93, kc0.d1 r94, java.lang.String r95, java.lang.String r96, final z30.l<? super kotlin.Tooltip, l30.j0> r97, final z30.a<l30.j0> r98, final z30.a<l30.j0> r99, kotlin.InterfaceC3901q r100, final int r101, final int r102) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yb0.z0.q(o4.m, kc0.d1, java.lang.String, java.lang.String, z30.l, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(o4.m mVar, d1 d1Var, String str, String str2, z30.l lVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, d1Var, str, str2, lVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar, d1 d1Var) {
        aVar.invoke();
        d1Var.r();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(z30.l lVar, z30.a aVar, int i11, a1 formStepUseCase, z30.a onNextStep, z30.a onBackStep, InterfaceC3901q interfaceC3901q, int i12) {
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        kotlin.jvm.internal.s.i(onNextStep, "onNextStep");
        kotlin.jvm.internal.s.i(onBackStep, "onBackStep");
        if (C3804c0.m()) {
            C3804c0.q(-1955797791, i12, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordScreen.<anonymous>.<anonymous> (ResetPasswordScreen.kt:89)");
        }
        if (i11 == 0) {
            interfaceC3901q.Y(1674002262);
            interfaceC3901q2 = interfaceC3901q;
            k(null, formStepUseCase, onNextStep, lVar, aVar, interfaceC3901q2, i12 & 1008, 1);
        } else {
            interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.Y(351041505);
        }
        interfaceC3901q2.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(o4.m mVar, d1 d1Var, String str, String str2, z30.l lVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, d1Var, str, str2, lVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
