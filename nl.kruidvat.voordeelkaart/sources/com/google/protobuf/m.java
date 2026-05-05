package com.google.protobuf;

import com.google.protobuf.b0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class m extends c<Double> implements b0.b, RandomAccess, f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m f20426d = new m(new double[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f20427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20428c;

    m() {
        this(new double[10], 0, true);
    }

    private void d(int i11, double d11) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f20428c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        double[] dArr = this.f20427b;
        if (i12 < dArr.length) {
            System.arraycopy(dArr, i11, dArr, i11 + 1, i12 - i11);
        } else {
            double[] dArr2 = new double[((i12 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i11);
            System.arraycopy(this.f20427b, i11, dArr2, i11 + 1, this.f20428c - i11);
            this.f20427b = dArr2;
        }
        this.f20427b[i11] = d11;
        this.f20428c++;
        ((AbstractList) this).modCount++;
    }

    private void f(int i11) {
        if (i11 < 0 || i11 >= this.f20428c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private String h(int i11) {
        return "Index:" + i11 + ", Size:" + this.f20428c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        a();
        b0.a(collection);
        if (!(collection instanceof m)) {
            return super.addAll(collection);
        }
        m mVar = (m) collection;
        int i11 = mVar.f20428c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f20428c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        double[] dArr = this.f20427b;
        if (i13 > dArr.length) {
            this.f20427b = Arrays.copyOf(dArr, i13);
        }
        System.arraycopy(mVar.f20427b, 0, this.f20427b, this.f20428c, mVar.f20428c);
        this.f20428c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addDouble(double d11) {
        a();
        int i11 = this.f20428c;
        double[] dArr = this.f20427b;
        if (i11 == dArr.length) {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i11);
            this.f20427b = dArr2;
        }
        double[] dArr3 = this.f20427b;
        int i12 = this.f20428c;
        this.f20428c = i12 + 1;
        dArr3[i12] = d11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Double d11) {
        d(i11, d11.doubleValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d11) {
        addDouble(d11.doubleValue());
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
        if (!(obj instanceof m)) {
            return super.equals(obj);
        }
        m mVar = (m) obj;
        if (this.f20428c != mVar.f20428c) {
            return false;
        }
        double[] dArr = mVar.f20427b;
        for (int i11 = 0; i11 < this.f20428c; i11++) {
            if (Double.doubleToLongBits(this.f20427b[i11]) != Double.doubleToLongBits(dArr[i11])) {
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
        return this.f20427b[i11];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i11 = 0; i11 < this.f20428c; i11++) {
            iF = (iF * 31) + b0.f(Double.doubleToLongBits(this.f20427b[i11]));
        }
        return iF;
    }

    @Override // com.google.protobuf.b0.i, com.google.protobuf.b0.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b0.b mutableCopyWithCapacity2(int i11) {
        if (i11 >= this.f20428c) {
            return new m(Arrays.copyOf(this.f20427b, i11), this.f20428c, true);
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
            if (this.f20427b[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Double remove(int i11) {
        a();
        f(i11);
        double[] dArr = this.f20427b;
        double d11 = dArr[i11];
        if (i11 < this.f20428c - 1) {
            System.arraycopy(dArr, i11 + 1, dArr, i11, (r3 - i11) - 1);
        }
        this.f20428c--;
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
        double[] dArr = this.f20427b;
        System.arraycopy(dArr, i12, dArr, i11, this.f20428c - i12);
        this.f20428c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public double setDouble(int i11, double d11) {
        a();
        f(i11);
        double[] dArr = this.f20427b;
        double d12 = dArr[i11];
        dArr[i11] = d11;
        return d12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20428c;
    }

    private m(double[] dArr, int i11, boolean z11) {
        super(z11);
        this.f20427b = dArr;
        this.f20428c = i11;
    }
}
