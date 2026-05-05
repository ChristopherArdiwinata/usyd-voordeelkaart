package com.google.protobuf;

import com.google.protobuf.b0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class l0 extends c<Long> implements b0.h, RandomAccess, f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l0 f20411d = new l0(new long[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f20412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20413c;

    l0() {
        this(new long[10], 0, true);
    }

    private void d(int i11, long j11) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f20413c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        long[] jArr = this.f20412b;
        if (i12 < jArr.length) {
            System.arraycopy(jArr, i11, jArr, i11 + 1, i12 - i11);
        } else {
            long[] jArr2 = new long[((i12 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i11);
            System.arraycopy(this.f20412b, i11, jArr2, i11 + 1, this.f20413c - i11);
            this.f20412b = jArr2;
        }
        this.f20412b[i11] = j11;
        this.f20413c++;
        ((AbstractList) this).modCount++;
    }

    private void f(int i11) {
        if (i11 < 0 || i11 >= this.f20413c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private String h(int i11) {
        return "Index:" + i11 + ", Size:" + this.f20413c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        a();
        b0.a(collection);
        if (!(collection instanceof l0)) {
            return super.addAll(collection);
        }
        l0 l0Var = (l0) collection;
        int i11 = l0Var.f20413c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f20413c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        long[] jArr = this.f20412b;
        if (i13 > jArr.length) {
            this.f20412b = Arrays.copyOf(jArr, i13);
        }
        System.arraycopy(l0Var.f20412b, 0, this.f20412b, this.f20413c, l0Var.f20413c);
        this.f20413c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addLong(long j11) {
        a();
        int i11 = this.f20413c;
        long[] jArr = this.f20412b;
        if (i11 == jArr.length) {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i11);
            this.f20412b = jArr2;
        }
        long[] jArr3 = this.f20412b;
        int i12 = this.f20413c;
        this.f20413c = i12 + 1;
        jArr3[i12] = j11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Long l11) {
        d(i11, l11.longValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l11) {
        addLong(l11.longValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return super.equals(obj);
        }
        l0 l0Var = (l0) obj;
        if (this.f20413c != l0Var.f20413c) {
            return false;
        }
        long[] jArr = l0Var.f20412b;
        for (int i11 = 0; i11 < this.f20413c; i11++) {
            if (this.f20412b[i11] != jArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Long get(int i11) {
        return Long.valueOf(getLong(i11));
    }

    public long getLong(int i11) {
        f(i11);
        return this.f20412b[i11];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i11 = 0; i11 < this.f20413c; i11++) {
            iF = (iF * 31) + b0.f(this.f20412b[i11]);
        }
        return iF;
    }

    @Override // com.google.protobuf.b0.i, com.google.protobuf.b0.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b0.h mutableCopyWithCapacity2(int i11) {
        if (i11 >= this.f20413c) {
            return new l0(Arrays.copyOf(this.f20412b, i11), this.f20413c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f20412b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Long remove(int i11) {
        a();
        f(i11);
        long[] jArr = this.f20412b;
        long j11 = jArr[i11];
        if (i11 < this.f20413c - 1) {
            System.arraycopy(jArr, i11 + 1, jArr, i11, (r3 - i11) - 1);
        }
        this.f20413c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long set(int i11, Long l11) {
        return Long.valueOf(setLong(i11, l11.longValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f20412b;
        System.arraycopy(jArr, i12, jArr, i11, this.f20413c - i12);
        this.f20413c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public long setLong(int i11, long j11) {
        a();
        f(i11);
        long[] jArr = this.f20412b;
        long j12 = jArr[i11];
        jArr[i11] = j11;
        return j12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20413c;
    }

    private l0(long[] jArr, int i11, boolean z11) {
        super(z11);
        this.f20412b = jArr;
        this.f20413c = i11;
    }
}
