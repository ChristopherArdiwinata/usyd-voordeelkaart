package n3;

import com.adyen.threeds2.R;
import i6.v;
import kotlin.Metadata;
import kotlin.f4;

/* JADX INFO: compiled from: LayoutUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u001a/\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ll6/c;", "constraints", "", "softWrap", "Li6/v;", "overflow", "", "maxIntrinsicWidth", "a", "(JZIF)J", "", "c", "(JZIF)I", "maxLinesIn", "b", "(ZII)I", "d", "(I)Z", "isEllipsis", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final long a(long j11, boolean z11, int i11, float f11) {
        return l6.c.INSTANCE.b(0, c(j11, z11, i11, f11), 0, l6.c.k(j11));
    }

    public static final int b(boolean z11, int i11, int i12) {
        if (z11 || !d(i11)) {
            return f40.k.f(i12, 1);
        }
        return 1;
    }

    public static final int c(long j11, boolean z11, int i11, float f11) {
        int iL = ((z11 || d(i11)) && l6.c.h(j11)) ? l6.c.l(j11) : Integer.MAX_VALUE;
        return l6.c.n(j11) == iL ? iL : f40.k.n(f4.a(f11), l6.c.n(j11), iL);
    }

    public static final boolean d(int i11) {
        v.Companion companion = i6.v.INSTANCE;
        return i6.v.g(i11, companion.b()) || i6.v.g(i11, companion.d()) || i6.v.g(i11, companion.c());
    }
}
