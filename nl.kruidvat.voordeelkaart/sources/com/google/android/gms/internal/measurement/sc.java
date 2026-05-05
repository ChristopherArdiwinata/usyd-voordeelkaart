package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class sc extends r9 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f15657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final sc f15658e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f15659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15660c;

    static {
        Object[] objArr = new Object[0];
        f15657d = objArr;
        f15658e = new sc(objArr, 0, false);
    }

    private sc(Object[] objArr, int i11, boolean z11) {
        super(z11);
        this.f15659b = objArr;
        this.f15660c = i11;
    }

    public static sc b() {
        return f15658e;
    }

    private static int d(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    private final void f(int i11) {
        if (i11 < 0 || i11 >= this.f15660c) {
            throw new IndexOutOfBoundsException(g(i11));
        }
    }

    private final String g(int i11) {
        return t9.a(this.f15660c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f15660c)) {
            throw new IndexOutOfBoundsException(g(i11));
        }
        int i13 = i11 + 1;
        Object[] objArr = this.f15659b;
        int length = objArr.length;
        if (i12 < length) {
            System.arraycopy(objArr, i11, objArr, i13, i12 - i11);
        } else {
            Object[] objArr2 = new Object[d(length)];
            System.arraycopy(this.f15659b, 0, objArr2, 0, i11);
            System.arraycopy(this.f15659b, i11, objArr2, i13, this.f15660c - i11);
            this.f15659b = objArr2;
        }
        this.f15659b[i11] = obj;
        this.f15660c++;
        ((AbstractList) this).modCount++;
    }

    final void c(int i11) {
        int length = this.f15659b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f15659b = new Object[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = d(length);
        }
        this.f15659b = Arrays.copyOf(this.f15659b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        f(i11);
        return this.f15659b[i11];
    }

    @Override // com.google.android.gms.internal.measurement.mb
    public final /* bridge */ /* synthetic */ mb i0(int i11) {
        if (i11 >= this.f15660c) {
            return new sc(i11 == 0 ? f15657d : Arrays.copyOf(this.f15659b, i11), this.f15660c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        a();
        f(i11);
        Object[] objArr = this.f15659b;
        Object obj = objArr[i11];
        if (i11 < this.f15660c - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (r2 - i11) - 1);
        }
        this.f15660c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        a();
        f(i11);
        Object[] objArr = this.f15659b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15660c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i11 = this.f15660c;
        int length = this.f15659b.length;
        if (i11 == length) {
            this.f15659b = Arrays.copyOf(this.f15659b, d(length));
        }
        Object[] objArr = this.f15659b;
        int i12 = this.f15660c;
        this.f15660c = i12 + 1;
        objArr[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
