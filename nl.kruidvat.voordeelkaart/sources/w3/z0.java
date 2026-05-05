package w3;

import com.adyen.threeds2.R;
import kotlin.C2588q;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2625z0;
import kotlin.Metadata;

/* JADX INFO: compiled from: DraggableAnchors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002BI\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012*\u0010\u000b\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00028\u00000\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR8\u0010\u000b\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00028\u00000\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lw3/z0;", "T", "Ln5/z0;", "Lw3/g1;", "Lp2/q;", "state", "Lkotlin/Function2;", "Ll6/s;", "Ll6/c;", "Ll30/s;", "Lp2/z0;", "anchors", "Lp2/y1;", "orientation", "<init>", "(Lp2/q;Lz30/p;Lp2/y1;)V", "c", "()Lw3/g1;", "node", "Ll30/j0;", "g", "(Lw3/g1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lp2/q;", "e", "Lz30/p;", "f", "Lp2/y1;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class z0<T> extends n5.z0<g1<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C2588q<T> state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.p<l6.s, l6.c, l30.s<InterfaceC2625z0<T>, T>> anchors;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX WARN: Multi-variable type inference failed */
    public z0(C2588q<T> c2588q, z30.p<? super l6.s, ? super l6.c, ? extends l30.s<? extends InterfaceC2625z0<T>, ? extends T>> pVar, EnumC2622y1 enumC2622y1) {
        this.state = c2588q;
        this.anchors = pVar;
        this.orientation = enumC2622y1;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g1<T> a() {
        return new g1<>(this.state, this.anchors, this.orientation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) other;
        return kotlin.jvm.internal.s.e(this.state, z0Var.state) && this.anchors == z0Var.anchors && this.orientation == z0Var.orientation;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(g1<T> node) {
        node.g3(this.state);
        node.e3(this.anchors);
        node.f3(this.orientation);
    }

    public int hashCode() {
        return (((this.state.hashCode() * 31) + this.anchors.hashCode()) * 31) + this.orientation.hashCode();
    }
}
