package com.google.protobuf;

import com.google.protobuf.b0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class a0 extends c<Integer> implements b0.g, RandomAccess, f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a0 f20283d = new a0(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f20284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20285c;

    a0() {
        this(new int[10], 0, true);
    }

    private void d(int i11, int i12) {
        int i13;
        a();
        if (i11 < 0 || i11 > (i13 = this.f20285c)) {
            throw new IndexOutOfBoundsException(i(i11));
        }
        int[] iArr = this.f20284b;
        if (i13 < iArr.length) {
            System.arraycopy(iArr, i11, iArr, i11 + 1, i13 - i11);
        } else {
            int[] iArr2 = new int[((i13 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            System.arraycopy(this.f20284b, i11, iArr2, i11 + 1, this.f20285c - i11);
            this.f20284b = iArr2;
        }
        this.f20284b[i11] = i12;
        this.f20285c++;
        ((AbstractList) this).modCount++;
    }

    public static a0 f() {
        return f20283d;
    }

    private void g(int i11) {
        if (i11 < 0 || i11 >= this.f20285c) {
            throw new IndexOutOfBoundsException(i(i11));
        }
    }

    private String i(int i11) {
        return "Index:" + i11 + ", Size:" + this.f20285c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        b0.a(collection);
        if (!(collection instanceof a0)) {
            return super.addAll(collection);
        }
        a0 a0Var = (a0) collection;
        int i11 = a0Var.f20285c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f20285c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        int[] iArr = this.f20284b;
        if (i13 > iArr.length) {
            this.f20284b = Arrays.copyOf(iArr, i13);
        }
        System.arraycopy(a0Var.f20284b, 0, this.f20284b, this.f20285c, a0Var.f20285c);
        this.f20285c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.b0.g
    public void addInt(int i11) {
        a();
        int i12 = this.f20285c;
        int[] iArr = this.f20284b;
        if (i12 == iArr.length) {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f20284b = iArr2;
        }
        int[] iArr3 = this.f20284b;
        int i13 = this.f20285c;
        this.f20285c = i13 + 1;
        iArr3[i13] = i11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Integer num) {
        d(i11, num.intValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        addInt(num.intValue());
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
        if (!(obj instanceof a0)) {
            return super.equals(obj);
        }
        a0 a0Var = (a0) obj;
        if (this.f20285c != a0Var.f20285c) {
            return false;
        }
        int[] iArr = a0Var.f20284b;
        for (int i11 = 0; i11 < this.f20285c; i11++) {
            if (this.f20284b[i11] != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.b0.g
    public int getInt(int i11) {
        g(i11);
        return this.f20284b[i11];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Integer get(int i11) {
        return Integer.valueOf(getInt(i11));
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f20285c; i12++) {
            i11 = (i11 * 31) + this.f20284b[i12];
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f20284b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i11) {
        a();
        g(i11);
        int[] iArr = this.f20284b;
        int i12 = iArr[i11];
        if (i11 < this.f20285c - 1) {
            System.arraycopy(iArr, i11 + 1, iArr, i11, (r2 - i11) - 1);
        }
        this.f20285c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer set(int i11, Integer num) {
        return Integer.valueOf(setInt(i11, num.intValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f20284b;
        System.arraycopy(iArr, i12, iArr, i11, this.f20285c - i12);
        this.f20285c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public int setInt(int i11, int i12) {
        a();
        g(i11);
        int[] iArr = this.f20284b;
        int i13 = iArr[i11];
        iArr[i11] = i12;
        return i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20285c;
    }

    private a0(int[] iArr, int i11, boolean z11) {
        super(z11);
        this.f20284b = iArr;
        this.f20285c = i11;
    }

    @Override // com.google.protobuf.b0.i, com.google.protobuf.b0.g
    /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: merged with bridge method [inline-methods] */
    public b0.i<Integer> mutableCopyWithCapacity2(int i11) {
        if (i11 >= this.f20285c) {
            return new a0(Arrays.copyOf(this.f20284b, i11), this.f20285c, true);
        }
        throw new IllegalArgumentException();
    }
}
