package h00;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import vz.GandalfUIHomepage;
import vz.GandalfUIMultipleHP;

/* JADX INFO: compiled from: GandalfKVHomeWrapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u007f\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo4/m;", "wrapperModifier", "tabRowModifier", "Lvz/c;", "response", "", "showIndicator", "isRefreshing", "", "selectedTabIndex", "Lkotlin/Function0;", "Ll30/j0;", "onRefresh", "Lkotlin/Function2;", "", "onTabSelected", "content", "d", "(Lo4/m;Lo4/m;Lvz/c;ZZILz30/a;Lz30/p;Lz30/p;Lz3/q;II)V", "kv_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    /* JADX WARN: Removed duplicated region for block: B:118:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(o4.m r20, o4.m r21, final vz.GandalfUIMultipleHP r22, final boolean r23, boolean r24, int r25, z30.a<l30.j0> r26, final z30.p<? super java.lang.Integer, ? super java.lang.String, l30.j0> r27, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r28, kotlin.InterfaceC3901q r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h00.r.d(o4.m, o4.m, vz.c, boolean, boolean, int, z30.a, z30.p, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(o4.m mVar, GandalfUIMultipleHP gandalfUIMultipleHP, a70.c pages, int i11, z30.p onTabSelected, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        s.i(pages, "pages");
        s.i(onTabSelected, "onTabSelected");
        if ((i12 & 6) == 0) {
            i13 = ((i12 & 8) == 0 ? interfaceC3901q.X(pages) : interfaceC3901q.G(pages) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901q.d(i11) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901q.G(onTabSelected) ? 256 : 128;
        }
        if (interfaceC3901q.q((i13 & 1171) != 1170, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(62667129, i13, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.GandalfKVHomeWrapper.<anonymous> (GandalfKVHomeWrapper.kt:33)");
            }
            int i14 = i13 << 3;
            n.f(mVar, pages, i11, onTabSelected, h.a(g.f33389a, interfaceC3901q, 6), lz.a.c(gandalfUIMultipleHP.getBackgroundColor(), 0L, 1, null), null, interfaceC3901q, (GandalfUIHomepage.f82060j << 3) | (i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i14 & 896) | (i14 & 7168), 64);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(o4.m mVar, o4.m mVar2, GandalfUIMultipleHP gandalfUIMultipleHP, boolean z11, boolean z12, int i11, z30.a aVar, z30.p pVar, z30.p pVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        d(mVar, mVar2, gandalfUIMultipleHP, z11, z12, i11, aVar, pVar, pVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }
}
