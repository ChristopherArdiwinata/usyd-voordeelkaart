package wz;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n5.g;
import t2.f0;
import t2.x3;
import vz.GandalfUIMultipleHP;
import xz.HomeTabsConfig;

/* JADX INFO: compiled from: GandalfUIHomeWrapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aï\u0001\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f2:\b\u0002\u0010\u0015\u001a4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00122,\b\u0002\u0010\u0016\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\r0\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "wrapperModifier", "tabRowModifier", "Lvz/c;", "response", "Lxz/a;", "multipleHPConfig", "", "showIndicator", "isRefreshing", "", "selectedTabIndex", "Lkotlin/Function0;", "Ll30/j0;", "onRefresh", "Lkotlin/Function2;", "", "onTabSelected", "Lkotlin/Function3;", "La70/c;", "Lvz/a;", "customTabRow", "pullToRefreshComponent", "content", "f", "(Lo4/m;Lo4/m;Lvz/c;Lxz/a;ZZILz30/a;Lz30/p;Lz30/s;Lz30/s;Lz30/p;Lz3/q;III)V", "selectedIndex", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {
    /* JADX WARN: Removed duplicated region for block: B:104:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0172 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r27, o4.m r28, final vz.GandalfUIMultipleHP r29, final xz.HomeTabsConfig r30, final boolean r31, boolean r32, final int r33, z30.a<l30.j0> r34, final z30.p<? super java.lang.Integer, ? super java.lang.String, l30.j0> r35, z30.s<? super a70.c<vz.GandalfUIHomepage>, ? super java.lang.Integer, ? super z30.p<? super java.lang.Integer, ? super java.lang.String, l30.j0>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r36, z30.s<? super java.lang.Boolean, ? super z30.a<l30.j0>, ? super z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r37, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r38, kotlin.InterfaceC3901q r39, final int r40, final int r41, final int r42) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wz.u.f(o4.m, o4.m, vz.c, xz.a, boolean, boolean, int, z30.a, z30.p, z30.s, z30.s, z30.p, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g() {
        return j0.f45804a;
    }

    private static final int h(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    private static final void i(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(o4.m mVar, a70.c cVar, z30.s sVar, final InterfaceC3834g2 interfaceC3834g2, final z30.p pVar, GandalfUIMultipleHP gandalfUIMultipleHP, o4.m mVar2, HomeTabsConfig homeTabsConfig, boolean z11, z30.p pVar2, InterfaceC3901q interfaceC3901q, int i11) {
        Integer num;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1271213175, i11, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.GandalfUIHomeWrapper.<anonymous> (GandalfUIHomeWrapper.kt:70)");
            }
            o4.m mVarF = x3.f(mVar, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (cVar.size() > 1) {
                interfaceC3901q.Y(-1803563444);
                if (sVar != null) {
                    interfaceC3901q.Y(-1803541372);
                    Integer numValueOf = Integer.valueOf(h(interfaceC3834g2));
                    boolean zX = interfaceC3901q.X(interfaceC3834g2) | interfaceC3901q.X(pVar);
                    Object objE = interfaceC3901q.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.p() { // from class: wz.s
                            @Override // z30.p
                            public final Object invoke(Object obj, Object obj2) {
                                return u.k(pVar, interfaceC3834g2, ((Integer) obj).intValue(), (String) obj2);
                            }
                        };
                        interfaceC3901q.w(objE);
                    }
                    sVar.y(cVar, numValueOf, (z30.p) objE, interfaceC3901q, 0);
                    num = 0;
                    interfaceC3901q.R();
                } else {
                    num = 0;
                    interfaceC3901q.Y(-1803221359);
                    int iH = h(interfaceC3834g2);
                    long jC = lz.a.c(gandalfUIMultipleHP.getBackgroundColor(), 0L, 1, null);
                    boolean zX2 = interfaceC3901q.X(interfaceC3834g2) | interfaceC3901q.X(pVar);
                    Object objE2 = interfaceC3901q.E();
                    if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new z30.p() { // from class: wz.t
                            @Override // z30.p
                            public final Object invoke(Object obj, Object obj2) {
                                return u.l(pVar, interfaceC3834g2, ((Integer) obj).intValue(), (String) obj2);
                            }
                        };
                        interfaceC3901q.w(objE2);
                    }
                    o.h(mVar2, cVar, iH, (z30.p) objE2, homeTabsConfig, jC, z11, null, null, interfaceC3901q, 0, 384);
                    interfaceC3901q.R();
                }
            } else {
                num = 0;
                interfaceC3901q.Y(-1806470655);
            }
            interfaceC3901q.R();
            pVar2.invoke(interfaceC3901q, num);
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
    public static final j0 k(z30.p pVar, InterfaceC3834g2 interfaceC3834g2, int i11, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        i(interfaceC3834g2, i11);
        pVar.invoke(Integer.valueOf(i11), url);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(z30.p pVar, InterfaceC3834g2 interfaceC3834g2, int i11, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        i(interfaceC3834g2, i11);
        pVar.invoke(Integer.valueOf(i11), url);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(o4.m mVar, o4.m mVar2, GandalfUIMultipleHP gandalfUIMultipleHP, HomeTabsConfig homeTabsConfig, boolean z11, boolean z12, int i11, z30.a aVar, z30.p pVar, z30.s sVar, z30.s sVar2, z30.p pVar2, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        f(mVar, mVar2, gandalfUIMultipleHP, homeTabsConfig, z11, z12, i11, aVar, pVar, sVar, sVar2, pVar2, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }
}
