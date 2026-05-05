package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.m;
import z30.a;
import z30.l;
import z30.r;

/* JADX INFO: compiled from: KVTooltipScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aU\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022$\u0010\b\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function1;", "Ltb0/kh;", "Ll30/j0;", "onDismiss", "Lkotlin/Function2;", "Lt2/x;", "content", "h", "(Lo4/m;Lz30/l;Lz30/r;Lz3/q;II)V", "tooltip", "", "showTooltip", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class gh {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(o4.m r34, z30.l<? super kotlin.Tooltip, l30.j0> r35, final z30.r<? super t2.x, ? super z30.l<? super kotlin.Tooltip, l30.j0>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r36, kotlin.InterfaceC3901q r37, final int r38, final int r39) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.gh.h(o4.m, z30.l, z30.r, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(Tooltip it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    private static final Tooltip j(InterfaceC3848i2<Tooltip> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void k(InterfaceC3848i2<Tooltip> interfaceC3848i2, Tooltip tooltip) {
        interfaceC3848i2.setValue(tooltip);
    }

    private static final boolean l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void m(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Tooltip it) {
        s.i(it, "it");
        k(interfaceC3848i2, it);
        m(interfaceC3848i22, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(l lVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        Tooltip tooltipJ = j(interfaceC3848i2);
        if (tooltipJ != null) {
            lVar.invoke(tooltipJ);
        }
        k(interfaceC3848i2, null);
        m(interfaceC3848i22, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(Tooltip tooltip, m modifier, final a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(856043870, i12, -1, "nl.kruidvat.customer.app.ui.common.KVTooltipScreen.<anonymous>.<anonymous>.<anonymous> (KVTooltipScreen.kt:52)");
            }
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: tb0.fh
                    @Override // z30.a
                    public final Object invoke() {
                        return gh.r(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            yg.d(tooltip, modifier, (a) objE, interfaceC3901q, (i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(m mVar, l lVar, r rVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, lVar, rVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
