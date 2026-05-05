package l4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotId.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\u0000*\u00060\u0002j\u0002`\u00032\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\f\u001a\u00060\u0002j\u0002`\u0003*\u00060\u0002j\u0002`\u00032\u0006\u0010\u000b\u001a\u00020\u00002\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0000¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003*\u00060\u0002j\u0002`\u00032\u0006\u0010\u000b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00060\u0006j\u0002`\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011*\n\u0010\u0012\"\u00020\u00062\u00020\u0006*\n\u0010\u0013\"\u00020\u00022\u00020\u0002¨\u0006\u0014"}, d2 = {"", "capacity", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "b", "(I)[J", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "id", "a", "([JJ)I", "index", "d", "([JIJ)[J", "e", "([JI)[J", "c", "(I)J", "SnapshotId", "SnapshotIdArray", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final int a(long[] jArr, long j11) {
        int length = jArr.length - 1;
        int i11 = 0;
        while (i11 <= length) {
            int i12 = (i11 + length) >>> 1;
            long j12 = jArr[i12];
            if (j11 > j12) {
                i11 = i12 + 1;
            } else {
                if (j11 >= j12) {
                    return i12;
                }
                length = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final long[] b(int i11) {
        return new long[i11];
    }

    public static final long c(int i11) {
        return i11;
    }

    public static final long[] d(long[] jArr, int i11, long j11) {
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        kotlin.collections.n.m(jArr, jArr2, 0, 0, i11);
        kotlin.collections.n.m(jArr, jArr2, i11 + 1, i11, length);
        jArr2[i11] = j11;
        return jArr2;
    }

    public static final long[] e(long[] jArr, int i11) {
        int length = jArr.length;
        int i12 = length - 1;
        if (i12 == 0) {
            return null;
        }
        long[] jArr2 = new long[i12];
        if (i11 > 0) {
            kotlin.collections.n.m(jArr, jArr2, 0, 0, i11);
        }
        if (i11 < i12) {
            kotlin.collections.n.m(jArr, jArr2, i11, i11 + 1, length);
        }
        return jArr2;
    }
}
