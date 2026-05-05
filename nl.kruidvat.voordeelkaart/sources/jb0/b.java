package jb0;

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

/* JADX INFO: compiled from: CartCheckoutWithOfflineItemsWarningScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "onGoToCheckout", "b", "(Lo4/m;Lz30/a;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: CartCheckoutWithOfflineItemsWarningScreen.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.offline.CartCheckoutWithOfflineItemsWarningScreenKt$CartCheckoutWithOfflineItemsWarningScreen$1$1", f = "CartCheckoutWithOfflineItemsWarningScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41689a;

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
            if (this.f41689a != 0) {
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
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1147826573);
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
                C3804c0.q(-1147826573, i15, -1, "nl.kruidvat.customer.app.ui.cart.offline.CartCheckoutWithOfflineItemsWarningScreen (CartCheckoutWithOfflineItemsWarningScreen.kt:41)");
            }
            j0 j0Var = j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901qJ, 6);
            float f11 = 16;
            o4.m mVarI = v2.i(x3.h(e3.p(mVar4, i.j(f11), 0.0f, 2, null), 0.0f, 1, null), v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null);
            e.Companion companion = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), companion.k(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = k.e(interfaceC3901qJ, mVarI);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            t2.j0 j0Var2 = t2.j0.f70646a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVar5 = mVar4;
            C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_tip, interfaceC3901qJ, 6), "tip", j0Var2.c(x3.r(companion3, i.j(56)), companion.k()), ce0.a.B(), interfaceC3901qJ, c.f91912g | 3120, 0);
            o4.m mVarP = e3.p(companion3, 0.0f, i.j(f11), 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_checkout_with_offline_items_modal_title, interfaceC3901qJ, 6);
            long jG = x.g(24);
            long jG2 = x.g(30);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarP, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion4.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_checkout_with_offline_items_modal_message, interfaceC3901qJ, 6), companion3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), companion4.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_checkout_with_offline_items_continue_checkout_button, interfaceC3901qJ, 6), new TextStyle(ce0.a.t0(), x.g(21), companion4.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, i.j(24), 0.0f, 0.0f, 13, null), ce0.a.U(), 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onGoToCheckout, interfaceC3901qJ, 3456, 0, (i15 << 3) & 7168, 8388592);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.general_back, interfaceC3901qJ, 6), new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, i.j(8), 0.0f, 0.0f, 13, null), ce0.a.Y(), 0L, r1.INSTANCE.g(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onClose, interfaceC3901qJ, 200064, 0, (i15 << 6) & 7168, 8388560);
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
            interfaceC3878m4M.a(new p() { // from class: jb0.a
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
