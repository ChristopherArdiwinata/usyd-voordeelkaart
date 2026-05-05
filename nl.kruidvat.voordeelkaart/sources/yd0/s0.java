package yd0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C2220l;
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
import n5.g;
import o4.e;
import t2.e3;
import t2.q3;
import t2.u3;
import x5.TextStyle;

/* JADX INFO: compiled from: StoreFilterComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo4/m;", "modifier", "Lyd0/x;", "type", "", "isSelected", "Lkotlin/Function0;", "Ll30/j0;", "onSelect", "c", "(Lo4/m;Lyd0/x;ZLz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s0 {
    public static final void c(o4.m mVar, final x type, final boolean z11, final z30.a<l30.j0> onSelect, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        o4.m mVar3;
        int i14;
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(onSelect, "onSelect");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1905472376);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
            i13 |= interfaceC3901qJ.d(type.ordinal()) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onSelect) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1905472376, i13, -1, "nl.kruidvat.customer.app.ui.store.StoreFilterComposable (StoreFilterComposable.kt:39)");
            }
            o4.m mVar5 = mVar4;
            o4.m mVarA = s4.f.a(n2.p.h(n2.j.c(mVar4, ce0.a.c(), b3.g.f()), l6.i.j(z11 ? 2 : 1), z11 ? ce0.a.i() : ce0.a.j(), b3.g.f()), b3.g.f());
            boolean z12 = (i13 & 7168) == 2048;
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: yd0.q0
                    @Override // z30.a
                    public final Object invoke() {
                        return s0.d(onSelect);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarA, (z30.a) objE);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            o4.m mVarN = e3.n(o4.m.INSTANCE, l6.i.j(8));
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.r(l6.i.j(4)), companion.i(), interfaceC3901qJ, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarN);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            C2220l.e(u3.f70811a, z11, null, null, null, null, f.f90537a.b(), interfaceC3901qJ, 1572870 | ((i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 30);
            if (type == x.CCE) {
                interfaceC3901qJ.Y(-2135837820);
                i14 = nl.kruidvat.voordeelkaart.R.string.checkout_store_express_filter;
            } else {
                interfaceC3901qJ.Y(-2135835861);
                i14 = nl.kruidvat.voordeelkaart.R.string.checkout_store_tomorrow_filter;
            }
            String strB = s5.f.b(i14, interfaceC3901qJ, 6);
            interfaceC3901qJ.R();
            mVar3 = mVar5;
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final o4.m mVar6 = mVar3;
            interfaceC3878m4M.a(new z30.p() { // from class: yd0.r0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s0.e(mVar6, type, z11, onSelect, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, x xVar, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, xVar, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
