package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class la extends r9 implements RandomAccess, gb, qc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double[] f15496d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f15497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15498c;

    static {
        double[] dArr = new double[0];
        f15496d = dArr;
        new la(dArr, 0, false);
    }

    la() {
        this(f15496d, 0, true);
    }

    private static int g(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    private final void h(int i11) {
        if (i11 < 0 || i11 >= this.f15498c) {
            throw new IndexOutOfBoundsException(i(i11));
        }
    }

    private final String i(int i11) {
        return t9.a(this.f15498c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i11 < 0 || i11 > (i12 = this.f15498c)) {
            throw new IndexOutOfBoundsException(i(i11));
        }
        int i13 = i11 + 1;
        double[] dArr = this.f15497b;
        int length = dArr.length;
        if (i12 < length) {
            System.arraycopy(dArr, i11, dArr, i13, i12 - i11);
        } else {
            double[] dArr2 = new double[g(length)];
            System.arraycopy(this.f15497b, 0, dArr2, 0, i11);
            System.arraycopy(this.f15497b, i11, dArr2, i13, this.f15498c - i11);
            this.f15497b = dArr2;
        }
        this.f15497b[i11] = dDoubleValue;
        this.f15498c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = nb.f15561b;
        collection.getClass();
        if (!(collection instanceof la)) {
            return super.addAll(collection);
        }
        la laVar = (la) collection;
        int i11 = laVar.f15498c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f15498c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        double[] dArr = this.f15497b;
        if (i13 > dArr.length) {
            this.f15497b = Arrays.copyOf(dArr, i13);
        }
        System.arraycopy(laVar.f15497b, 0, this.f15497b, this.f15498c, laVar.f15498c);
        this.f15498c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.mb
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final gb i0(int i11) {
        if (i11 >= this.f15498c) {
            return new la(i11 == 0 ? f15496d : Arrays.copyOf(this.f15497b, i11), this.f15498c, true);
        }
        throw new IllegalArgumentException();
    }

    public final double c(int i11) {
        h(i11);
        return this.f15497b[i11];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(double d11) {
        a();
        int i11 = this.f15498c;
        int length = this.f15497b.length;
        if (i11 == length) {
            double[] dArr = new double[g(length)];
            System.arraycopy(this.f15497b, 0, dArr, 0, this.f15498c);
            this.f15497b = dArr;
        }
        double[] dArr2 = this.f15497b;
        int i12 = this.f15498c;
        this.f15498c = i12 + 1;
        dArr2[i12] = d11;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la)) {
            return super.equals(obj);
        }
        la laVar = (la) obj;
        if (this.f15498c != laVar.f15498c) {
            return false;
        }
        double[] dArr = laVar.f15497b;
        for (int i11 = 0; i11 < this.f15498c; i11++) {
            if (Double.doubleToLongBits(this.f15497b[i11]) != Double.doubleToLongBits(dArr[i11])) {
                return false;
            }
        }
        return true;
    }

    final void f(int i11) {
        int length = this.f15497b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f15497b = new double[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = g(length);
        }
        this.f15497b = Arrays.copyOf(this.f15497b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        h(i11);
        return Double.valueOf(this.f15497b[i11]);
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f15498c; i12++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f15497b[i12]);
            byte[] bArr = nb.f15561b;
            i11 = (i11 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i11 = this.f15498c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f15497b[i12] == dDoubleValue) {
                return i12;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        a();
        h(i11);
        double[] dArr = this.f15497b;
        double d11 = dArr[i11];
        if (i11 < this.f15498c - 1) {
            System.arraycopy(dArr, i11 + 1, dArr, i11, (r3 - i11) - 1);
        }
        this.f15498c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f15497b;
        System.arraycopy(dArr, i12, dArr, i11, this.f15498c - i12);
        this.f15498c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        h(i11);
        double[] dArr = this.f15497b;
        double d11 = dArr[i11];
        dArr[i11] = dDoubleValue;
        return Double.valueOf(d11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15498c;
    }

    private la(double[] dArr, int i11, boolean z11) {
        super(z11);
        this.f15497b = dArr;
        this.f15498c = i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Double) obj).doubleValue());
        return true;
    }
}
