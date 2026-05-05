package mb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import d90.b;
import f70.o0;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.utils.g0;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import v4.r1;
import x5.TextStyle;
import z30.p;
import z4.c;

/* JADX INFO: compiled from: CartForbiddenProductTooltipScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "onGoToCheckout", "b", "(Lo4/m;Lz30/a;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: CartForbiddenProductTooltipScreen.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.pharmacy.CartForbiddenProductTooltipScreenKt$CartForbiddenProductTooltipScreen$1$1", f = "CartForbiddenProductTooltipScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f49696a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f49696a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            d80.a.f23479a.e(new b.CheckoutLoggedInSixteenPage(null, null, null, 7, null));
            return j0.f45804a;
        }
    }

    public static final void b(o4.m mVar, final z30.a<j0> onClose, final z30.a<j0> onGoToCheckout, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        s.i(onClose, "onClose");
        s.i(onGoToCheckout, "onGoToCheckout");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2020342039);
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
            i13 |= interfaceC3901qJ.G(onClose) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onGoToCheckout) ? 256 : 128;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 147) != 146, i15 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(2020342039, i15, -1, "nl.kruidvat.customer.app.ui.cart.pharmacy.CartForbiddenProductTooltipScreen (CartForbiddenProductTooltipScreen.kt:41)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = Boolean.valueOf(g0.a());
                interfaceC3901qJ.w(objE);
            }
            ((Boolean) objE).getClass();
            j0 j0Var = j0.f45804a;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new a(null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(j0Var, (p) objE2, interfaceC3901qJ, 6);
            o4.m mVarI = v2.i(x3.h(e3.p(mVar4, i.j(16), 0.0f, 2, null), 0.0f, 1, null), v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null);
            e.Companion companion2 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), companion2.g(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = k.e(interfaceC3901qJ, mVarI);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            m.Companion companion4 = o4.m.INSTANCE;
            o4.m mVarC = j0Var2.c(x3.r(companion4, i.j(56)), companion2.k());
            c cVarC = d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_warning, interfaceC3901qJ, 6);
            r1.Companion companion5 = r1.INSTANCE;
            o4.m mVar5 = mVar4;
            C3559x2.e(cVarC, "warning", mVarC, companion5.h(), interfaceC3901qJ, c.f91912g | 3120, 0);
            float f11 = 24;
            o4.m mVarR = e3.r(companion4, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_forbidden_product_title, interfaceC3901qJ, 6);
            long jG = x.g(24);
            long jG2 = x.g(30);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion6 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion6.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            o4.m mVarR2 = e3.r(companion4, 0.0f, i.j(4), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_forbidden_product_subtitle, interfaceC3901qJ, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), companion6.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_forbidden_product_button, interfaceC3901qJ, 6), new TextStyle(ce0.a.r(), x.g(21), companion6.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.r(x3.h(companion4, 0.0f, 1, null), 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), ce0.a.U(), 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onGoToCheckout, interfaceC3901qJ, 3456, 0, (i15 << 3) & 7168, 8388592);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_abort, interfaceC3901qJ, 6), new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.r(x3.h(companion4, 0.0f, 1, null), 0.0f, i.j(8), 0.0f, 0.0f, 13, null), ce0.a.Y(), 0L, companion5.g(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onClose, interfaceC3901qJ, 200064, 0, (i15 << 6) & 7168, 8388560);
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: mb0.a
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(mVar3, onClose, onGoToCheckout, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(o4.m mVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
