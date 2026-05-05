package gb0;

import com.adyen.threeds2.R;
import kotlin.C3022f7;
import kotlin.C3559x2;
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
import o4.m;
import t2.e3;
import t2.q3;
import t2.u3;
import t2.x3;

/* JADX INFO: compiled from: MarketplaceLabelComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onInfoClick", "c", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p1 {
    public static final void c(o4.m mVar, final z30.a<l30.j0> onInfoClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        kotlin.jvm.internal.s.i(onInfoClick, "onInfoClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1399970058);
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
            i13 |= interfaceC3901qJ.G(onInfoClick) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1399970058, i13, -1, "nl.kruidvat.customer.app.ui.cart.entry.MarketplaceLabelComposable (MarketplaceLabelComposable.kt:37)");
            }
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.i(), interfaceC3901qJ, 48);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            u3 u3Var = u3.f70811a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_marketplace_product_badge, interfaceC3901qJ, 6);
            long jD = ce0.a.d();
            int i15 = i13;
            long jT0 = ce0.a.t0();
            long jG = v4.r1.INSTANCE.g();
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVar4 = mVar3;
            C3022f7.d(u3Var.a(companion2, 1.0f, false), strB, jT0, jD, v4.r1.j(jG), 0, interfaceC3901qJ, 28032, 32);
            o4.m mVarA = s4.f.a(e3.r(x3.r(companion2, k00.a.g(24, interfaceC3901qJ, 6)), l6.i.j(4), 0.0f, 0.0f, 0.0f, 14, null), b3.g.f());
            boolean z11 = (i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: gb0.n1
                    @Override // z30.a
                    public final Object invoke() {
                        return p1.d(onInfoClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_info, interfaceC3901qJ, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_icon_info, interfaceC3901qJ, 6), ee0.l0.l(mVarA, (z30.a) objE), ce0.a.x0(), interfaceC3901qJ, z4.c.f91912g | 3072, 0);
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
            interfaceC3878m4M.a(new z30.p() { // from class: gb0.o1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return p1.e(mVar2, onInfoClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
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
    public static final l30.j0 e(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
