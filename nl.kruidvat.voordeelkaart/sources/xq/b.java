package xq;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f87796a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f87797b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f87798c;

    b(int i11) {
    }

    public final b a(Object obj) {
        int i11;
        obj.getClass();
        int length = this.f87796a.length;
        int i12 = this.f87797b;
        int i13 = i12 + 1;
        if (i13 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i13 <= length) {
            i11 = length;
        } else {
            i11 = (length >> 1) + length + 1;
            if (i11 < i13) {
                int iHighestOneBit = Integer.highestOneBit(i12);
                i11 = iHighestOneBit + iHighestOneBit;
            }
            if (i11 < 0) {
                i11 = Integer.MAX_VALUE;
            }
        }
        if (i11 > length || this.f87798c) {
            this.f87796a = Arrays.copyOf(this.f87796a, i11);
            this.f87798c = false;
        }
        Object[] objArr = this.f87796a;
        int i14 = this.f87797b;
        this.f87797b = i14 + 1;
        objArr[i14] = obj;
        return this;
    }
}
