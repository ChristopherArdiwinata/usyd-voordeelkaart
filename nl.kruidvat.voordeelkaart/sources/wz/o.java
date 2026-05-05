package wz;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.C3317gb;
import kotlin.C3423nc;
import kotlin.C3525ua;
import kotlin.C3581ya;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.TabPosition;
import l30.j0;
import t2.e3;
import t2.x3;
import v4.r1;
import vz.GandalfUIHomepage;
import x5.TextStyle;
import xz.HomeTabsConfig;

/* JADX INFO: compiled from: GandalfUIHomeTabs.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¥\u0001\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u00072&\b\u0002\u0010\u0013\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017²\u0006\u000e\u0010\u0016\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "tabRowModifier", "La70/c;", "Lvz/a;", "gandalfUIHomepages", "", "selectedTabIndex", "Lkotlin/Function2;", "", "Ll30/j0;", "onTabSelected", "Lxz/a;", "config", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "showIndicator", "indicatorContent", "Lkotlin/Function4;", "tabContent", "h", "(Lo4/m;La70/c;ILz30/p;Lxz/a;JZLz30/r;Lz30/t;Lz3/q;II)V", "selectedIndex", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: compiled from: GandalfUIHomeTabs.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.t<GandalfUIHomepage, Boolean, r1, r1, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HomeTabsConfig f85016a;

        a(HomeTabsConfig homeTabsConfig) {
            this.f85016a = homeTabsConfig;
        }

        public final void a(GandalfUIHomepage gandalfPage, boolean z11, long j11, long j12, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            long j13;
            kotlin.jvm.internal.s.i(gandalfPage, "gandalfPage");
            if ((i11 & 6) == 0) {
                i12 = (interfaceC3901q.X(gandalfPage) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= interfaceC3901q.b(z11) ? 32 : 16;
            }
            if ((i11 & 384) == 0) {
                j13 = j11;
                i12 |= interfaceC3901q.e(j13) ? 256 : 128;
            } else {
                j13 = j11;
            }
            if ((i11 & 3072) == 0) {
                i12 |= interfaceC3901q.e(j12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
            }
            if (!interfaceC3901q.q((i12 & 9363) != 9362, i12 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1115571347, i12, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.GandalfUIHomeTabs.<anonymous> (GandalfUIHomeTabs.kt:45)");
            }
            String title = gandalfPage.getTitle();
            long textFontSize = this.f85016a.getTextFontSize();
            b6.m textFontFamily = this.f85016a.getTextFontFamily();
            if (!z11) {
                j13 = j12;
            }
            C3423nc.o(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j13, textFontSize, this.f85016a.getTextFontWeight(), null, null, textFontFamily, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.t
        public /* bridge */ /* synthetic */ j0 j(GandalfUIHomepage gandalfUIHomepage, Boolean bool, r1 r1Var, r1 r1Var2, InterfaceC3901q interfaceC3901q, Integer num) {
            a(gandalfUIHomepage, bool.booleanValue(), r1Var.getValue(), r1Var2.getValue(), interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(o4.m r20, final a70.c<vz.GandalfUIHomepage> r21, final int r22, final z30.p<? super java.lang.Integer, ? super java.lang.String, l30.j0> r23, final xz.HomeTabsConfig r24, final long r25, final boolean r27, z30.r<? super v4.r1, ? super o4.m, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r28, z30.t<? super vz.GandalfUIHomepage, ? super java.lang.Boolean, ? super v4.r1, ? super v4.r1, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wz.o.h(o4.m, a70.c, int, z30.p, xz.a, long, boolean, z30.r, z30.t, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(final HomeTabsConfig homeTabsConfig, o4.m mVar, long j11, boolean z11, final int i11, final long j12, final z30.r rVar, final z30.p content, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        z30.q<List<TabPosition>, InterfaceC3901q, Integer, j0> qVarC;
        kotlin.jvm.internal.s.i(content, "content");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.G(content) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1584652027, i13, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.GandalfUIHomeTabs.<anonymous> (GandalfUIHomeTabs.kt:64)");
            }
            float horizontalPadding = homeTabsConfig.getHorizontalPadding();
            o4.m mVarR = e3.r(n2.j.d(x3.h(mVar, 0.0f, 1, null), j11, null, 2, null), 0.0f, homeTabsConfig.getTopPadding(), 0.0f, homeTabsConfig.getBottomPadding(), 5, null);
            if (z11) {
                interfaceC3901q.Y(1912534534);
                qVarC = h4.m.e(-1598390438, true, new z30.q() { // from class: wz.m
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return o.j(rVar, j12, i11, homeTabsConfig, (List) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q, 54);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1912902163);
                interfaceC3901q.R();
                qVarC = c.f84973a.c();
            }
            C3317gb.g(i11, mVarR, j11, j12, horizontalPadding, qVarC, c.f84973a.d(), h4.m.e(-1828116955, true, new z30.p() { // from class: wz.n
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return o.k(content, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 14155776, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(z30.r rVar, long j11, int i11, HomeTabsConfig homeTabsConfig, List tabPositions, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(tabPositions, "tabPositions");
        if (C3804c0.m()) {
            C3804c0.q(-1598390438, i12, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.GandalfUIHomeTabs.<anonymous>.<anonymous> (GandalfUIHomeTabs.kt:76)");
        }
        rVar.f(r1.j(j11), x3.i(C3581ya.f79765a.j(o4.m.INSTANCE, (TabPosition) tabPositions.get(i11)), homeTabsConfig.getIndicatorHeight()), interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(z30.p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1828116955, i11, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.GandalfUIHomeTabs.<anonymous>.<anonymous> (GandalfUIHomeTabs.kt:87)");
            }
            pVar.invoke(interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(a70.c cVar, final int i11, final z30.p pVar, final z30.t tVar, InterfaceC3901q interfaceC3901q, int i12) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        boolean z11 = true;
        if (interfaceC3901q2.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-156349793, i12, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.GandalfUIHomeTabs.<anonymous> (GandalfUIHomeTabs.kt:92)");
            }
            final int i13 = 0;
            for (Object obj : cVar) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    kotlin.collections.u.x();
                }
                final GandalfUIHomepage gandalfUIHomepage = (GandalfUIHomepage) obj;
                boolean z12 = i13 == i11 ? z11 : false;
                boolean zX = interfaceC3901q2.X(pVar) | interfaceC3901q2.d(i13) | interfaceC3901q2.X(gandalfUIHomepage);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: wz.k
                        @Override // z30.a
                        public final Object invoke() {
                            return o.m(pVar, i13, gandalfUIHomepage);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3525ua.f(z12, (z30.a) objE, null, false, h4.m.e(562559347, z11, new z30.p() { // from class: wz.l
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return o.n(tVar, gandalfUIHomepage, i13, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q2, 54), null, 0L, 0L, null, interfaceC3901q2, 24576, 492);
                interfaceC3901q2 = interfaceC3901q;
                i13 = i14;
                z11 = z11;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(z30.p pVar, int i11, GandalfUIHomepage gandalfUIHomepage) {
        pVar.invoke(Integer.valueOf(i11), gandalfUIHomepage.getUrlLink());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(z30.t tVar, GandalfUIHomepage gandalfUIHomepage, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        if (interfaceC3901q.q((i13 & 3) != 2, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(562559347, i13, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.GandalfUIHomeTabs.<anonymous>.<anonymous>.<anonymous> (GandalfUIHomeTabs.kt:97)");
            }
            tVar.j(gandalfUIHomepage, Boolean.valueOf(i11 == i12), r1.j(lz.a.c(gandalfUIHomepage.getActiveColor(), 0L, 1, null)), r1.j(lz.a.c(gandalfUIHomepage.getInactiveColor(), 0L, 1, null)), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(o4.m mVar, a70.c cVar, int i11, z30.p pVar, HomeTabsConfig homeTabsConfig, long j11, boolean z11, z30.r rVar, z30.t tVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        h(mVar, cVar, i11, pVar, homeTabsConfig, j11, z11, rVar, tVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }
}
