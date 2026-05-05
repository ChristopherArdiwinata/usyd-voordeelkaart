package jc0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import d90.b;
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
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: InStorePromotionScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "onOpenStoreFinder", "b", "(Lo4/m;Lz30/a;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d1 {

    /* JADX INFO: compiled from: InStorePromotionScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.InStorePromotionScreenKt$InStorePromotionScreen$1$1", f = "InStorePromotionScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41735a;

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
            if (this.f41735a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.CheckoutLoggedInSixteenPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    public static final void b(o4.m mVar, final z30.a<l30.j0> onClose, final z30.a<l30.j0> onOpenStoreFinder, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onClose, "onClose");
        kotlin.jvm.internal.s.i(onOpenStoreFinder, "onOpenStoreFinder");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1958493007);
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
            i13 |= interfaceC3901qJ.G(onOpenStoreFinder) ? 256 : 128;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 147) != 146, i15 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1958493007, i15, -1, "nl.kruidvat.customer.app.ui.folders.InStorePromotionScreen (InStorePromotionScreen.kt:41)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            o4.m mVarI = v2.i(x3.h(e3.p(mVar4, l6.i.j(16), 0.0f, 2, null), 0.0f, 1, null), v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion.g(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarI);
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
            t2.j0 j0Var2 = t2.j0.f70646a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVar5 = mVar4;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_store_account, interfaceC3901qJ, 6), "warning", j0Var2.c(x3.r(companion3, l6.i.j(56)), companion.k()), ce0.a.B(), interfaceC3901qJ, z4.c.f91912g | 3120, 0);
            float f11 = 24;
            o4.m mVarR = e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.ptlp_in_store_promotion_title, interfaceC3901qJ, 6);
            long jG = l6.x.g(24);
            long jG2 = l6.x.g(30);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion4.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            o4.m mVarR2 = e3.r(companion3, 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.ptlp_in_store_promotion_subtitle, interfaceC3901qJ, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), companion4.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.ptlp_in_store_promotion_positive_button, interfaceC3901qJ, 6), new TextStyle(ce0.a.r(), l6.x.g(21), companion4.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), ce0.a.U(), 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onOpenStoreFinder, interfaceC3901qJ, 3456, 0, (i15 << 3) & 7168, 8388592);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.ptlp_in_store_promotion_negative_button, interfaceC3901qJ, 6), new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null), ce0.a.Y(), 0L, ce0.a.i(), l6.i.j(1), null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onClose, interfaceC3901qJ, 1772928, 0, (i15 << 6) & 7168, 8388496);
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
            interfaceC3878m4M.a(new z30.p() { // from class: jc0.c1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d1.c(mVar3, onClose, onOpenStoreFinder, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
