package l6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextUnit.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u001e\u0010\u001a\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017\"\u001e\u0010\u001a\u001a\u00020\u0004*\u00020\u001b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d\"\u001e\u0010\u001a\u001a\u00020\u0004*\u00020\u001f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\"\u001a\u0004\b \u0010!\"\u001e\u0010%\u001a\u00020\u0004*\u00020\u001f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010!¨\u0006&"}, d2 = {"", "value", "Ll6/y;", "type", "Ll6/w;", "a", "(FJ)J", "", "unitType", "v", "i", "(JF)J", "Ll30/j0;", "b", "(J)V", "c", "(JJ)V", "start", "stop", "fraction", "h", "(JJF)J", "f", "(F)J", "getSp$annotations", "(F)V", "sp", "", "e", "(D)J", "(D)V", "", "g", "(I)J", "(I)V", "d", "getEm$annotations", "em", "ui-unit"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    public static final long a(float f11, long j11) {
        return i(j11, f11);
    }

    public static final void b(long j11) {
        if (w.f(j11) == 0) {
            n.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final void c(long j11, long j12) {
        if (!((w.f(j11) == 0 || w.f(j12) == 0) ? false : true)) {
            n.a("Cannot perform operation for Unspecified type.");
        }
        if (y.g(w.g(j11), w.g(j12))) {
            return;
        }
        n.a("Cannot perform operation for " + ((Object) y.i(w.g(j11))) + " and " + ((Object) y.i(w.g(j12))));
    }

    public static final long d(int i11) {
        return i(8589934592L, i11);
    }

    public static final long e(double d11) {
        return i(4294967296L, (float) d11);
    }

    public static final long f(float f11) {
        return i(4294967296L, f11);
    }

    public static final long g(int i11) {
        return i(4294967296L, i11);
    }

    public static final long h(long j11, long j12, float f11) {
        c(j11, j12);
        return i(w.f(j11), n6.c.b(w.h(j11), w.h(j12), f11));
    }

    public static final long i(long j11, float f11) {
        return w.c(j11 | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
    }
}
