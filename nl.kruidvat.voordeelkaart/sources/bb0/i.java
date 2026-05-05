package bb0;

import ab0.BabyClubState;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.network.model.user.Child;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kc0.a1;
import kotlin.C3027g2;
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
import kotlin.a9;
import kotlin.gh;
import n5.g;
import t2.e3;
import t2.x3;

/* JADX INFO: compiled from: BabyClubEditChildSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aq\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lab0/k;", "babyClubState", "Lkc0/a1;", "formStepUseCase", "Lcom/ovolab/asw/consumer2/network/model/user/Child;", "child", "Lkotlin/Function1;", "Ll30/j0;", "onRemove", "onEdit", "onUpdate", "Lkotlin/Function0;", "onDismiss", "i", "(Lab0/k;Lkc0/a1;Lcom/ovolab/asw/consumer2/network/model/user/Child;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz3/q;I)V", "", "showEditor", "Lkc0/y0;", "formState", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final void i(final BabyClubState babyClubState, final a1 formStepUseCase, final Child child, final z30.l<? super Child, l30.j0> onRemove, final z30.l<? super Child, l30.j0> onEdit, final z30.l<? super Child, l30.j0> onUpdate, final z30.a<l30.j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(babyClubState, "babyClubState");
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        kotlin.jvm.internal.s.i(child, "child");
        kotlin.jvm.internal.s.i(onRemove, "onRemove");
        kotlin.jvm.internal.s.i(onEdit, "onEdit");
        kotlin.jvm.internal.s.i(onUpdate, "onUpdate");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2002045968);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(babyClubState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(formStepUseCase) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(child) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onRemove) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onEdit) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onUpdate) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i12) != 599186, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2002045968, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditChildSheet (BabyClubEditChildSheet.kt:39)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(formStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            boolean zG = interfaceC3901qJ.G(babyClubState) | ((3670016 & i12) == 1048576);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: bb0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return i.m(babyClubState, onDismiss);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.h((z30.a) objE2, interfaceC3901qJ, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, null, null, ce0.a.c(), 0L, null, null, 0L, 0.0f, !l(interfaceC3928t5C).getIsLoading(), 0.0f, false, null, null, onDismiss, null, null, null, null, h4.m.e(659409688, true, new z30.r() { // from class: bb0.c
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return i.n(child, babyClubState, onRemove, onEdit, interfaceC3848i2, onUpdate, formStepUseCase, interfaceC3928t5C, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 24576, (i12 >> 3) & 458752, 6, 1014767);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: bb0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.t(babyClubState, formStepUseCase, child, onRemove, onEdit, onUpdate, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean j(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void k(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final FormStepUIState l(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(BabyClubState babyClubState, z30.a aVar) {
        if (kotlin.jvm.internal.s.e(babyClubState.getIsUpdateSuccessful(), Boolean.TRUE)) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(final Child child, BabyClubState babyClubState, final z30.l lVar, final z30.l lVar2, final InterfaceC3848i2 interfaceC3848i2, final z30.l lVar3, final a1 a1Var, final InterfaceC3928t5 interfaceC3928t5, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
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
                C3804c0.q(659409688, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditChildSheet.<anonymous> (BabyClubEditChildSheet.kt:54)");
            }
            if (j(interfaceC3848i2)) {
                interfaceC3901q.Y(-705834633);
                o4.m mVarD = n2.j.d(modifier, ce0.a.c(), null, 2, null);
                float f11 = 16;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.r(l6.i.j(f11)), o4.e.INSTANCE.k(), interfaceC3901q, 6);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
                g.Companion companion = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
                C3970z5.g(interfaceC3901qC, companion.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                t2.j0 j0Var = t2.j0.f70646a;
                gh.h(null, null, h4.m.e(-504539517, true, new z30.r() { // from class: bb0.g
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return i.q(a1Var, interfaceC3928t5, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q, 54), interfaceC3901q, 384, 3);
                boolean isStepValidated = l(interfaceC3928t5).getIsStepValidated();
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit_action, interfaceC3901q, 6);
                o4.m mVarN = e3.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f11));
                boolean zX = interfaceC3901q.X(lVar3) | interfaceC3901q.G(child);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: bb0.h
                        @Override // z30.a
                        public final Object invoke() {
                            return i.s(lVar3, child);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                C3027g2.b(strB, mVarN, null, isStepValidated, null, false, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 48, 500);
                interfaceC3901q.y();
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-706334384);
                o4.m mVarR = e3.r(modifier, 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                boolean zA = ab0.l.a(child);
                boolean z11 = babyClubState.getChildrenCount() == 1;
                boolean zX2 = interfaceC3901q.X(lVar) | interfaceC3901q.G(child) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: bb0.e
                        @Override // z30.a
                        public final Object invoke() {
                            return i.o(lVar, child, aVar);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.a aVar2 = (z30.a) objE2;
                boolean zX3 = interfaceC3901q.X(lVar2) | interfaceC3901q.G(child);
                Object objE3 = interfaceC3901q.E();
                if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: bb0.f
                        @Override // z30.a
                        public final Object invoke() {
                            return i.p(lVar2, child, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                e0.g(mVarR, zA, z11, aVar2, (z30.a) objE3, interfaceC3901q, 0, 0);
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
    public static final l30.j0 o(z30.l lVar, Child child, z30.a aVar) {
        lVar.invoke(child);
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(z30.l lVar, Child child, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(child);
        k(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(final a1 a1Var, InterfaceC3928t5 interfaceC3928t5, t2.x KVTooltipScreen, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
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
                C3804c0.q(-504539517, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditChildSheet.<anonymous>.<anonymous>.<anonymous> (BabyClubEditChildSheet.kt:74)");
            }
            List<Field> listD = l(interfaceC3928t5).d();
            Step stepC = l(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = l(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = l(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: bb0.a
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return i.r(a1Var, (Field) obj, obj2);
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
    public static final l30.j0 r(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(z30.l lVar, Child child) {
        lVar.invoke(child);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(BabyClubState babyClubState, a1 a1Var, Child child, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        i(babyClubState, a1Var, child, lVar, lVar2, lVar3, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
