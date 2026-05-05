package kotlin;

import b6.FontWeight;
import ce0.c;
import com.adyen.threeds2.R;
import j00.q;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.x5;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import s5.f;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.w;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: KVQuickLinks.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onOpenPreviousOrders", "onOpenWishlist", "f", "(Lo4/m;Lz30/a;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class qc {
    public static final void f(m mVar, a<j0> aVar, a<j0> onOpenWishlist, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        final a<j0> aVar2;
        InterfaceC3901q interfaceC3901q2;
        final m mVar3;
        final a<j0> onOpenPreviousOrders = aVar;
        s.i(onOpenPreviousOrders, "onOpenPreviousOrders");
        s.i(onOpenWishlist, "onOpenWishlist");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-20682214);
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
            i13 |= interfaceC3901qJ.G(onOpenPreviousOrders) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenWishlist) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            mVar3 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-20682214, i13, -1, "nl.kruidvat.customer.app.ui.common.KVQuickLinksContainer (KVQuickLinks.kt:35)");
            }
            j jVar = j.f70622a;
            float f11 = 16;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.r(i.j(f11)), e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVar3);
            g.Companion companion = g.INSTANCE;
            a<g> aVarB = companion.b();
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
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = f.b(nl.kruidvat.voordeelkaart.R.string.categories_shortcut_header, interfaceC3901qJ, 6);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
            m mVarH = x3.h(e3.p(m.INSTANCE, i.j(f11), 0.0f, 2, null), 0.0f, 1, null);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: tb0.lc
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return qc.g((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(strB, w.d(mVarH, false, (l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q2, 0, 0, 131068);
            onOpenPreviousOrders = aVar;
            aVar2 = onOpenWishlist;
            q.q(e3.p(x3.h(mVar3, 0.0f, 1, null), i.j(f11), 0.0f, 2, null), null, null, jVar.r(i.j(f11)), jVar.r(i.j(f11)), null, h4.m.e(270730141, true, new r() { // from class: tb0.mc
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return qc.h(onOpenPreviousOrders, aVar2, (j00.r) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q2, 1600512, 38);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            aVar2 = onOpenWishlist;
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final a<j0> aVar3 = aVar2;
            interfaceC3878m4M.a(new p() { // from class: tb0.nc
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return qc.k(mVar3, onOpenPreviousOrders, aVar3, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(a aVar, a aVar2, j00.r RowColumnAccessibility, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(270730141, i11, -1, "nl.kruidvat.customer.app.ui.common.KVQuickLinksContainer.<anonymous>.<anonymous> (KVQuickLinks.kt:65)");
            }
            z4.c cVarC = d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_quicklink_previous_orders, interfaceC3901q, 6);
            String strB = f.b(nl.kruidvat.voordeelkaart.R.string.categories_shortcut_previous_orders, interfaceC3901q, 6);
            m.Companion companion = m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new l() { // from class: tb0.oc
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return qc.i((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarD = w.d(companion, false, (l) objE, 1, null);
            int i12 = z4.c.f91912g;
            x5.h(strB, mVarD, null, cVarC, null, 0.0f, aVar, interfaceC3901q, i12 << 9, 52);
            z4.c cVarC2 = d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_quicklink_favourites, interfaceC3901q, 6);
            String strB2 = f.b(nl.kruidvat.voordeelkaart.R.string.categories_shortcut_favourites, interfaceC3901q, 6);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion2.a()) {
                objE2 = new l() { // from class: tb0.pc
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return qc.j((i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            x5.h(strB2, w.d(companion, false, (l) objE2, 1, null), null, cVarC2, null, 0.0f, aVar2, interfaceC3901q, i12 << 9, 52);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(m mVar, a aVar, a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
