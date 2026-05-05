package sb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kotlin.C3007e2;
import kotlin.C3042h7;
import kotlin.C3185w5;
import kotlin.C3238b7;
import kotlin.C3246c0;
import kotlin.C3353j2;
import kotlin.C3364jd;
import kotlin.C3559x2;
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
import kotlin.coroutines.Continuation;
import kotlin.gh;
import n5.g;
import o4.e;
import o4.m;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: CheckoutCompleteProfileScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aK\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000f²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkc0/a1;", "formStepUseCase", "Lkotlin/Function0;", "Ll30/j0;", "onSuggestAddress", "onSubmitAddress", "onClose", "l", "(Lo4/m;Lkc0/a1;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "Lkc0/y0;", "formUiState", "", "showCancelPopup", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {

    /* JADX INFO: compiled from: CheckoutCompleteProfileScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutCompleteProfileScreenKt$CheckoutCompleteProfileComposable$1$1", f = "CheckoutCompleteProfileScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68384a;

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
            if (this.f68384a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.CheckoutIncompleteProfilePage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    public static final void l(o4.m mVar, final kc0.a1 formStepUseCase, final z30.a<l30.j0> onSuggestAddress, z30.a<l30.j0> aVar, z30.a<l30.j0> aVar2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        final z30.a<l30.j0> onSubmitAddress = aVar;
        final z30.a<l30.j0> onClose = aVar2;
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        kotlin.jvm.internal.s.i(onSuggestAddress, "onSuggestAddress");
        kotlin.jvm.internal.s.i(onSubmitAddress, "onSubmitAddress");
        kotlin.jvm.internal.s.i(onClose, "onClose");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(842733372);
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
            i13 |= interfaceC3901qJ.G(formStepUseCase) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onSuggestAddress) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onSubmitAddress) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onClose) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            final o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(842733372, i13, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutCompleteProfileComposable (CheckoutCompleteProfileScreen.kt:69)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            int i15 = i13;
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(formStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            h4.f fVarE = h4.m.e(-1642974728, true, new z30.p() { // from class: sb0.j
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.p(interfaceC3928t5C, onClose, interfaceC3848i2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            z30.q qVar = new z30.q() { // from class: sb0.l
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return u.s(mVar4, onSubmitAddress, interfaceC3928t5C, onClose, formStepUseCase, onSuggestAddress, interfaceC3848i2, (t2.h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            };
            onClose = onClose;
            onSubmitAddress = onSubmitAddress;
            o4.m mVar5 = mVar4;
            C3238b7.f(mVar5, fVarE, null, null, null, 0, 0L, 0L, null, h4.m.e(-397021235, true, qVar, interfaceC3901qJ, 54), interfaceC3901qJ, (i15 & 14) | 805306416, 508);
            interfaceC3901qJ = interfaceC3901qJ;
            if (n(interfaceC3848i2)) {
                interfaceC3901qJ.Y(1791244445);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_abort_title, interfaceC3901qJ, 6);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_abort_subtitle, interfaceC3901qJ, 6);
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_abort_save, interfaceC3901qJ, 6);
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_abort_cancel, interfaceC3901qJ, 6);
                long jN0 = ce0.a.n0();
                long jN02 = ce0.a.n0();
                long jT = ce0.a.t();
                long jW = ce0.a.w();
                long jH0 = ce0.a.h0();
                m.Companion companion2 = o4.m.INSTANCE;
                boolean z11 = (57344 & i15) == 16384;
                Object objE3 = interfaceC3901qJ.E();
                if (z11 || objE3 == companion.a()) {
                    objE3 = new z30.a() { // from class: sb0.m
                        @Override // z30.a
                        public final Object invoke() {
                            return u.x(onClose, interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                z30.a aVar3 = (z30.a) objE3;
                boolean z12 = (i15 & 7168) == 2048;
                Object objE4 = interfaceC3901qJ.E();
                if (z12 || objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: sb0.n
                        @Override // z30.a
                        public final Object invoke() {
                            return u.y(onSubmitAddress, interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                C3185w5.h(companion2, strB, strB2, strB3, strB4, jN0, jN02, jT, jW, jH0, aVar3, (z30.a) objE4, interfaceC3901qJ, 920322054, 0, 0);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(1782967910);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.o
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.z(mVar3, formStepUseCase, onSuggestAddress, onSubmitAddress, onClose, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final FormStepUIState m(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean n(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void o(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(final InterfaceC3928t5 interfaceC3928t5, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1642974728, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutCompleteProfileComposable.<anonymous> (CheckoutCompleteProfileScreen.kt:84)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarH = t2.x3.h(companion, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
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
            C3246c0.o(b6.f67679a.b(), n2.j.d(companion, ce0.a.c(), null, 2, null), null, h4.m.e(-286820046, true, new z30.q() { // from class: sb0.p
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return u.q(interfaceC3928t5, aVar, interfaceC3848i2, (t2.t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), 0.0f, null, C3364jd.f78397a.g(ce0.a.M(), 0L, 0L, 0L, 0L, interfaceC3901q, (C3364jd.f78407k << 15) | 6, 30), null, interfaceC3901q, 3126, 180);
            C3353j2.h(null, l6.i.j(1), ce0.a.j(), interfaceC3901q, 432, 1);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(final InterfaceC3928t5 interfaceC3928t5, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, t2.t3 CenterAlignedTopAppBar, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-286820046, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutCompleteProfileComposable.<anonymous>.<anonymous>.<anonymous> (CheckoutCompleteProfileScreen.kt:90)");
            }
            o4.m mVarA = s4.f.a(t2.e3.r(o4.m.INSTANCE, 0.0f, 0.0f, l6.i.j(16), 0.0f, 11, null), b3.g.f());
            boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: sb0.k
                    @Override // z30.a
                    public final Object invoke() {
                        return u.r(aVar, interfaceC3928t5, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.close, interfaceC3901q, 6), ee0.l0.l(mVarA, (z30.a) objE), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z30.a aVar, InterfaceC3928t5 interfaceC3928t5, InterfaceC3848i2 interfaceC3848i2) {
        if (m(interfaceC3928t5).l()) {
            o(interfaceC3848i2, true);
        } else {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(o4.m mVar, z30.a aVar, final InterfaceC3928t5 interfaceC3928t5, final z30.a aVar2, final kc0.a1 a1Var, final z30.a aVar3, final InterfaceC3848i2 interfaceC3848i2, t2.h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-397021235, i12, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutCompleteProfileComposable.<anonymous> (CheckoutCompleteProfileScreen.kt:110)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarF = t2.x3.f(n2.j.d(companion, ce0.a.c(), null, 2, null), 0.0f, 1, null);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.y yVar = t2.y.f70889a;
            o4.m mVarI = n2.v2.i(companion, n2.v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion2.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarI);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f11 = 16;
            gh.h(t2.e3.r(mVar, 0.0f, l6.i.j(innerPadding.getTop() + l6.i.j(f11)), 0.0f, 0.0f, 13, null), null, h4.m.e(1942910426, true, new z30.r() { // from class: sb0.q
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.t(a1Var, aVar3, interfaceC3928t5, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 384, 2);
            o4.m mVarH = t2.x3.h(t2.e3.r(companion, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
            boolean isStepValidated = m(interfaceC3928t5).getIsStepValidated();
            long jQ = ce0.a.Q();
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_save_profile_address, interfaceC3901q, 6), new TextStyle(ce0.a.r(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), mVarH, jQ, 0L, 0L, 0.0f, null, isStepValidated, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q, 3072, 0, 0, 8388336);
            o4.m mVarC = j0Var.c(t2.e3.r(companion, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), companion2.g());
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_abort, interfaceC3901q, 6);
            r1.Companion companion4 = v4.r1.INSTANCE;
            long jG = companion4.g();
            long jG2 = l6.x.g(21);
            long jG3 = l6.x.g(24);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), jG2, FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG3, null, null, null, 0, 0, null, 16613336, null);
            boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(aVar2);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: sb0.r
                    @Override // z30.a
                    public final Object invoke() {
                        return u.w(aVar2, interfaceC3928t5, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3007e2.h(strB, textStyle, mVarC, jG, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901q, 3072, 0, 0, 8388592);
            interfaceC3901q.y();
            if (m(interfaceC3928t5).getIsLoading()) {
                interfaceC3901q.Y(1471883723);
                C3042h7.b(n2.j.c(t2.x3.f(companion, 0.0f, 1, null), v4.r1.n(companion4.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), b3.g.c(l6.i.j(f11))), 0L, 0.0f, 0.0f, interfaceC3901q, 0, 14);
            } else {
                interfaceC3901q.Y(1463997199);
            }
            interfaceC3901q.R();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(final kc0.a1 a1Var, final z30.a aVar, InterfaceC3928t5 interfaceC3928t5, t2.x KVTooltipScreen, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        Float fValueOf = Float.valueOf(0.48f);
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(onTooltip) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1942910426, i12, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutCompleteProfileComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutCompleteProfileScreen.kt:121)");
            }
            List<Field> listD = m(interfaceC3928t5).d();
            Step stepC = m(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            Step stepC2 = m(interfaceC3928t5).c();
            String subtitle = stepC2 != null ? stepC2.getSubtitle() : null;
            List<FormError> listF = m(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = m(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            Map mapL = kotlin.collections.r0.l(l30.z.a("line2", fValueOf), l30.z.a("pobox", fValueOf));
            o4.m mVarN = t2.e3.n(o4.m.INSTANCE, l6.i.j(16));
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: sb0.s
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return u.u(a1Var, (Field) obj, obj2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.p pVar = (z30.p) objE;
            boolean zX = interfaceC3901q.X(aVar);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: sb0.t
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return u.v(aVar, (Field) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            kc0.j0.y(listD, mVarN, title, subtitle, null, listF, mapK, mapL, null, null, null, null, null, onTooltip, pVar, null, (z30.l) objE2, interfaceC3901q, 12582960, (i12 << 6) & 7168, 40720);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(kc0.a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(z30.a aVar, Field field) {
        kotlin.jvm.internal.s.i(field, "field");
        if (aa0.f.f1293a.d() && (kotlin.jvm.internal.s.e(field.getName(), "postalCode") || kotlin.jvm.internal.s.e(field.getName(), "line2"))) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(z30.a aVar, InterfaceC3928t5 interfaceC3928t5, InterfaceC3848i2 interfaceC3848i2) {
        if (m(interfaceC3928t5).l()) {
            o(interfaceC3848i2, true);
        } else {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        o(interfaceC3848i2, false);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        o(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(o4.m mVar, kc0.a1 a1Var, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, a1Var, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
