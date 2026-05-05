package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0081@\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\n\u0010\rB\u0011\b\u0002\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u0088\u0001\u000e\u0092\u0001\u00020\t¨\u0006\u0014"}, d2 = {"Lt2/y2;", "", "", "mainAxisMin", "mainAxisMax", "crossAxisMin", "crossAxisMax", "a", "(IIII)J", "Ll6/c;", "c", "Lt2/l2;", "orientation", "(JLt2/l2;)J", "value", "b", "(J)J", "f", "d", "(JIIII)J", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class y2 {
    public static long a(int i11, int i12, int i13, int i14) {
        return b(l6.d.a(i11, i12, i13, i14));
    }

    public static long c(long j11, l2 l2Var) {
        l2 l2Var2 = l2.Horizontal;
        return a(l2Var == l2Var2 ? l6.c.n(j11) : l6.c.m(j11), l2Var == l2Var2 ? l6.c.l(j11) : l6.c.k(j11), l2Var == l2Var2 ? l6.c.m(j11) : l6.c.n(j11), l2Var == l2Var2 ? l6.c.k(j11) : l6.c.l(j11));
    }

    public static final long d(long j11, int i11, int i12, int i13, int i14) {
        return a(i11, i12, i13, i14);
    }

    public static /* synthetic */ long e(long j11, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = l6.c.n(j11);
        }
        int i16 = i11;
        if ((i15 & 2) != 0) {
            i12 = l6.c.l(j11);
        }
        int i17 = i12;
        if ((i15 & 4) != 0) {
            i13 = l6.c.m(j11);
        }
        int i18 = i13;
        if ((i15 & 8) != 0) {
            i14 = l6.c.k(j11);
        }
        return d(j11, i16, i17, i18, i14);
    }

    public static final long f(long j11, l2 l2Var) {
        return l2Var == l2.Horizontal ? l6.d.a(l6.c.n(j11), l6.c.l(j11), l6.c.m(j11), l6.c.k(j11)) : l6.d.a(l6.c.m(j11), l6.c.k(j11), l6.c.n(j11), l6.c.l(j11));
    }

    private static long b(long j11) {
        return j11;
    }
}
