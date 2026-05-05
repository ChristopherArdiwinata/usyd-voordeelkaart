package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.e;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lt2/r1;", "Ln5/z0;", "Lt2/s1;", "Lo4/e$b;", "horizontal", "<init>", "(Lo4/e$b;)V", "c", "()Lt2/s1;", "node", "Ll30/j0;", "g", "(Lt2/s1;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lo4/e$b;", "getHorizontal", "()Lo4/e$b;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r1 extends n5.z0<s1> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final e.b horizontal;

    public r1(e.b bVar) {
        this.horizontal = bVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s1 a() {
        return new s1(this.horizontal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        r1 r1Var = other instanceof r1 ? (r1) other : null;
        if (r1Var == null) {
            return false;
        }
        return kotlin.jvm.internal.s.e(this.horizontal, r1Var.horizontal);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(s1 node) {
        node.a3(this.horizontal);
    }

    public int hashCode() {
        return this.horizontal.hashCode();
    }
}
