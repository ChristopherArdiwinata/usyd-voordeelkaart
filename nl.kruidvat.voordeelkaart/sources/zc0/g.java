package zc0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3126q1;
import kotlin.C3238b7;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jg;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.core.KVApp;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.j;
import t2.x3;
import x5.TextStyle;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: GratisExtraKortingDetailScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "e", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final void e(m mVar, final z30.a<j0> onBack, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final m mVar3;
        s.i(onBack, "onBack");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1613560011);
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
            i13 |= interfaceC3901qJ.G(onBack) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            m mVar4 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1613560011, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.extra_korting.GratisExtraKortigDetailScreen (GratisExtraKortingDetailScreen.kt:29)");
            }
            final String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.b(), aa0.a.ClubCash4PointsDetailsImageURL);
            interfaceC3901q2 = interfaceC3901qJ;
            mVar3 = mVar4;
            C3238b7.f(mVar3, h4.m.e(261505423, true, new p() { // from class: zc0.c
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g.f(onBack, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(1261711194, true, new q() { // from class: zc0.d
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return g.h(strD, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (i13 & 14) | 805306416, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: zc0.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g.i(mVar3, onBack, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(261505423, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.extra_korting.GratisExtraKortigDetailScreen.<anonymous> (GratisExtraKortingDetailScreen.kt:38)");
            }
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: zc0.f
                    @Override // z30.a
                    public final Object invoke() {
                        return g.g(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            jg.b(false, false, true, null, null, (z30.a) objE, interfaceC3901q, 390, 26);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(String str, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1261711194, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.extra_korting.GratisExtraKortigDetailScreen.<anonymous> (GratisExtraKortingDetailScreen.kt:44)");
            }
            m.Companion companion = m.INSTANCE;
            m mVarI = v2.i(e3.l(companion, innerPadding), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarI);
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
            C3126q1.b(str, x3.f(companion, 0.0f, 1, null), null, null, InterfaceC2414l.INSTANCE.a(), "club Cash4Points image", null, interfaceC3901q, 221232, 76);
            float f11 = 16;
            m mVarR = e3.r(companion, i.j(f11), i.j(f11), i.j(f11), 0.0f, 8, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.extra_kortig_title, interfaceC3901q, 6);
            long jG = x.g(24);
            long jG2 = x.g(30);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion3.l(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            m mVarR2 = e3.r(companion, i.j(f11), i.j(4), i.j(f11), 0.0f, 8, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.extra_kortig_content, interfaceC3901q, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), companion3.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            m mVarQ = e3.q(companion, i.j(f11), i.j(f11), i.j(f11), i.j(f11));
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.extra_kortig_hint, interfaceC3901q, 6), mVarQ, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(13), companion3.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
