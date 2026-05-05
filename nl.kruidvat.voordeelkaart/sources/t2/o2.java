package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010\u0018¨\u0006!"}, d2 = {"Lt2/o2;", "Lt2/o4;", "insets", "Lt2/y4;", "sides", "<init>", "(Lt2/o4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "", "a", "(Ll6/e;Ll6/u;)I", "d", "(Ll6/e;)I", "c", "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lt2/o4;", "getInsets", "()Lt2/o4;", "I", "getSides-JoeWqyM", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class o2 implements o4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o4 insets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int sides;

    public /* synthetic */ o2(o4 o4Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(o4Var, i11);
    }

    @Override // t2.o4
    public int a(l6.e density, l6.u layoutDirection) {
        if (y4.j(this.sides, layoutDirection == l6.u.Ltr ? y4.INSTANCE.a() : y4.INSTANCE.b())) {
            return this.insets.a(density, layoutDirection);
        }
        return 0;
    }

    @Override // t2.o4
    public int b(l6.e density) {
        if (y4.j(this.sides, y4.INSTANCE.e())) {
            return this.insets.b(density);
        }
        return 0;
    }

    @Override // t2.o4
    public int c(l6.e density, l6.u layoutDirection) {
        if (y4.j(this.sides, layoutDirection == l6.u.Ltr ? y4.INSTANCE.c() : y4.INSTANCE.d())) {
            return this.insets.c(density, layoutDirection);
        }
        return 0;
    }

    @Override // t2.o4
    public int d(l6.e density) {
        if (y4.j(this.sides, y4.INSTANCE.g())) {
            return this.insets.d(density);
        }
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) other;
        return kotlin.jvm.internal.s.e(this.insets, o2Var.insets) && y4.i(this.sides, o2Var.sides);
    }

    public int hashCode() {
        return (this.insets.hashCode() * 31) + y4.k(this.sides);
    }

    public String toString() {
        return '(' + this.insets + " only " + ((Object) y4.m(this.sides)) + ')';
    }

    private o2(o4 o4Var, int i11) {
        this.insets = o4Var;
        this.sides = i11;
    }
}
