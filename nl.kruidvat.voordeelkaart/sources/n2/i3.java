package n2;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2555i1;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC2616x;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScrollableArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f\u001ac\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lo4/m;", "Lp2/u2;", "state", "Lp2/y1;", "orientation", "", "enabled", "reverseScrolling", "Lp2/i1;", "flingBehavior", "Lr2/m;", "interactionSource", "Lp2/x;", "bringIntoViewSpec", "b", "(Lo4/m;Lp2/u2;Lp2/y1;ZZLp2/i1;Lr2/m;Lp2/x;)Lo4/m;", "Ln2/h2;", "overscrollEffect", "a", "(Lo4/m;Lp2/u2;Lp2/y1;Ln2/h2;ZZLp2/i1;Lr2/m;Lp2/x;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i3 {
    public static final o4.m a(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, h2 h2Var, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2, InterfaceC2616x interfaceC2616x) {
        return j0.a(mVar, enumC2622y1).x(new h3(interfaceC2607u2, enumC2622y1, z11, z12, interfaceC2555i1, mVar2, interfaceC2616x, false, h2Var));
    }

    public static final o4.m b(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2, InterfaceC2616x interfaceC2616x) {
        return j0.a(mVar, enumC2622y1).x(new h3(interfaceC2607u2, enumC2622y1, z11, z12, interfaceC2555i1, mVar2, interfaceC2616x, true, null));
    }

    public static /* synthetic */ o4.m c(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, h2 h2Var, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2, InterfaceC2616x interfaceC2616x, int i11, Object obj) {
        InterfaceC2616x interfaceC2616x2;
        o4.m mVar3;
        InterfaceC2607u2 interfaceC2607u22;
        EnumC2622y1 enumC2622y12;
        h2 h2Var2;
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        boolean z14 = (i11 & 16) != 0 ? false : z12;
        InterfaceC2555i1 interfaceC2555i12 = (i11 & 32) != 0 ? null : interfaceC2555i1;
        r2.m mVar4 = (i11 & 64) != 0 ? null : mVar2;
        if ((i11 & 128) != 0) {
            interfaceC2616x2 = null;
            mVar3 = mVar;
            enumC2622y12 = enumC2622y1;
            h2Var2 = h2Var;
            interfaceC2607u22 = interfaceC2607u2;
        } else {
            interfaceC2616x2 = interfaceC2616x;
            mVar3 = mVar;
            interfaceC2607u22 = interfaceC2607u2;
            enumC2622y12 = enumC2622y1;
            h2Var2 = h2Var;
        }
        return a(mVar3, interfaceC2607u22, enumC2622y12, h2Var2, z13, z14, interfaceC2555i12, mVar4, interfaceC2616x2);
    }

    public static /* synthetic */ o4.m d(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2, InterfaceC2616x interfaceC2616x, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        return b(mVar, interfaceC2607u2, enumC2622y1, z13, z12, (i11 & 16) != 0 ? null : interfaceC2555i1, (i11 & 32) != 0 ? null : mVar2, (i11 & 64) != 0 ? null : interfaceC2616x);
    }
}
