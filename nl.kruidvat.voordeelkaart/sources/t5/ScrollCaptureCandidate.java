package t5;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import l6.q;
import u5.x;

/* JADX INFO: renamed from: t5.i, reason: from toString */
/* JADX INFO: compiled from: ScrollCapture.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, d2 = {"Lt5/i;", "", "Lu5/x;", "node", "", "depth", "Ll6/q;", "viewportBoundsInWindow", "Ll5/a0;", "coordinates", "<init>", "(Lu5/x;ILl6/q;Ll5/a0;)V", "", "toString", "()Ljava/lang/String;", "a", "Lu5/x;", "c", "()Lu5/x;", "b", "I", "()I", "Ll6/q;", "d", "()Ll6/q;", "Ll5/a0;", "()Ll5/a0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class ScrollCaptureCandidate {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final x node;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int depth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final q viewportBoundsInWindow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final InterfaceC2371a0 coordinates;

    public ScrollCaptureCandidate(x xVar, int i11, q qVar, InterfaceC2371a0 interfaceC2371a0) {
        this.node = xVar;
        this.depth = i11;
        this.viewportBoundsInWindow = qVar;
        this.coordinates = interfaceC2371a0;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final InterfaceC2371a0 getCoordinates() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final x getNode() {
        return this.node;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final q getViewportBoundsInWindow() {
        return this.viewportBoundsInWindow;
    }

    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.node + ", depth=" + this.depth + ", viewportBoundsInWindow=" + this.viewportBoundsInWindow + ", coordinates=" + this.coordinates + ')';
    }
}
