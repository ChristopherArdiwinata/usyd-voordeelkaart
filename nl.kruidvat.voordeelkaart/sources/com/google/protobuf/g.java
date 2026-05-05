package com.google.protobuf;

import com.google.protobuf.b0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class g extends c<Boolean> implements b0.a, RandomAccess, f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f20317d = new g(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f20318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20319c;

    g() {
        this(new boolean[10], 0, true);
    }

    private void d(int i11, boolean z11) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f20319c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        boolean[] zArr = this.f20318b;
        if (i12 < zArr.length) {
            System.arraycopy(zArr, i11, zArr, i11 + 1, i12 - i11);
        } else {
            boolean[] zArr2 = new boolean[((i12 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i11);
            System.arraycopy(this.f20318b, i11, zArr2, i11 + 1, this.f20319c - i11);
            this.f20318b = zArr2;
        }
        this.f20318b[i11] = z11;
        this.f20319c++;
        ((AbstractList) this).modCount++;
    }

    private void f(int i11) {
        if (i11 < 0 || i11 >= this.f20319c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private String h(int i11) {
        return "Index:" + i11 + ", Size:" + this.f20319c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        a();
        b0.a(collection);
        if (!(collection instanceof g)) {
            return super.addAll(collection);
        }
        g gVar = (g) collection;
        int i11 = gVar.f20319c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f20319c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        boolean[] zArr = this.f20318b;
        if (i13 > zArr.length) {
            this.f20318b = Arrays.copyOf(zArr, i13);
        }
        System.arraycopy(gVar.f20318b, 0, this.f20318b, this.f20319c, gVar.f20319c);
        this.f20319c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addBoolean(boolean z11) {
        a();
        int i11 = this.f20319c;
        boolean[] zArr = this.f20318b;
        if (i11 == zArr.length) {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i11);
            this.f20318b = zArr2;
        }
        boolean[] zArr3 = this.f20318b;
        int i12 = this.f20319c;
        this.f20319c = i12 + 1;
        zArr3[i12] = z11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Boolean bool) {
        d(i11, bool.booleanValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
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
        if (!(obj instanceof g)) {
            return super.equals(obj);
        }
        g gVar = (g) obj;
        if (this.f20319c != gVar.f20319c) {
            return false;
        }
        boolean[] zArr = gVar.f20318b;
        for (int i11 = 0; i11 < this.f20319c; i11++) {
            if (this.f20318b[i11] != zArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i11) {
        return Boolean.valueOf(getBoolean(i11));
    }

    public boolean getBoolean(int i11) {
        f(i11);
        return this.f20318b[i11];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iC = 1;
        for (int i11 = 0; i11 < this.f20319c; i11++) {
            iC = (iC * 31) + b0.c(this.f20318b[i11]);
        }
        return iC;
    }

    @Override // com.google.protobuf.b0.i, com.google.protobuf.b0.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b0.a mutableCopyWithCapacity2(int i11) {
        if (i11 >= this.f20319c) {
            return new g(Arrays.copyOf(this.f20318b, i11), this.f20319c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f20318b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i11) {
        a();
        f(i11);
        boolean[] zArr = this.f20318b;
        boolean z11 = zArr[i11];
        if (i11 < this.f20319c - 1) {
            System.arraycopy(zArr, i11 + 1, zArr, i11, (r2 - i11) - 1);
        }
        this.f20319c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i11, Boolean bool) {
        return Boolean.valueOf(setBoolean(i11, bool.booleanValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f20318b;
        System.arraycopy(zArr, i12, zArr, i11, this.f20319c - i12);
        this.f20319c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public boolean setBoolean(int i11, boolean z11) {
        a();
        f(i11);
        boolean[] zArr = this.f20318b;
        boolean z12 = zArr[i11];
        zArr[i11] = z11;
        return z12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20319c;
    }

    private g(boolean[] zArr, int i11, boolean z11) {
        super(z11);
        this.f20318b = zArr;
        this.f20319c = i11;
    }
}
