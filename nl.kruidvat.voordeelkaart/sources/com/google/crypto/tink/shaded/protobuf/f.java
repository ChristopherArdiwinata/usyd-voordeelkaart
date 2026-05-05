package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class f extends c<Boolean> implements z.a, RandomAccess, y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f f18743d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f18744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18745c;

    static {
        f fVar = new f(new boolean[0], 0);
        f18743d = fVar;
        fVar.makeImmutable();
    }

    f() {
        this(new boolean[10], 0);
    }

    private void d(int i11, boolean z11) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f18745c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        boolean[] zArr = this.f18744b;
        if (i12 < zArr.length) {
            System.arraycopy(zArr, i11, zArr, i11 + 1, i12 - i11);
        } else {
            boolean[] zArr2 = new boolean[((i12 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i11);
            System.arraycopy(this.f18744b, i11, zArr2, i11 + 1, this.f18745c - i11);
            this.f18744b = zArr2;
        }
        this.f18744b[i11] = z11;
        this.f18745c++;
        ((AbstractList) this).modCount++;
    }

    private void f(int i11) {
        if (i11 < 0 || i11 >= this.f18745c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private String h(int i11) {
        return "Index:" + i11 + ", Size:" + this.f18745c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        a();
        z.a(collection);
        if (!(collection instanceof f)) {
            return super.addAll(collection);
        }
        f fVar = (f) collection;
        int i11 = fVar.f18745c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f18745c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        boolean[] zArr = this.f18744b;
        if (i13 > zArr.length) {
            this.f18744b = Arrays.copyOf(zArr, i13);
        }
        System.arraycopy(fVar.f18744b, 0, this.f18744b, this.f18745c, fVar.f18745c);
        this.f18745c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addBoolean(boolean z11) {
        a();
        int i11 = this.f18745c;
        boolean[] zArr = this.f18744b;
        if (i11 == zArr.length) {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i11);
            this.f18744b = zArr2;
        }
        boolean[] zArr3 = this.f18744b;
        int i12 = this.f18745c;
        this.f18745c = i12 + 1;
        zArr3[i12] = z11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Boolean bool) {
        d(i11, bool.booleanValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        if (this.f18745c != fVar.f18745c) {
            return false;
        }
        boolean[] zArr = fVar.f18744b;
        for (int i11 = 0; i11 < this.f18745c; i11++) {
            if (this.f18744b[i11] != zArr[i11]) {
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
        return this.f18744b[i11];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iC = 1;
        for (int i11 = 0; i11 < this.f18745c; i11++) {
            iC = (iC * 31) + z.c(this.f18744b[i11]);
        }
        return iC;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public z.a mutableCopyWithCapacity(int i11) {
        if (i11 >= this.f18745c) {
            return new f(Arrays.copyOf(this.f18744b, i11), this.f18745c);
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
            if (this.f18744b[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i11) {
        a();
        f(i11);
        boolean[] zArr = this.f18744b;
        boolean z11 = zArr[i11];
        if (i11 < this.f18745c - 1) {
            System.arraycopy(zArr, i11 + 1, zArr, i11, (r2 - i11) - 1);
        }
        this.f18745c--;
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
        boolean[] zArr = this.f18744b;
        System.arraycopy(zArr, i12, zArr, i11, this.f18745c - i12);
        this.f18745c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public boolean setBoolean(int i11, boolean z11) {
        a();
        f(i11);
        boolean[] zArr = this.f18744b;
        boolean z12 = zArr[i11];
        zArr[i11] = z11;
        return z12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18745c;
    }

    private f(boolean[] zArr, int i11) {
        this.f18744b = zArr;
        this.f18745c = i11;
    }
}
