package l4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotDoubleIndexHeap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u001f\u0010\u0016\u001a\u00060\u0013j\u0002`\u00142\f\b\u0002\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\n\u001a\u00020\u00042\n\u0010\u0018\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\n\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\bR$\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u001a\u0010!\u001a\u00060\u001ej\u0002`\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0016\u0010\u0005\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b¨\u0006&"}, d2 = {"Ll4/f;", "", "<init>", "()V", "", "index", "Ll30/j0;", "h", "(I)V", "g", "a", "b", "i", "(II)V", "atLeast", "c", "()I", "handle", "d", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "default", "e", "(J)J", "value", "(J)I", "f", "I", "getSize", "size", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "[J", "values", "", "[I", "handles", "firstFreeHandle", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long[] values = h.b(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int[] index = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int[] handles;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int firstFreeHandle;

    public f() {
        int[] iArr = new int[16];
        int i11 = 0;
        while (i11 < 16) {
            int i12 = i11 + 1;
            iArr[i11] = i12;
            i11 = i12;
        }
        this.handles = iArr;
    }

    private final int b() {
        int length = this.handles.length;
        if (this.firstFreeHandle >= length) {
            int i11 = length * 2;
            int[] iArr = new int[i11];
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i12 + 1;
                iArr[i12] = i13;
                i12 = i13;
            }
            kotlin.collections.n.q(this.handles, iArr, 0, 0, 0, 14, null);
            this.handles = iArr;
        }
        int i14 = this.firstFreeHandle;
        this.firstFreeHandle = this.handles[i14];
        return i14;
    }

    private final void c(int atLeast) {
        int length = this.values.length;
        if (atLeast <= length) {
            return;
        }
        int i11 = length * 2;
        long[] jArrB = h.b(i11);
        int[] iArr = new int[i11];
        kotlin.collections.n.r(this.values, jArrB, 0, 0, 0, 12, null);
        kotlin.collections.n.q(this.index, iArr, 0, 0, 0, 14, null);
        this.values = jArrB;
        this.index = iArr;
    }

    private final void d(int handle) {
        this.handles[handle] = this.firstFreeHandle;
        this.firstFreeHandle = handle;
    }

    private final void g(int index) {
        long[] jArr = this.values;
        int i11 = this.size >> 1;
        while (index < i11) {
            int i12 = (index + 1) << 1;
            int i13 = i12 - 1;
            if (i12 >= this.size || kotlin.jvm.internal.s.l(jArr[i12], jArr[i13]) >= 0) {
                if (kotlin.jvm.internal.s.l(jArr[i13], jArr[index]) >= 0) {
                    return;
                }
                i(i13, index);
                index = i13;
            } else {
                if (kotlin.jvm.internal.s.l(jArr[i12], jArr[index]) >= 0) {
                    return;
                }
                i(i12, index);
                index = i12;
            }
        }
    }

    private final void h(int index) {
        long[] jArr = this.values;
        long j11 = jArr[index];
        while (index > 0) {
            int i11 = ((index + 1) >> 1) - 1;
            if (kotlin.jvm.internal.s.l(jArr[i11], j11) <= 0) {
                return;
            }
            i(i11, index);
            index = i11;
        }
    }

    private final void i(int a11, int b11) {
        long[] jArr = this.values;
        int[] iArr = this.index;
        int[] iArr2 = this.handles;
        long j11 = jArr[a11];
        jArr[a11] = jArr[b11];
        jArr[b11] = j11;
        int i11 = iArr[a11];
        int i12 = iArr[b11];
        iArr[a11] = i12;
        iArr[b11] = i11;
        iArr2[i12] = a11;
        iArr2[i11] = b11;
    }

    public final int a(long value) {
        c(this.size + 1);
        int i11 = this.size;
        this.size = i11 + 1;
        int iB = b();
        this.values[i11] = value;
        this.index[i11] = iB;
        this.handles[iB] = i11;
        h(i11);
        return iB;
    }

    public final long e(long j11) {
        return this.size > 0 ? this.values[0] : j11;
    }

    public final void f(int handle) {
        int i11 = this.handles[handle];
        i(i11, this.size - 1);
        this.size--;
        h(i11);
        g(i11);
        d(handle);
    }
}
