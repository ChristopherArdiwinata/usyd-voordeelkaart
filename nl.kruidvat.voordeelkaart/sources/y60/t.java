package y60;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import y60.b;

/* JADX INFO: compiled from: longSaturatedMath.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\n\u001a'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"", "value", "Ly60/b;", "a", "(J)J", "valueNs", "origin", "Ly60/e;", "unit", "b", "(JJLy60/e;)J", "origin1", "origin2", "d", "value1", "value2", "c", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    private static final long a(long j11) {
        return j11 < 0 ? b.INSTANCE.d() : b.INSTANCE.b();
    }

    public static final long b(long j11, long j12, e unit) {
        kotlin.jvm.internal.s.i(unit, "unit");
        return (1 | (j12 - 1)) == Long.MAX_VALUE ? b.T(a(j12)) : c(j11, j12, unit);
    }

    private static final long c(long j11, long j12, e eVar) {
        long j13 = j11 - j12;
        if (((j13 ^ j11) & (~(j13 ^ j12))) >= 0) {
            return d.D(j13, eVar);
        }
        e eVar2 = e.MILLISECONDS;
        if (eVar.compareTo(eVar2) >= 0) {
            return b.T(a(j13));
        }
        long jB = f.b(1L, eVar2, eVar);
        long j14 = (j11 / jB) - (j12 / jB);
        long j15 = (j11 % jB) - (j12 % jB);
        b.Companion companion = b.INSTANCE;
        return b.O(d.D(j14, eVar2), d.D(j15, eVar));
    }

    public static final long d(long j11, long j12, e unit) {
        kotlin.jvm.internal.s.i(unit, "unit");
        return ((j12 - 1) | 1) == Long.MAX_VALUE ? j11 == j12 ? b.INSTANCE.e() : b.T(a(j12)) : (1 | (j11 - 1)) == Long.MAX_VALUE ? a(j11) : c(j11, j12, unit);
    }
}
