package v4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.r1;

/* JADX INFO: compiled from: AndroidColor.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lv4/r1;", "", "b", "(J)J", "Lv4/r1$a;", "colorLong", "a", "(Lv4/r1$a;J)J", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {
    public static final long a(r1.Companion companion, long j11) {
        long j12 = 63 & j11;
        if (j12 >= 16) {
            j11 = (j11 & (-64)) | (j12 + 1);
        }
        return r1.k(l30.e0.b(j11));
    }

    public static final long b(long j11) {
        long j12 = 63 & j11;
        return Long.compare(l30.e0.b(j12) ^ Long.MIN_VALUE, 16 ^ Long.MIN_VALUE) < 0 ? j11 : l30.e0.b(l30.e0.b(j11 & l30.e0.b(-64L)) | l30.e0.b(l30.e0.b(j12) - 1));
    }
}
