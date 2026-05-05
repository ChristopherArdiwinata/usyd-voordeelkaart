package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v9 extends r9 implements RandomAccess, fb, qc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean[] f15723d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f15724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15725c;

    static {
        boolean[] zArr = new boolean[0];
        f15723d = zArr;
        new v9(zArr, 0, false);
    }

    v9() {
        this(f15723d, 0, true);
    }

    private static int f(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    private final void g(int i11) {
        if (i11 < 0 || i11 >= this.f15725c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private final String h(int i11) {
        return t9.a(this.f15725c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i11 < 0 || i11 > (i12 = this.f15725c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        int i13 = i11 + 1;
        boolean[] zArr = this.f15724b;
        int length = zArr.length;
        if (i12 < length) {
            System.arraycopy(zArr, i11, zArr, i13, i12 - i11);
        } else {
            boolean[] zArr2 = new boolean[f(length)];
            System.arraycopy(this.f15724b, 0, zArr2, 0, i11);
            System.arraycopy(this.f15724b, i11, zArr2, i13, this.f15725c - i11);
            this.f15724b = zArr2;
        }
        this.f15724b[i11] = zBooleanValue;
        this.f15725c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = nb.f15561b;
        collection.getClass();
        if (!(collection instanceof v9)) {
            return super.addAll(collection);
        }
        v9 v9Var = (v9) collection;
        int i11 = v9Var.f15725c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f15725c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        boolean[] zArr = this.f15724b;
        if (i13 > zArr.length) {
            this.f15724b = Arrays.copyOf(zArr, i13);
        }
        System.arraycopy(v9Var.f15724b, 0, this.f15724b, this.f15725c, v9Var.f15725c);
        this.f15725c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.mb
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final fb i0(int i11) {
        if (i11 >= this.f15725c) {
            return new v9(i11 == 0 ? f15723d : Arrays.copyOf(this.f15724b, i11), this.f15725c, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean c(int i11) {
        g(i11);
        return this.f15724b[i11];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(boolean z11) {
        a();
        int i11 = this.f15725c;
        int length = this.f15724b.length;
        if (i11 == length) {
            boolean[] zArr = new boolean[f(length)];
            System.arraycopy(this.f15724b, 0, zArr, 0, this.f15725c);
            this.f15724b = zArr;
        }
        boolean[] zArr2 = this.f15724b;
        int i12 = this.f15725c;
        this.f15725c = i12 + 1;
        zArr2[i12] = z11;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9)) {
            return super.equals(obj);
        }
        v9 v9Var = (v9) obj;
        if (this.f15725c != v9Var.f15725c) {
            return false;
        }
        boolean[] zArr = v9Var.f15724b;
        for (int i11 = 0; i11 < this.f15725c; i11++) {
            if (this.f15724b[i11] != zArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        g(i11);
        return Boolean.valueOf(this.f15724b[i11]);
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i11 = 0; i11 < this.f15725c; i11++) {
            iB = (iB * 31) + nb.b(this.f15724b[i11]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i11 = this.f15725c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f15724b[i12] == zBooleanValue) {
                return i12;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        a();
        g(i11);
        boolean[] zArr = this.f15724b;
        boolean z11 = zArr[i11];
        if (i11 < this.f15725c - 1) {
            System.arraycopy(zArr, i11 + 1, zArr, i11, (r2 - i11) - 1);
        }
        this.f15725c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f15724b;
        System.arraycopy(zArr, i12, zArr, i11, this.f15725c - i12);
        this.f15725c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        g(i11);
        boolean[] zArr = this.f15724b;
        boolean z11 = zArr[i11];
        zArr[i11] = zBooleanValue;
        return Boolean.valueOf(z11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15725c;
    }

    private v9(boolean[] zArr, int i11, boolean z11) {
        super(z11);
        this.f15724b = zArr;
        this.f15725c = i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Boolean) obj).booleanValue());
        return true;
    }
}
