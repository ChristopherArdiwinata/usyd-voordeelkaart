package kotlin;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n5.z0;

/* JADX INFO: renamed from: x2.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lx2/r;", "Ln5/z0;", "Lx2/u;", "Lx2/v;", "state", "Lx2/q;", "beyondBoundsInfo", "", "reverseLayout", "Lp2/y1;", "orientation", "<init>", "(Lx2/v;Lx2/q;ZLp2/y1;)V", "c", "()Lx2/u;", "node", "Ll30/j0;", "g", "(Lx2/u;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lx2/v;", "getState", "()Lx2/v;", "e", "Lx2/q;", "getBeyondBoundsInfo", "()Lx2/q;", "f", "Z", "getReverseLayout", "()Z", "Lp2/y1;", "getOrientation", "()Lp2/y1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3686r extends z0<C3698u> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3702v state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C3682q beyondBoundsInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    public C3686r(InterfaceC3702v interfaceC3702v, C3682q c3682q, boolean z11, EnumC2622y1 enumC2622y1) {
        this.state = interfaceC3702v;
        this.beyondBoundsInfo = c3682q;
        this.reverseLayout = z11;
        this.orientation = enumC2622y1;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C3698u a() {
        return new C3698u(this.state, this.beyondBoundsInfo, this.reverseLayout, this.orientation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C3686r)) {
            return false;
        }
        C3686r c3686r = (C3686r) other;
        return s.e(this.state, c3686r.state) && s.e(this.beyondBoundsInfo, c3686r.beyondBoundsInfo) && this.reverseLayout == c3686r.reverseLayout && this.orientation == c3686r.orientation;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C3698u node) {
        node.g3(this.state, this.beyondBoundsInfo, this.reverseLayout, this.orientation);
    }

    public int hashCode() {
        return (((((this.state.hashCode() * 31) + this.beyondBoundsInfo.hashCode()) * 31) + Boolean.hashCode(this.reverseLayout)) * 31) + this.orientation.hashCode();
    }
}
