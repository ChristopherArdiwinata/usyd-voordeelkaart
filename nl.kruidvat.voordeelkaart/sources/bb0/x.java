package bb0;

import ab0.BabyClubState;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ee0.l0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kc0.a1;
import kc0.d1;
import kc0.x0;
import kotlin.C3027g2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.a9;
import kotlin.gh;
import n5.g;
import o4.m;
import t2.e3;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: BabyClubEditExpectedChildSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a{\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0018²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Lab0/k$a;", "pregnancy", "Lab0/k;", "babyClubState", "Lkc0/a1;", "expectedChildFormStepUseCase", "Lkc0/d1;", "bornChildFormUseCase", "Lkotlin/Function0;", "Ll30/j0;", "onRemovePregnancy", "Lkotlin/Function1;", "onEditExpectedChild", "onUpdateExpectedChild", "onUpdateBornChild", "onDismiss", "o", "(Lab0/k$a;Lab0/k;Lkc0/a1;Lkc0/d1;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz3/q;I)V", "", "showOptions", "Lkc0/y0;", "expectedChildFormState", "bornChildFormState", "isBorn", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(InterfaceC3848i2 interfaceC3848i2) {
        y(interfaceC3848i2, Boolean.FALSE);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(final a1 a1Var, InterfaceC3928t5 interfaceC3928t5, t2.x KVTooltipScreen, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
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
                C3804c0.q(1485241507, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditExpectedChildSheet.<anonymous>.<anonymous>.<anonymous> (BabyClubEditExpectedChildSheet.kt:140)");
            }
            List<Field> listD = r(interfaceC3928t5).d();
            Step stepC = r(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = r(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = r(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: bb0.o
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return x.C(a1Var, (Field) obj, obj2);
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
    public static final l30.j0 C(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(d1 d1Var, z30.a aVar, t2.x KVTooltipScreen, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(655592514, i11, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditExpectedChildSheet.<anonymous>.<anonymous>.<anonymous> (BabyClubEditExpectedChildSheet.kt:173)");
            }
            x0.m(d1Var, null, null, aVar, k0.f9995a.f(), interfaceC3901q, 24576, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(final a1 a1Var, InterfaceC3928t5 interfaceC3928t5, t2.x KVTooltipScreen, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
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
                C3804c0.q(343883106, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditExpectedChildSheet.<anonymous>.<anonymous>.<anonymous> (BabyClubEditExpectedChildSheet.kt:262)");
            }
            List<Field> listD = r(interfaceC3928t5).d();
            Step stepC = r(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = r(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = r(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: bb0.j
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return x.G(a1Var, (Field) obj, obj2);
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
    public static final l30.j0 G(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(BabyClubState.Pregnancy pregnancy, BabyClubState babyClubState, a1 a1Var, d1 d1Var, z30.a aVar, z30.l lVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        o(pregnancy, babyClubState, a1Var, d1Var, aVar, lVar, aVar2, aVar3, aVar4, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void o(final BabyClubState.Pregnancy pregnancy, final BabyClubState babyClubState, final a1 expectedChildFormStepUseCase, final d1 bornChildFormUseCase, final z30.a<l30.j0> onRemovePregnancy, final z30.l<? super BabyClubState.Pregnancy, l30.j0> onEditExpectedChild, final z30.a<l30.j0> onUpdateExpectedChild, final z30.a<l30.j0> onUpdateBornChild, final z30.a<l30.j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(pregnancy, "pregnancy");
        kotlin.jvm.internal.s.i(babyClubState, "babyClubState");
        kotlin.jvm.internal.s.i(expectedChildFormStepUseCase, "expectedChildFormStepUseCase");
        kotlin.jvm.internal.s.i(bornChildFormUseCase, "bornChildFormUseCase");
        kotlin.jvm.internal.s.i(onRemovePregnancy, "onRemovePregnancy");
        kotlin.jvm.internal.s.i(onEditExpectedChild, "onEditExpectedChild");
        kotlin.jvm.internal.s.i(onUpdateExpectedChild, "onUpdateExpectedChild");
        kotlin.jvm.internal.s.i(onUpdateBornChild, "onUpdateBornChild");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-372835310);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(pregnancy) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(babyClubState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(expectedChildFormStepUseCase) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(bornChildFormUseCase) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onRemovePregnancy) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onEditExpectedChild) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onUpdateExpectedChild) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onUpdateBornChild) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 67108864 : 33554432;
        }
        if (interfaceC3901qJ.q((38347923 & i12) != 38347922, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-372835310, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditExpectedChildSheet (BabyClubEditExpectedChildSheet.kt:48)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.TRUE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(expectedChildFormStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(expectedChildFormStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            boolean zG = ((i12 & 234881024) == 67108864) | interfaceC3901qJ.G(babyClubState);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: bb0.p
                    @Override // z30.a
                    public final Object invoke() {
                        return x.t(babyClubState, onDismiss);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.h((z30.a) objE2, interfaceC3901qJ, 0);
            a9.p(null, null, null, null, ce0.a.c(), 0L, null, null, 0L, 0.0f, (r(interfaceC3928t5C).getIsLoading() || s(interfaceC3928t5C2).getIsLoading()) ? false : true, 0.0f, false, null, null, onDismiss, null, null, null, null, h4.m.e(2065477914, true, new z30.r() { // from class: bb0.q
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return x.u(babyClubState, onRemovePregnancy, onEditExpectedChild, pregnancy, interfaceC3848i2, onUpdateExpectedChild, expectedChildFormStepUseCase, interfaceC3928t5C, bornChildFormUseCase, onUpdateBornChild, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 24576, (i12 >> 9) & 458752, 6, 1014767);
            interfaceC3901q2 = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: bb0.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return x.I(pregnancy, babyClubState, expectedChildFormStepUseCase, bornChildFormUseCase, onRemovePregnancy, onEditExpectedChild, onUpdateExpectedChild, onUpdateBornChild, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean p(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void q(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final FormStepUIState r(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final FormStepUIState s(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(BabyClubState babyClubState, z30.a aVar) {
        if (kotlin.jvm.internal.s.e(babyClubState.getIsUpdateSuccessful(), Boolean.TRUE)) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(BabyClubState babyClubState, final z30.a aVar, final z30.l lVar, final BabyClubState.Pregnancy pregnancy, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar2, final a1 a1Var, final InterfaceC3928t5 interfaceC3928t5, final d1 d1Var, final z30.a aVar3, o4.m modifier, final z30.a aVar4, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final InterfaceC3848i2 interfaceC3848i22;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar4) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2065477914, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditExpectedChildSheet.<anonymous> (BabyClubEditExpectedChildSheet.kt:64)");
            }
            if (p(interfaceC3848i2)) {
                interfaceC3901q.Y(-1343830209);
                o4.m mVarR = e3.r(n2.j.d(modifier, ce0.a.c(), null, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                boolean z11 = babyClubState.getChildrenCount() == 1;
                boolean zX = interfaceC3901q.X(aVar) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: bb0.s
                        @Override // z30.a
                        public final Object invoke() {
                            return x.v(aVar, aVar4);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                z30.a aVar5 = (z30.a) objE;
                boolean zX2 = interfaceC3901q.X(lVar) | interfaceC3901q.G(pregnancy);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: bb0.t
                        @Override // z30.a
                        public final Object invoke() {
                            return x.w(lVar, pregnancy, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                e0.g(mVarR, true, z11, aVar5, (z30.a) objE2, interfaceC3901q, 48, 0);
                interfaceC3901q.R();
            } else if (pregnancy.getShouldCheckBirth()) {
                interfaceC3901q.Y(-1342878726);
                Object objE3 = interfaceC3901q.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE3 == companion.a()) {
                    objE3 = C3886n5.e(null, null, 2, null);
                    interfaceC3901q.w(objE3);
                }
                InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE3;
                Boolean boolX = x(interfaceC3848i23);
                if (boolX == null) {
                    interfaceC3901q.Y(-1342960225);
                    float f11 = 16;
                    j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
                    o4.m mVarR2 = e3.r(e3.n(n2.j.d(modifier, ce0.a.c(), null, 2, null), l6.i.j(f11)), 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                    InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                    o4.m mVarE = o4.k.e(interfaceC3901q, mVarR2);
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
                    C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_birth_check, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
                    String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_birth_check_positive, interfaceC3901q, 6);
                    TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
                    m.Companion companion3 = o4.m.INSTANCE;
                    Object objE4 = interfaceC3901q.E();
                    if (objE4 == companion.a()) {
                        interfaceC3848i22 = interfaceC3848i23;
                        objE4 = new z30.a() { // from class: bb0.u
                            @Override // z30.a
                            public final Object invoke() {
                                return x.z(interfaceC3848i22);
                            }
                        };
                        interfaceC3901q.w(objE4);
                    } else {
                        interfaceC3848i22 = interfaceC3848i23;
                    }
                    final InterfaceC3848i2 interfaceC3848i24 = interfaceC3848i22;
                    C3423nc.o(strB, l0.l(companion3, (z30.a) objE4), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
                    String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_birth_check_negative, interfaceC3901q, 6);
                    TextStyle textStyle2 = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
                    Object objE5 = interfaceC3901q.E();
                    if (objE5 == companion.a()) {
                        objE5 = new z30.a() { // from class: bb0.v
                            @Override // z30.a
                            public final Object invoke() {
                                return x.A(interfaceC3848i24);
                            }
                        };
                        interfaceC3901q.w(objE5);
                    }
                    C3423nc.o(strB2, l0.l(companion3, (z30.a) objE5), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle2, interfaceC3901q, 0, 0, 131068);
                    interfaceC3901q2 = interfaceC3901q;
                    interfaceC3901q2.y();
                    interfaceC3901q2.R();
                } else if (kotlin.jvm.internal.s.e(boolX, Boolean.FALSE)) {
                    interfaceC3901q.Y(-1340559399);
                    o4.m mVarR3 = e3.r(n2.j.d(modifier, ce0.a.c(), null, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                    float f12 = 16;
                    InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(t2.j.f70622a.r(l6.i.j(f12)), o4.e.INSTANCE.k(), interfaceC3901q, 6);
                    int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                    InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
                    o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarR3);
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
                    gh.h(null, null, h4.m.e(1485241507, true, new z30.r() { // from class: bb0.w
                        @Override // z30.r
                        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                            return x.B(a1Var, interfaceC3928t5, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                        }
                    }, interfaceC3901q, 54), interfaceC3901q, 384, 3);
                    boolean isStepValidated = r(interfaceC3928t5).getIsStepValidated();
                    String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_action, interfaceC3901q, 6);
                    o4.m mVarN = e3.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f12));
                    boolean zX3 = interfaceC3901q.X(aVar2);
                    Object objE6 = interfaceC3901q.E();
                    if (zX3 || objE6 == companion.a()) {
                        objE6 = new z30.a() { // from class: bb0.k
                            @Override // z30.a
                            public final Object invoke() {
                                return x.D(aVar2);
                            }
                        };
                        interfaceC3901q.w(objE6);
                    }
                    C3027g2.b(strB3, mVarN, null, isStepValidated, null, false, 0.0f, 0.0f, 0.0f, (z30.a) objE6, interfaceC3901q, 48, 500);
                    interfaceC3901q.y();
                    interfaceC3901q.R();
                    interfaceC3901q2 = interfaceC3901q;
                } else {
                    if (!kotlin.jvm.internal.s.e(boolX, Boolean.TRUE)) {
                        interfaceC3901q.Y(649420830);
                        interfaceC3901q.R();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3901q.Y(-1338646513);
                    o4.m mVarR4 = e3.r(n2.j.d(modifier, ce0.a.c(), null, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                    InterfaceC2455v0 interfaceC2455v0A3 = t2.f0.a(t2.j.f70622a.r(l6.i.j(16)), o4.e.INSTANCE.k(), interfaceC3901q, 6);
                    int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                    InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
                    o4.m mVarE3 = o4.k.e(interfaceC3901q, mVarR4);
                    g.Companion companion5 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB3 = companion5.b();
                    if (interfaceC3901q.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q.J();
                    if (interfaceC3901q.getInserting()) {
                        interfaceC3901q.M(aVarB3);
                    } else {
                        interfaceC3901q.u();
                    }
                    InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
                    C3970z5.i(interfaceC3901qC3, interfaceC2455v0A3, companion5.d());
                    C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion5.f());
                    C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion5.c());
                    C3970z5.g(interfaceC3901qC3, companion5.a());
                    C3970z5.i(interfaceC3901qC3, mVarE3, companion5.e());
                    t2.j0 j0Var3 = t2.j0.f70646a;
                    gh.h(null, null, h4.m.e(655592514, true, new z30.r() { // from class: bb0.l
                        @Override // z30.r
                        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                            return x.E(d1Var, aVar3, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                        }
                    }, interfaceC3901q, 54), interfaceC3901q, 384, 3);
                    interfaceC3901q2 = interfaceC3901q;
                    interfaceC3901q2.y();
                    interfaceC3901q2.R();
                }
                interfaceC3901q2.R();
            } else {
                interfaceC3901q.Y(-1333047479);
                o4.m mVarR5 = e3.r(n2.j.d(modifier, ce0.a.c(), null, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                float f13 = 16;
                InterfaceC2455v0 interfaceC2455v0A4 = t2.f0.a(t2.j.f70622a.r(l6.i.j(f13)), o4.e.INSTANCE.k(), interfaceC3901q, 6);
                int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q.t();
                o4.m mVarE4 = o4.k.e(interfaceC3901q, mVarR5);
                g.Companion companion6 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB4 = companion6.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB4);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC4, interfaceC2455v0A4, companion6.d());
                C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion6.f());
                C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion6.c());
                C3970z5.g(interfaceC3901qC4, companion6.a());
                C3970z5.i(interfaceC3901qC4, mVarE4, companion6.e());
                t2.j0 j0Var4 = t2.j0.f70646a;
                gh.h(null, null, h4.m.e(343883106, true, new z30.r() { // from class: bb0.m
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return x.F(a1Var, interfaceC3928t5, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q, 54), interfaceC3901q, 384, 3);
                boolean isStepValidated2 = r(interfaceC3928t5).getIsStepValidated();
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_action, interfaceC3901q, 6);
                o4.m mVarN2 = e3.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f13));
                boolean zX4 = interfaceC3901q.X(aVar2);
                Object objE7 = interfaceC3901q.E();
                if (zX4 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                    objE7 = new z30.a() { // from class: bb0.n
                        @Override // z30.a
                        public final Object invoke() {
                            return x.H(aVar2);
                        }
                    };
                    interfaceC3901q.w(objE7);
                }
                C3027g2.b(strB4, mVarN2, null, isStepValidated2, null, false, 0.0f, 0.0f, 0.0f, (z30.a) objE7, interfaceC3901q, 48, 500);
                interfaceC3901q.y();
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
    public static final l30.j0 v(z30.a aVar, z30.a aVar2) {
        aVar.invoke();
        if (aVar2 != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(z30.l lVar, BabyClubState.Pregnancy pregnancy, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(pregnancy);
        q(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    private static final Boolean x(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void y(InterfaceC3848i2<Boolean> interfaceC3848i2, Boolean bool) {
        interfaceC3848i2.setValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(InterfaceC3848i2 interfaceC3848i2) {
        y(interfaceC3848i2, Boolean.TRUE);
        return l30.j0.f45804a;
    }
}
