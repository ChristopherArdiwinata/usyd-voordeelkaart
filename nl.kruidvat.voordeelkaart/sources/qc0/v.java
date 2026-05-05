package qc0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import i6.j;
import kotlin.C3007e2;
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
import kotlin.qf;
import l30.j0;
import l6.x;
import n2.k1;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.core.KVApp;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.i0;
import t2.j;
import t2.x3;
import t2.y;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: RegularSeasonMaintenanceScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a;\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onRetry", "Lkotlin/Function1;", "", "onOpenUrl", "d", "(Lo4/m;Lz30/a;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {
    public static final void d(o4.m mVar, final z30.a<j0> onRetry, final z30.l<? super String, j0> onOpenUrl, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onRetry, "onRetry");
        kotlin.jvm.internal.s.i(onOpenUrl, "onOpenUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1511545034);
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
            i13 |= interfaceC3901qJ.G(onRetry) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenUrl) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1511545034, i13, -1, "nl.kruidvat.customer.app.ui.maintenance.RegularSeasonMaintenanceScreen (RegularSeasonMaintenanceScreen.kt:50)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(mVar4, i.f62715a.c(), null, null, null, 0, 0L, 0L, null, h4.m.e(-884349159, true, new z30.q() { // from class: qc0.s
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return v.e(onRetry, onOpenUrl, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (i13 & 14) | 805306416, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: qc0.t
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v.g(mVar3, onRetry, onOpenUrl, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(z30.a aVar, final z30.l lVar, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-884349159, i12, -1, "nl.kruidvat.customer.app.ui.maintenance.RegularSeasonMaintenanceScreen.<anonymous> (RegularSeasonMaintenanceScreen.kt:67)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarL = e3.l(n2.j.d(x3.f(companion, 0.0f, 1, null), ce0.a.Q(), null, 2, null), it);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarL);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            e.b bVarG = companion2.g();
            o4.m mVarI = v2.i(i0.e(j0Var, x3.h(companion, 0.0f, 1, null), 1.0f, false, 2, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), bVarG, interfaceC3901q, 48);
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901q, companion);
            z30.a<n5.g> aVarB3 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB3);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            y yVar = y.f70889a;
            z4.c cVarC = s5.d.c(2131165786, interfaceC3901q, 6);
            InterfaceC2414l.Companion companion4 = InterfaceC2414l.INSTANCE;
            InterfaceC2414l interfaceC2414lA = companion4.a();
            int i13 = z4.c.f91912g;
            k1.c(cVarC, null, null, null, interfaceC2414lA, 0.0f, null, interfaceC3901q, i13 | 24624, 108);
            k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.logo_kruidvat_40, interfaceC3901q, 6), null, yVar.j(companion, companion2.b()), null, null, 0.0f, null, interfaceC3901q, i13 | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901q.y();
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.maintenance_title_regular_season, interfaceC3901q, 6);
            long jG = x.g(30);
            long jG2 = x.g(38);
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(700);
            r1.Companion companion5 = r1.INSTANCE;
            long jI = companion5.i();
            j.Companion companion6 = i6.j.INSTANCE;
            TextStyle textStyle = new TextStyle(jI, jG, fontWeight, null, null, mVarB, null, x.e(0.3d), null, null, null, 0L, null, null, null, companion6.a(), 0, jG2, null, null, null, 0, 0, null, 16613208, null);
            float f11 = 16;
            float f12 = 8;
            C3423nc.o(strB, e3.r(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(f12), 5, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.maintenance_subtitle_regular_season, interfaceC3901q, 6);
            long jG3 = x.g(20);
            long jG4 = x.g(26);
            C3423nc.o(strB2, e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(companion5.i(), jG3, new FontWeight(700), null, null, ce0.c.b(), null, x.e(0.2d), null, null, null, 0L, null, null, null, companion6.a(), 0, jG4, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q, 48, 0, 131068);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.maintenance_action_black_friday, interfaceC3901q, 6), new TextStyle(ce0.a.s(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.o(companion, l6.i.j(f11), l6.i.j(32)), ce0.a.Y(), 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q, 3456, 0, 0, 8388592);
            interfaceC3901q.y();
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion2.o(), false);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q, companion);
            z30.a<n5.g> aVarB4 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB4);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0I2, companion3.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion3.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion3.c());
            C3970z5.g(interfaceC3901qC4, companion3.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion3.e());
            k1.c(s5.d.c(2131165785, interfaceC3901q, 6), null, null, null, companion4.a(), 0.0f, null, interfaceC3901q, i13 | 24624, 108);
            j.f fVarR = jVar.r(l6.i.j(f12));
            o4.m mVarN = e3.n(n2.j.d(yVar.j(x3.h(companion, 0.0f, 1, null), companion2.b()), ce0.a.c(), null, 2, null), l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A3 = f0.a(fVarR, companion2.k(), interfaceC3901q, 6);
            int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q.t();
            o4.m mVarE5 = o4.k.e(interfaceC3901q, mVarN);
            z30.a<n5.g> aVarB5 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB5);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC5, interfaceC2455v0A3, companion3.d());
            C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion3.f());
            C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion3.c());
            C3970z5.g(interfaceC3901qC5, companion3.a());
            C3970z5.i(interfaceC3901qC5, mVarE5, companion3.e());
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.maintenance_tip_regular_season, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(20), new FontWeight(700), null, null, ce0.c.b(), null, x.e(0.2d), null, null, null, 0L, null, null, null, 0, 0, x.g(26), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 0, 131070);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.maintenance_tip_message_regular_season, interfaceC3901q, 6);
            TextStyle textStyle2 = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16645976, null);
            boolean zX = interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: qc0.u
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return v.f(lVar, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            qf.e(strB3, textStyle2, null, (z30.l) objE, interfaceC3901q, 0, 4);
            interfaceC3901q.y();
            interfaceC3901q.y();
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
    public static final j0 f(z30.l lVar, String it) {
        String strU;
        kotlin.jvm.internal.s.i(it, "it");
        String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.MaintenanceURL);
        if (strD != null && (strU = nl.kruidvat.customer.app.core.c.INSTANCE.u(strD)) != null) {
            lVar.invoke(strU);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(o4.m mVar, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
