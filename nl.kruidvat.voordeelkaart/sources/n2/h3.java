package n2;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2555i1;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC2616x;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScrollableArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010'R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Ln2/h3;", "Ln5/z0;", "Ln2/k3;", "Lp2/u2;", "state", "Lp2/y1;", "orientation", "", "enabled", "reverseScrolling", "Lp2/i1;", "flingBehavior", "Lr2/m;", "interactionSource", "Lp2/x;", "bringIntoViewSpec", "useLocalOverscrollFactory", "Ln2/h2;", "overscrollEffect", "<init>", "(Lp2/u2;Lp2/y1;ZZLp2/i1;Lr2/m;Lp2/x;ZLn2/h2;)V", "c", "()Ln2/k3;", "node", "Ll30/j0;", "g", "(Ln2/k3;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lp2/u2;", "e", "Lp2/y1;", "f", "Z", "h", "Lp2/i1;", "i", "Lr2/m;", "j", "Lp2/x;", "k", "l", "Ln2/h2;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class h3 extends n5.z0<k3> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2607u2 state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseScrolling;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2555i1 flingBehavior;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final r2.m interactionSource;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2616x bringIntoViewSpec;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean useLocalOverscrollFactory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final h2 overscrollEffect;

    public h3(InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar, InterfaceC2616x interfaceC2616x, boolean z13, h2 h2Var) {
        this.state = interfaceC2607u2;
        this.orientation = enumC2622y1;
        this.enabled = z11;
        this.reverseScrolling = z12;
        this.flingBehavior = interfaceC2555i1;
        this.interactionSource = mVar;
        this.bringIntoViewSpec = interfaceC2616x;
        this.useLocalOverscrollFactory = z13;
        this.overscrollEffect = h2Var;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public k3 a() {
        return new k3(this.state, this.orientation, this.enabled, this.reverseScrolling, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec, this.useLocalOverscrollFactory, this.overscrollEffect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || h3.class != other.getClass()) {
            return false;
        }
        h3 h3Var = (h3) other;
        return kotlin.jvm.internal.s.e(this.state, h3Var.state) && this.orientation == h3Var.orientation && this.enabled == h3Var.enabled && this.reverseScrolling == h3Var.reverseScrolling && kotlin.jvm.internal.s.e(this.flingBehavior, h3Var.flingBehavior) && kotlin.jvm.internal.s.e(this.interactionSource, h3Var.interactionSource) && kotlin.jvm.internal.s.e(this.bringIntoViewSpec, h3Var.bringIntoViewSpec) && this.useLocalOverscrollFactory == h3Var.useLocalOverscrollFactory && kotlin.jvm.internal.s.e(this.overscrollEffect, h3Var.overscrollEffect);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(k3 node) {
        node.k3(this.state, this.orientation, this.useLocalOverscrollFactory, this.overscrollEffect, this.enabled, this.reverseScrolling, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
    }

    public int hashCode() {
        int iHashCode = ((((((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.reverseScrolling)) * 31;
        InterfaceC2555i1 interfaceC2555i1 = this.flingBehavior;
        int iHashCode2 = (iHashCode + (interfaceC2555i1 != null ? interfaceC2555i1.hashCode() : 0)) * 31;
        r2.m mVar = this.interactionSource;
        int iHashCode3 = (iHashCode2 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        InterfaceC2616x interfaceC2616x = this.bringIntoViewSpec;
        int iHashCode4 = (((iHashCode3 + (interfaceC2616x != null ? interfaceC2616x.hashCode() : 0)) * 31) + Boolean.hashCode(this.useLocalOverscrollFactory)) * 31;
        h2 h2Var = this.overscrollEffect;
        return iHashCode4 + (h2Var != null ? h2Var.hashCode() : 0);
    }
}
