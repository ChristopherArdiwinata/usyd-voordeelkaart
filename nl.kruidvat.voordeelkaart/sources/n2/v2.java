package n2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2555i1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: Scroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\r\u001aQ\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"", "initial", "Ln2/g3;", "d", "(ILz3/q;II)Ln2/g3;", "Lo4/m;", "state", "", "enabled", "Lp2/i1;", "flingBehavior", "reverseScrolling", "h", "(Lo4/m;Ln2/g3;ZLp2/i1;Z)Lo4/m;", "b", "isScrollable", "isVertical", "useLocalOverscrollFactory", "Ln2/h2;", "overscrollEffect", "f", "(Lo4/m;Ln2/g3;ZLp2/i1;ZZZLn2/h2;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v2 {
    public static final o4.m b(o4.m mVar, g3 g3Var, boolean z11, InterfaceC2555i1 interfaceC2555i1, boolean z12) {
        return g(mVar, g3Var, z12, interfaceC2555i1, z11, false, true, null, 64, null);
    }

    public static /* synthetic */ o4.m c(o4.m mVar, g3 g3Var, boolean z11, InterfaceC2555i1 interfaceC2555i1, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            interfaceC2555i1 = null;
        }
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        return b(mVar, g3Var, z11, interfaceC2555i1, z12);
    }

    public static final g3 d(final int i11, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        boolean z11 = true;
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if (C3804c0.m()) {
            C3804c0.q(-1464256199, i12, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:70)");
        }
        Object[] objArr = new Object[0];
        k4.v<g3, ?> vVarA = g3.INSTANCE.a();
        if ((((i12 & 14) ^ 6) <= 4 || !interfaceC3901q.d(i11)) && (i12 & 6) != 4) {
            z11 = false;
        }
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: n2.u2
                @Override // z30.a
                public final Object invoke() {
                    return v2.e(i11);
                }
            };
            interfaceC3901q.w(objE);
        }
        g3 g3Var = (g3) k4.d.e(objArr, vVarA, (z30.a) objE, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return g3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g3 e(int i11) {
        return new g3(i11);
    }

    private static final o4.m f(o4.m mVar, g3 g3Var, boolean z11, InterfaceC2555i1 interfaceC2555i1, boolean z12, boolean z13, boolean z14, h2 h2Var) {
        EnumC2622y1 enumC2622y1 = z13 ? EnumC2622y1.Vertical : EnumC2622y1.Horizontal;
        return (z14 ? i3.d(mVar, g3Var, enumC2622y1, z12, z11, interfaceC2555i1, g3Var.getInternalInteractionSource(), null, 64, null) : i3.c(mVar, g3Var, enumC2622y1, h2Var, z12, z11, interfaceC2555i1, g3Var.getInternalInteractionSource(), null, 128, null)).x(new l3(g3Var, z11, z13));
    }

    static /* synthetic */ o4.m g(o4.m mVar, g3 g3Var, boolean z11, InterfaceC2555i1 interfaceC2555i1, boolean z12, boolean z13, boolean z14, h2 h2Var, int i11, Object obj) {
        return f(mVar, g3Var, z11, interfaceC2555i1, z12, z13, z14, (i11 & 64) != 0 ? null : h2Var);
    }

    public static final o4.m h(o4.m mVar, g3 g3Var, boolean z11, InterfaceC2555i1 interfaceC2555i1, boolean z12) {
        return g(mVar, g3Var, z12, interfaceC2555i1, z11, true, true, null, 64, null);
    }

    public static /* synthetic */ o4.m i(o4.m mVar, g3 g3Var, boolean z11, InterfaceC2555i1 interfaceC2555i1, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            interfaceC2555i1 = null;
        }
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        return h(mVar, g3Var, z11, interfaceC2555i1, z12);
    }
}
