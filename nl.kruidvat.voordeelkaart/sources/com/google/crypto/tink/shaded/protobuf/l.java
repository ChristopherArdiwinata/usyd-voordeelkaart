package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class l extends c<Double> implements z.b, RandomAccess, y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l f18829d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f18830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18831c;

    static {
        l lVar = new l(new double[0], 0);
        f18829d = lVar;
        lVar.makeImmutable();
    }

    l() {
        this(new double[10], 0);
    }

    private void d(int i11, double d11) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f18831c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        double[] dArr = this.f18830b;
        if (i12 < dArr.length) {
            System.arraycopy(dArr, i11, dArr, i11 + 1, i12 - i11);
        } else {
            double[] dArr2 = new double[((i12 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i11);
            System.arraycopy(this.f18830b, i11, dArr2, i11 + 1, this.f18831c - i11);
            this.f18830b = dArr2;
        }
        this.f18830b[i11] = d11;
        this.f18831c++;
        ((AbstractList) this).modCount++;
    }

    private void f(int i11) {
        if (i11 < 0 || i11 >= this.f18831c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private String h(int i11) {
        return "Index:" + i11 + ", Size:" + this.f18831c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        a();
        z.a(collection);
        if (!(collection instanceof l)) {
            return super.addAll(collection);
        }
        l lVar = (l) collection;
        int i11 = lVar.f18831c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f18831c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        double[] dArr = this.f18830b;
        if (i13 > dArr.length) {
            this.f18830b = Arrays.copyOf(dArr, i13);
        }
        System.arraycopy(lVar.f18830b, 0, this.f18830b, this.f18831c, lVar.f18831c);
        this.f18831c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addDouble(double d11) {
        a();
        int i11 = this.f18831c;
        double[] dArr = this.f18830b;
        if (i11 == dArr.length) {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i11);
            this.f18830b = dArr2;
        }
        double[] dArr3 = this.f18830b;
        int i12 = this.f18831c;
        this.f18831c = i12 + 1;
        dArr3[i12] = d11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Double d11) {
        d(i11, d11.doubleValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d11) {
        addDouble(d11.doubleValue());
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
        if (!(obj instanceof l)) {
            return super.equals(obj);
        }
        l lVar = (l) obj;
        if (this.f18831c != lVar.f18831c) {
            return false;
        }
        double[] dArr = lVar.f18830b;
        for (int i11 = 0; i11 < this.f18831c; i11++) {
            if (Double.doubleToLongBits(this.f18830b[i11]) != Double.doubleToLongBits(dArr[i11])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Double get(int i11) {
        return Double.valueOf(getDouble(i11));
    }

    public double getDouble(int i11) {
        f(i11);
        return this.f18830b[i11];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i11 = 0; i11 < this.f18831c; i11++) {
            iF = (iF * 31) + z.f(Double.doubleToLongBits(this.f18830b[i11]));
        }
        return iF;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public z.b mutableCopyWithCapacity(int i11) {
        if (i11 >= this.f18831c) {
            return new l(Arrays.copyOf(this.f18830b, i11), this.f18831c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f18830b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Double remove(int i11) {
        a();
        f(i11);
        double[] dArr = this.f18830b;
        double d11 = dArr[i11];
        if (i11 < this.f18831c - 1) {
            System.arraycopy(dArr, i11 + 1, dArr, i11, (r3 - i11) - 1);
        }
        this.f18831c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Double set(int i11, Double d11) {
        return Double.valueOf(setDouble(i11, d11.doubleValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f18830b;
        System.arraycopy(dArr, i12, dArr, i11, this.f18831c - i12);
        this.f18831c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public double setDouble(int i11, double d11) {
        a();
        f(i11);
        double[] dArr = this.f18830b;
        double d12 = dArr[i11];
        dArr[i11] = d11;
        return d12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18831c;
    }

    private l(double[] dArr, int i11) {
        this.f18830b = dArr;
        this.f18831c = i11;
    }
}
