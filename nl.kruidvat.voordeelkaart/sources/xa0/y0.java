package xa0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import d90.b;
import i6.j;
import java.util.Iterator;
import kc0.FormStepUIState;
import kotlin.C3027g2;
import kotlin.C3047i2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.pd;
import kotlin.ug;
import n2.k1;
import n2.v2;
import n5.g;
import o4.m;
import t2.e3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: AddPointsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a_\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f2\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Lkc0/a1;", "formStepUseCase", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "onSubmitPoints", "q", "(Lkc0/a1;Lz30/a;Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", "Lkc0/y0;", "state", "Lkotlin/Function1;", "Ltb0/kh;", "onTooltip", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "", "onValueChange", "n", "(Lo4/m;Lkc0/y0;Lz30/l;Lz30/p;Lz30/a;Lz3/q;II)V", "onDismiss", "l", "(Lo4/m;Lz30/a;Lz3/q;II)V", "", "showForm", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: AddPointsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.misc.AddPointsScreenKt$AddPointsConfirmation$1$1", f = "AddPointsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86492a;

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
            if (this.f86492a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.AccountAddPointsPage("Add Points Confirmation", null, null, null, 14, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddPointsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.misc.AddPointsScreenKt$AddPointsForm$2$1", f = "AddPointsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86493a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f86493a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.AccountAddPointsPage("Add Points Form", null, null, null, 14, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddPointsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.misc.AddPointsScreenKt$AddPointsScreen$1$1", f = "AddPointsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86494a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f86494a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.AccountAddPointsPage("Add Points Landing", null, null, null, 14, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(kc0.a1 a1Var, Field field, Object value) {
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(field, value);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(kc0.a1 a1Var, z30.a aVar, z30.a aVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        q(a1Var, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final void l(o4.m mVar, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1726045932);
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
            i13 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1726045932, i13, -1, "nl.kruidvat.customer.app.ui.account.misc.AddPointsConfirmation (AddPointsScreen.kt:276)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            float f11 = 16;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.r(l6.i.j(f11)), o4.e.INSTANCE.g(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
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
            t2.j0 j0Var2 = t2.j0.f70646a;
            k1.c(s5.d.c(2131165958, interfaceC3901qJ, 6), null, null, null, null, 0.0f, null, interfaceC3901qJ, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_bottomsheet_confirmation_headwr, interfaceC3901qJ, 6);
            long jG = l6.x.g(24);
            long jG2 = l6.x.g(30);
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion2 = i6.j.INSTANCE;
            TextStyle textStyle = new TextStyle(jU0, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion2.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null);
            m.Companion companion3 = o4.m.INSTANCE;
            C3423nc.o(strB, e3.p(companion3, l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 48, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_bottomsheet_confirmation_descriptio, interfaceC3901qJ, 6), e3.p(companion3, l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, companion2.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 48, 0, 131068);
            o4.m mVar4 = mVar3;
            C3047i2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_bottomsheet_close, interfaceC3901qJ, 6), e3.n(x3.h(companion3, 0.0f, 1, null), l6.i.j(f11)), null, false, null, false, 0.0f, 0.0f, 0.0f, 0.0f, aVar, interfaceC3901qJ, 48, (i13 >> 3) & 14, 1020);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.o0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.m(mVar2, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void n(o4.m r98, kc0.FormStepUIState r99, final z30.l<? super kotlin.Tooltip, l30.j0> r100, z30.p<? super com.ovolab.asw.consumer2.forms.models.Field, java.lang.Object, l30.j0> r101, final z30.a<l30.j0> r102, kotlin.InterfaceC3901q r103, final int r104, final int r105) {
        /*
            Method dump skipped, instruction units count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xa0.y0.n(o4.m, kc0.y0, z30.l, z30.p, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(Field field, Object obj) {
        kotlin.jvm.internal.s.i(field, "<unused var>");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(o4.m mVar, FormStepUIState formStepUIState, z30.l lVar, z30.p pVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(mVar, formStepUIState, lVar, pVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void q(final kc0.a1 formStepUseCase, final z30.a<l30.j0> onBack, final z30.a<l30.j0> onSubmitPoints, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onSubmitPoints, "onSubmitPoints");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-555995667);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(formStepUseCase) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onBack) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onSubmitPoints) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-555995667, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AddPointsScreen (AddPointsScreen.kt:57)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new c(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            interfaceC3901q2 = interfaceC3901qJ;
            pd.k(null, h4.m.e(1313089308, true, new z30.p() { // from class: xa0.n0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.t(onBack, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.c(), 0L, null, false, true, false, null, c1.f86347a.b(), null, null, null, null, null, h4.m.e(107996085, true, new z30.r() { // from class: xa0.p0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return y0.u(formStepUseCase, interfaceC3848i2, onSubmitPoints, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 1572912, 805309446, 515005);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.q0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.B(formStepUseCase, onBack, onSubmitPoints, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean r(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void s(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1313089308, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AddPointsScreen.<anonymous> (AddPointsScreen.kt:68)");
            }
            ug.c(null, s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points, interfaceC3901q, 6), null, null, null, null, false, 0L, 0L, l6.i.j(0), 0.0f, null, false, null, 0L, null, false, aVar, null, interfaceC3901q, 805306368, 0, 392701);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(final kc0.a1 a1Var, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar, t2.x KVScaffold, final z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(onTooltip) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(107996085, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AddPointsScreen.<anonymous> (AddPointsScreen.kt:83)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarI = v2.i(x3.f(companion, 0.0f, 1, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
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
            k1.c(s5.d.c(2131165837, interfaceC3901q, 6), null, x3.h(companion, 0.0f, 1, null), null, InterfaceC2414l.INSTANCE.a(), 0.0f, null, interfaceC3901q, z4.c.f91912g | 25008, 104);
            float f11 = 16;
            float f12 = 8;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_addpoint_header, interfaceC3901q, 6), e3.r(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(f12), 5, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_addpoints_description, interfaceC3901q, 6), e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_action, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.r(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(24), null, null, null, 0, 0, null, 16613336, null);
            o4.m mVarR = e3.r(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(32), 5, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xa0.r0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.v(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3027g2.b(strB, mVarR, textStyle, false, null, false, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 805306368, 504);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_list_header, interfaceC3901q, 6), e3.r(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.Y(1527708384);
            Iterator it = kotlin.collections.u.q(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_list_text1, interfaceC3901q2, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_list_text2, interfaceC3901q2, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_list_text3, interfaceC3901q2, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_list_text4, interfaceC3901q2, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_list_text5, interfaceC3901q2, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_points_list_text6, interfaceC3901q2, 6)).iterator();
            while (it.hasNext()) {
                C3423nc.o(" •  " + ((String) it.next()), e3.r(e3.p(o4.m.INSTANCE, l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f12), 7, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (r(interfaceC3848i2)) {
                interfaceC3901q2.Y(384511675);
                final InterfaceC3928t5 interfaceC3928t5B = C3837g5.b(a1Var.o(), null, interfaceC3901q2, 0, 1);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_addpoints_error, interfaceC3901q2, 6);
                String errorString = w(interfaceC3928t5B).getErrorString();
                String str = !(errorString == null || x60.r.q0(errorString)) ? strB2 : null;
                boolean zG = interfaceC3901q2.G(a1Var);
                Object objE2 = interfaceC3901q2.E();
                if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: xa0.s0
                        @Override // z30.a
                        public final Object invoke() {
                            return y0.x(a1Var, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                a9.p(null, null, null, null, 0L, 0L, null, str, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE2, null, null, null, null, h4.m.e(-1758023294, true, new z30.r() { // from class: xa0.t0
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return y0.y(onTooltip, a1Var, aVar, interfaceC3928t5B, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 0, 0, 6, 1015679);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(377588941);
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
    public static final l30.j0 v(InterfaceC3848i2 interfaceC3848i2) {
        s(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    private static final FormStepUIState w(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(kc0.a1 a1Var, InterfaceC3848i2 interfaceC3848i2) {
        a1Var.h();
        s(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(z30.l lVar, final kc0.a1 a1Var, z30.a aVar, InterfaceC3928t5 interfaceC3928t5, o4.m modifier, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar2) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1758023294, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AddPointsScreen.<anonymous>.<anonymous> (AddPointsScreen.kt:187)");
            }
            if (w(interfaceC3928t5).getIsSubmitted()) {
                interfaceC3901q.Y(-440670689);
                boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
                Object objE = interfaceC3901q.E();
                if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: xa0.u0
                        @Override // z30.a
                        public final Object invoke() {
                            return y0.z(aVar2);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                l(modifier, (z30.a) objE, interfaceC3901q, i12 & 14, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-440445753);
                FormStepUIState formStepUIStateW = w(interfaceC3928t5);
                boolean zG = interfaceC3901q.G(a1Var);
                Object objE2 = interfaceC3901q.E();
                if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.p() { // from class: xa0.v0
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return y0.A(a1Var, (Field) obj, obj2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                n(modifier, formStepUIStateW, lVar, (z30.p) objE2, aVar, interfaceC3901q, i12 & 14, 0);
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
    public static final l30.j0 z(z30.a aVar) {
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }
}
