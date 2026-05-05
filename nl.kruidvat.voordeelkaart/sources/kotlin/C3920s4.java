package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: z3.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0016\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\u0004\u001a\u001b\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\u0004\u001a#\u0010\r\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0004\u001a#\u0010\u0010\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u000e\u001aK\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001e\u001a\u0004\u0018\u00010\u001a*\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010!\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b!\u0010\"\u001a3\u0010#\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b#\u0010\"\u001a\u000f\u0010$\u001a\u00020\u0007H\u0000¢\u0006\u0004\b$\u0010%\"\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"", "", "address", "r", "([II)I", "", "value", "Ll30/j0;", "x", "([IIZ)V", "v", "m", "t", "y", "([III)V", "o", "w", "key", "isNode", "hasDataKey", "hasData", "parentAnchor", "dataAnchor", "p", "([IIIZZZII)V", "Ljava/util/ArrayList;", "Lz3/b;", "Lkotlin/collections/ArrayList;", "index", "effectiveSize", "n", "(Ljava/util/ArrayList;II)Lz3/b;", "location", "s", "(Ljava/util/ArrayList;II)I", "q", "u", "()V", "", "a", "[J", "EmptyLongArray", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3920s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long[] f91730a = new long[0];

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int[] iArr, int i11) {
        int i12 = i11 * 5;
        return i12 >= iArr.length ? iArr.length : iArr[i12 + 4] + Integer.bitCount(iArr[i12 + 1] >> 29);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3796b n(ArrayList<C3796b> arrayList, int i11, int i12) {
        int iS = s(arrayList, i11, i12);
        if (iS >= 0) {
            return arrayList.get(iS);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int[] iArr, int i11) {
        return iArr[(i11 * 5) + 3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(int[] iArr, int i11, int i12, boolean z11, boolean z12, boolean z13, int i13, int i14) {
        int i15 = i11 * 5;
        iArr[i15] = i12;
        iArr[i15 + 1] = ((z11 ? 1 : 0) << 30) | ((z12 ? 1 : 0) << 29) | ((z13 ? 1 : 0) << 28);
        iArr[i15 + 2] = i13;
        iArr[i15 + 3] = 0;
        iArr[i15 + 4] = i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(ArrayList<C3796b> arrayList, int i11, int i12) {
        int iS = s(arrayList, i11, i12);
        return iS >= 0 ? iS : -(iS + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int[] iArr, int i11) {
        int i12 = i11 * 5;
        return iArr[i12 + 4] + Integer.bitCount(iArr[i12 + 1] >> 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(ArrayList<C3796b> arrayList, int i11, int i12) {
        int size = arrayList.size() - 1;
        int i13 = 0;
        while (i13 <= size) {
            int i14 = (i13 + size) >>> 1;
            int iA = arrayList.get(i14).getLocation();
            if (iA < 0) {
                iA += i12;
            }
            int iK = s.k(iA, i11);
            if (iK < 0) {
                i13 = i14 + 1;
            } else {
                if (iK <= 0) {
                    return i14;
                }
                size = i14 - 1;
            }
        }
        return -(i13 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(int[] iArr, int i11) {
        int i12 = i11 * 5;
        return iArr[i12 + 4] + Integer.bitCount(iArr[i12 + 1] >> 28);
    }

    public static final void u() {
        throw new ConcurrentModificationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(int[] iArr, int i11, boolean z11) {
        int i12 = (i11 * 5) + 1;
        iArr[i12] = ((z11 ? 1 : 0) << 26) | (iArr[i12] & (-67108865));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(int[] iArr, int i11, int i12) {
        iArr[(i11 * 5) + 3] = i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(int[] iArr, int i11, boolean z11) {
        int i12 = (i11 * 5) + 1;
        iArr[i12] = ((z11 ? 1 : 0) << 27) | (iArr[i12] & (-134217729));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(int[] iArr, int i11, int i12) {
        if (i12 >= 0) {
        }
        int i13 = (i11 * 5) + 1;
        iArr[i13] = i12 | (iArr[i13] & (-67108864));
    }
}
