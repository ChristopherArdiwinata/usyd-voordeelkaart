package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class xb extends r9 implements RandomAccess, lb, qc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f15760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final xb f15761e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f15762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15763c;

    static {
        long[] jArr = new long[0];
        f15760d = jArr;
        f15761e = new xb(jArr, 0, false);
    }

    xb() {
        this(f15760d, 0, true);
    }

    public static xb b() {
        return f15761e;
    }

    private static int f(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    private final void g(int i11) {
        if (i11 < 0 || i11 >= this.f15763c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private final String h(int i11) {
        return t9.a(this.f15763c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.lb
    public final long S(int i11) {
        g(i11);
        return this.f15762b[i11];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i11 < 0 || i11 > (i12 = this.f15763c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        int i13 = i11 + 1;
        long[] jArr = this.f15762b;
        int length = jArr.length;
        if (i12 < length) {
            System.arraycopy(jArr, i11, jArr, i13, i12 - i11);
        } else {
            long[] jArr2 = new long[f(length)];
            System.arraycopy(this.f15762b, 0, jArr2, 0, i11);
            System.arraycopy(this.f15762b, i11, jArr2, i13, this.f15763c - i11);
            this.f15762b = jArr2;
        }
        this.f15762b[i11] = jLongValue;
        this.f15763c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = nb.f15561b;
        collection.getClass();
        if (!(collection instanceof xb)) {
            return super.addAll(collection);
        }
        xb xbVar = (xb) collection;
        int i11 = xbVar.f15763c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f15763c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        long[] jArr = this.f15762b;
        if (i13 > jArr.length) {
            this.f15762b = Arrays.copyOf(jArr, i13);
        }
        System.arraycopy(xbVar.f15762b, 0, this.f15762b, this.f15763c, xbVar.f15763c);
        this.f15763c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(long j11) {
        a();
        int i11 = this.f15763c;
        int length = this.f15762b.length;
        if (i11 == length) {
            long[] jArr = new long[f(length)];
            System.arraycopy(this.f15762b, 0, jArr, 0, this.f15763c);
            this.f15762b = jArr;
        }
        long[] jArr2 = this.f15762b;
        int i12 = this.f15763c;
        this.f15763c = i12 + 1;
        jArr2[i12] = j11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    final void d(int i11) {
        int length = this.f15762b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f15762b = new long[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = f(length);
        }
        this.f15762b = Arrays.copyOf(this.f15762b, length);
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb)) {
            return super.equals(obj);
        }
        xb xbVar = (xb) obj;
        if (this.f15763c != xbVar.f15763c) {
            return false;
        }
        long[] jArr = xbVar.f15762b;
        for (int i11 = 0; i11 < this.f15763c; i11++) {
            if (this.f15762b[i11] != jArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        g(i11);
        return Long.valueOf(this.f15762b[i11]);
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f15763c; i12++) {
            long j11 = this.f15762b[i12];
            byte[] bArr = nb.f15561b;
            i11 = (i11 * 31) + ((int) (j11 ^ (j11 >>> 32)));
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i11 = this.f15763c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f15762b[i12] == jLongValue) {
                return i12;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        a();
        g(i11);
        long[] jArr = this.f15762b;
        long j11 = jArr[i11];
        if (i11 < this.f15763c - 1) {
            System.arraycopy(jArr, i11 + 1, jArr, i11, (r3 - i11) - 1);
        }
        this.f15763c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f15762b;
        System.arraycopy(jArr, i12, jArr, i11, this.f15763c - i12);
        this.f15763c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.mb
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final lb i0(int i11) {
        if (i11 >= this.f15763c) {
            return new xb(i11 == 0 ? f15760d : Arrays.copyOf(this.f15762b, i11), this.f15763c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        g(i11);
        long[] jArr = this.f15762b;
        long j11 = jArr[i11];
        jArr[i11] = jLongValue;
        return Long.valueOf(j11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15763c;
    }

    private xb(long[] jArr, int i11, boolean z11) {
        super(z11);
        this.f15762b = jArr;
        this.f15763c = i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Long) obj).longValue());
        return true;
    }
}
