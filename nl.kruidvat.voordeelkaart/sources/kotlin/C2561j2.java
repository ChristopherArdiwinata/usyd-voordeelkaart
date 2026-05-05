package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n2.h2;
import n5.z0;
import r2.m;

/* JADX INFO: renamed from: p2.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lp2/j2;", "Ln5/z0;", "Lp2/t2;", "Lp2/u2;", "state", "Lp2/y1;", "orientation", "Ln2/h2;", "overscrollEffect", "", "enabled", "reverseDirection", "Lp2/i1;", "flingBehavior", "Lr2/m;", "interactionSource", "Lp2/x;", "bringIntoViewSpec", "<init>", "(Lp2/u2;Lp2/y1;Ln2/h2;ZZLp2/i1;Lr2/m;Lp2/x;)V", "c", "()Lp2/t2;", "node", "Ll30/j0;", "g", "(Lp2/t2;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lp2/u2;", "getState", "()Lp2/u2;", "e", "Lp2/y1;", "getOrientation", "()Lp2/y1;", "f", "Ln2/h2;", "getOverscrollEffect", "()Ln2/h2;", "Z", "getEnabled", "()Z", "h", "getReverseDirection", "i", "Lp2/i1;", "getFlingBehavior", "()Lp2/i1;", "j", "Lr2/m;", "getInteractionSource", "()Lr2/m;", "k", "Lp2/x;", "getBringIntoViewSpec", "()Lp2/x;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2561j2 extends z0<C2603t2> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2607u2 state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final h2 overscrollEffect;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseDirection;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2555i1 flingBehavior;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final m interactionSource;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2616x bringIntoViewSpec;

    public C2561j2(InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, h2 h2Var, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, m mVar, InterfaceC2616x interfaceC2616x) {
        this.state = interfaceC2607u2;
        this.orientation = enumC2622y1;
        this.overscrollEffect = h2Var;
        this.enabled = z11;
        this.reverseDirection = z12;
        this.flingBehavior = interfaceC2555i1;
        this.interactionSource = mVar;
        this.bringIntoViewSpec = interfaceC2616x;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2603t2 a() {
        return new C2603t2(this.state, this.overscrollEffect, this.flingBehavior, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.bringIntoViewSpec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2561j2)) {
            return false;
        }
        C2561j2 c2561j2 = (C2561j2) other;
        return s.e(this.state, c2561j2.state) && this.orientation == c2561j2.orientation && s.e(this.overscrollEffect, c2561j2.overscrollEffect) && this.enabled == c2561j2.enabled && this.reverseDirection == c2561j2.reverseDirection && s.e(this.flingBehavior, c2561j2.flingBehavior) && s.e(this.interactionSource, c2561j2.interactionSource) && s.e(this.bringIntoViewSpec, c2561j2.bringIntoViewSpec);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C2603t2 node) {
        node.q4(this.state, this.orientation, this.overscrollEffect, this.enabled, this.reverseDirection, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
    }

    public int hashCode() {
        int iHashCode = ((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31;
        h2 h2Var = this.overscrollEffect;
        int iHashCode2 = (((((iHashCode + (h2Var != null ? h2Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.reverseDirection)) * 31;
        InterfaceC2555i1 interfaceC2555i1 = this.flingBehavior;
        int iHashCode3 = (iHashCode2 + (interfaceC2555i1 != null ? interfaceC2555i1.hashCode() : 0)) * 31;
        m mVar = this.interactionSource;
        int iHashCode4 = (iHashCode3 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        InterfaceC2616x interfaceC2616x = this.bringIntoViewSpec;
        return iHashCode4 + (interfaceC2616x != null ? interfaceC2616x.hashCode() : 0);
    }
}
