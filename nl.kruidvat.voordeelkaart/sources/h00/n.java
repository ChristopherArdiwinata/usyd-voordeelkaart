package h00;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3423nc;
import kotlin.C3507t6;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3451pa;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import n2.f0;
import n2.t1;
import n5.g;
import o4.e;
import t2.e3;
import t2.x3;
import t2.y;
import v4.r1;
import vz.GandalfUIHomepage;
import x5.TextStyle;
import x5.u3;
import x5.v3;
import xz.HomeTabsConfig;
import z30.t;

/* JADX INFO: compiled from: GandalfKVHomeTabs.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0081\u0001\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2&\b\u0002\u0010\u0011\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c²\u0006\u000e\u0010\u001b\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "tabRowModifier", "La70/c;", "Lvz/a;", "gandalfUIHomepages", "", "selectedTabIndex", "Lkotlin/Function2;", "", "Ll30/j0;", "onTabSelected", "Lxz/a;", "config", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Lkotlin/Function4;", "", "tabContent", "f", "(Lo4/m;La70/c;ILz30/p;Lxz/a;JLz30/t;Lz3/q;II)V", "color", "modifier", "text", "Lx5/b4;", "textStyle", "k", "(JLo4/m;Ljava/lang/String;Lx5/b4;Lz3/q;I)V", "selectedIndex", "kv_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: compiled from: GandalfKVHomeTabs.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements t<GandalfUIHomepage, Boolean, r1, r1, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HomeTabsConfig f33415a;

        a(HomeTabsConfig homeTabsConfig) {
            this.f33415a = homeTabsConfig;
        }

        public final void a(GandalfUIHomepage gandalfPage, boolean z11, long j11, long j12, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            long j13;
            s.i(gandalfPage, "gandalfPage");
            if ((i11 & 6) == 0) {
                i12 = ((i11 & 8) == 0 ? interfaceC3901q.X(gandalfPage) : interfaceC3901q.G(gandalfPage) ? 4 : 2) | i11;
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
                C3804c0.q(1520555754, i12, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.GandalfKVHomeTabs.<anonymous> (GandalfKVHomeTabs.kt:46)");
            }
            String title = gandalfPage.getTitle();
            long textFontSize = this.f33415a.getTextFontSize();
            b6.m textFontFamily = this.f33415a.getTextFontFamily();
            if (!z11) {
                j13 = j12;
            }
            C3423nc.o(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j13, textFontSize, this.f33415a.getTextFontWeight(), null, null, textFontFamily, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), interfaceC3901q, 0, 0, 131070);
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

    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r29, final a70.c<vz.GandalfUIHomepage> r30, final int r31, final z30.p<? super java.lang.Integer, ? super java.lang.String, l30.j0> r32, final xz.HomeTabsConfig r33, final long r34, z30.t<? super vz.GandalfUIHomepage, ? super java.lang.Boolean, ? super v4.r1, ? super v4.r1, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r36, kotlin.InterfaceC3901q r37, final int r38, final int r39) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h00.n.f(o4.m, a70.c, int, z30.p, xz.a, long, z30.t, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 g(int i11, a70.c cVar, long j11, HomeTabsConfig homeTabsConfig, InterfaceC3451pa interfaceC3451pa, InterfaceC3901q interfaceC3901q, int i12) {
        InterfaceC3901q interfaceC3901q2;
        s.i(interfaceC3451pa, "<this>");
        if (C3804c0.m()) {
            C3804c0.q(1296687993, i12, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.GandalfKVHomeTabs.<anonymous> (GandalfKVHomeTabs.kt:64)");
        }
        if (i11 < 0 || i11 >= cVar.size()) {
            interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.Y(693312041);
        } else {
            interfaceC3901q.Y(696218539);
            GandalfUIHomepage gandalfUIHomepage = (GandalfUIHomepage) cVar.get(i11);
            interfaceC3901q2 = interfaceC3901q;
            k(j11, x3.i(InterfaceC3451pa.a(interfaceC3451pa, o4.m.INSTANCE, i11, false, 2, null), homeTabsConfig.getIndicatorHeight()), gandalfUIHomepage.getTitle(), new TextStyle(0L, homeTabsConfig.getTextFontSize(), homeTabsConfig.getTextFontWeight(), null, null, homeTabsConfig.getTextFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null), interfaceC3901q2, 0);
        }
        interfaceC3901q2.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public static final j0 h(a70.c cVar, final z30.p pVar, t tVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        ?? r82 = 0;
        if (interfaceC3901q2.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1593673743, i12, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.GandalfKVHomeTabs.<anonymous> (GandalfKVHomeTabs.kt:93)");
            }
            final int i13 = 0;
            for (Object obj : cVar) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    u.x();
                }
                final GandalfUIHomepage gandalfUIHomepage = (GandalfUIHomepage) obj;
                o4.m mVarE = x3.E(x3.i(o4.m.INSTANCE, l6.i.j(32)), null, r82, 3, null);
                t1 t1VarE = C3507t6.e(false, 0.0f, 0L, 7, null);
                Object objE = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = r2.l.a();
                    interfaceC3901q2.w(objE);
                }
                r2.m mVar = (r2.m) objE;
                boolean zX = interfaceC3901q2.X(pVar) | interfaceC3901q2.d(i13) | interfaceC3901q2.G(gandalfUIHomepage);
                Object objE2 = interfaceC3901q2.E();
                if (zX || objE2 == companion.a()) {
                    objE2 = new z30.a() { // from class: h00.m
                        @Override // z30.a
                        public final Object invoke() {
                            return n.i(pVar, i13, gandalfUIHomepage);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                o4.m mVarP = e3.p(f0.l(mVarE, mVar, t1VarE, false, null, null, (z30.a) objE2, 28, null), l6.i.j(8), 0.0f, 2, null);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.e(), r82);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, r82));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarP);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion2.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE2, companion2.e());
                y yVar = y.f70889a;
                tVar.j(gandalfUIHomepage, Boolean.valueOf(i13 == i11), r1.j(lz.a.c(gandalfUIHomepage.getActiveColor(), 0L, 1, null)), r1.j(lz.a.c(gandalfUIHomepage.getInactiveColor(), 0L, 1, null)), interfaceC3901q2, Integer.valueOf(GandalfUIHomepage.f82060j));
                interfaceC3901q.y();
                interfaceC3901q2 = interfaceC3901q;
                i13 = i14;
                r82 = 0;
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
    public static final j0 i(z30.p pVar, int i11, GandalfUIHomepage gandalfUIHomepage) {
        pVar.invoke(Integer.valueOf(i11), gandalfUIHomepage.getUrlLink());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(o4.m mVar, a70.c cVar, int i11, z30.p pVar, HomeTabsConfig homeTabsConfig, long j11, t tVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        f(mVar, cVar, i11, pVar, homeTabsConfig, j11, tVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v18 */
    private static final void k(final long j11, final o4.m mVar, final String str, final TextStyle textStyle, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        int i13;
        ?? r42;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1835718898);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(mVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(textStyle) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1835718898, i12, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.TextWidthIndicator (GandalfKVHomeTabs.kt:123)");
            }
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(c1.h());
            u3 u3VarA = v3.a(0, interfaceC3901qJ, 0, 1);
            boolean z11 = ((i12 & 7168) == 2048) | ((i12 & 896) == 256);
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                i13 = 1;
                r42 = 0;
                objE = l6.i.d(eVar.I1((int) (u3.b(u3VarA, str, textStyle, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize() >> 32)));
                interfaceC3901qJ.w(objE);
            } else {
                i13 = 1;
                r42 = 0;
            }
            float value = ((l6.i) objE).getValue();
            o4.m mVarH = x3.h(mVar, 0.0f, i13, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), r42);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, r42));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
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
            t2.s.b(y.f70889a.j(n2.j.d(x3.d(x3.w(o4.m.INSTANCE, value), 0.0f, 1, null), j11, null, 2, null), companion.e()), interfaceC3901qJ, 0);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h00.l
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n.l(j11, mVar, str, textStyle, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(long j11, o4.m mVar, String str, TextStyle textStyle, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        k(j11, mVar, str, textStyle, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
