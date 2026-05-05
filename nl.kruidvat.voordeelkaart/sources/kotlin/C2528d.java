package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import n2.h2;
import n5.z0;
import r2.m;

/* JADX INFO: renamed from: p2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B[\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\r\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lp2/d;", "T", "Ln5/z0;", "Lp2/m;", "Lp2/q;", "state", "Lp2/y1;", "orientation", "", "enabled", "reverseDirection", "Lr2/m;", "interactionSource", "startDragImmediately", "Ln2/h2;", "overscrollEffect", "Lp2/i1;", "flingBehavior", "<init>", "(Lp2/q;Lp2/y1;ZLjava/lang/Boolean;Lr2/m;Ljava/lang/Boolean;Ln2/h2;Lp2/i1;)V", "c", "()Lp2/m;", "node", "Ll30/j0;", "g", "(Lp2/m;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lp2/q;", "e", "Lp2/y1;", "f", "Z", "Ljava/lang/Boolean;", "h", "Lr2/m;", "i", "j", "Ln2/h2;", "k", "Lp2/i1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2528d<T> extends z0<C2572m<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C2588q<T> state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Boolean reverseDirection;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final m interactionSource;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Boolean startDragImmediately;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final h2 overscrollEffect;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2555i1 flingBehavior;

    public C2528d(C2588q<T> c2588q, EnumC2622y1 enumC2622y1, boolean z11, Boolean bool, m mVar, Boolean bool2, h2 h2Var, InterfaceC2555i1 interfaceC2555i1) {
        this.state = c2588q;
        this.orientation = enumC2622y1;
        this.enabled = z11;
        this.reverseDirection = bool;
        this.interactionSource = mVar;
        this.startDragImmediately = bool2;
        this.overscrollEffect = h2Var;
        this.flingBehavior = interfaceC2555i1;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2572m<T> a() {
        return new C2572m<>(this.state, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.overscrollEffect, this.startDragImmediately, this.flingBehavior);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2528d)) {
            return false;
        }
        C2528d c2528d = (C2528d) other;
        return s.e(this.state, c2528d.state) && this.orientation == c2528d.orientation && this.enabled == c2528d.enabled && s.e(this.reverseDirection, c2528d.reverseDirection) && s.e(this.interactionSource, c2528d.interactionSource) && s.e(this.startDragImmediately, c2528d.startDragImmediately) && s.e(this.overscrollEffect, c2528d.overscrollEffect) && s.e(this.flingBehavior, c2528d.flingBehavior);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C2572m<T> node) {
        node.u4(this.state, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.overscrollEffect, this.startDragImmediately, this.flingBehavior);
    }

    public int hashCode() {
        int iHashCode = ((((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        Boolean bool = this.reverseDirection;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        m mVar = this.interactionSource;
        int iHashCode3 = (iHashCode2 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        Boolean bool2 = this.startDragImmediately;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        h2 h2Var = this.overscrollEffect;
        int iHashCode5 = (iHashCode4 + (h2Var != null ? h2Var.hashCode() : 0)) * 31;
        InterfaceC2555i1 interfaceC2555i1 = this.flingBehavior;
        return iHashCode5 + (interfaceC2555i1 != null ? interfaceC2555i1.hashCode() : 0);
    }

    public /* synthetic */ C2528d(C2588q c2588q, EnumC2622y1 enumC2622y1, boolean z11, Boolean bool, m mVar, Boolean bool2, h2 h2Var, InterfaceC2555i1 interfaceC2555i1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2588q, enumC2622y1, z11, bool, mVar, (i11 & 32) != 0 ? null : bool2, h2Var, (i11 & 128) != 0 ? null : interfaceC2555i1);
    }
}
