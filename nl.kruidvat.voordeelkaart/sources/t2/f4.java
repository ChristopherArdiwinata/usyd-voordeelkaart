package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001c"}, d2 = {"Lt2/f4;", "Lt2/o4;", "first", "second", "<init>", "(Lt2/o4;Lt2/o4;)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "", "a", "(Ll6/e;Ll6/u;)I", "d", "(Ll6/e;)I", "c", "b", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "Lt2/o4;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f4 implements o4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o4 first;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o4 second;

    public f4(o4 o4Var, o4 o4Var2) {
        this.first = o4Var;
        this.second = o4Var2;
    }

    @Override // t2.o4
    public int a(l6.e density, l6.u layoutDirection) {
        return Math.max(this.first.a(density, layoutDirection), this.second.a(density, layoutDirection));
    }

    @Override // t2.o4
    public int b(l6.e density) {
        return Math.max(this.first.b(density), this.second.b(density));
    }

    @Override // t2.o4
    public int c(l6.e density, l6.u layoutDirection) {
        return Math.max(this.first.c(density, layoutDirection), this.second.c(density, layoutDirection));
    }

    @Override // t2.o4
    public int d(l6.e density) {
        return Math.max(this.first.d(density), this.second.d(density));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) other;
        return kotlin.jvm.internal.s.e(f4Var.first, this.first) && kotlin.jvm.internal.s.e(f4Var.second, this.second);
    }

    public int hashCode() {
        return this.first.hashCode() + (this.second.hashCode() * 31);
    }

    public String toString() {
        return '(' + this.first + " ∪ " + this.second + ')';
    }
}
