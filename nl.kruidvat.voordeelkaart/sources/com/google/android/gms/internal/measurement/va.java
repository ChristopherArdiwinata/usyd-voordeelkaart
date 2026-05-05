package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class va extends r9 implements RandomAccess, jb, qc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float[] f15726d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f15727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15728c;

    static {
        float[] fArr = new float[0];
        f15726d = fArr;
        new va(fArr, 0, false);
    }

    va() {
        this(f15726d, 0, true);
    }

    private static int g(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    private final void h(int i11) {
        if (i11 < 0 || i11 >= this.f15728c) {
            throw new IndexOutOfBoundsException(i(i11));
        }
    }

    private final String i(int i11) {
        return t9.a(this.f15728c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i11 < 0 || i11 > (i12 = this.f15728c)) {
            throw new IndexOutOfBoundsException(i(i11));
        }
        int i13 = i11 + 1;
        float[] fArr = this.f15727b;
        int length = fArr.length;
        if (i12 < length) {
            System.arraycopy(fArr, i11, fArr, i13, i12 - i11);
        } else {
            float[] fArr2 = new float[g(length)];
            System.arraycopy(this.f15727b, 0, fArr2, 0, i11);
            System.arraycopy(this.f15727b, i11, fArr2, i13, this.f15728c - i11);
            this.f15727b = fArr2;
        }
        this.f15727b[i11] = fFloatValue;
        this.f15728c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = nb.f15561b;
        collection.getClass();
        if (!(collection instanceof va)) {
            return super.addAll(collection);
        }
        va vaVar = (va) collection;
        int i11 = vaVar.f15728c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f15728c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        float[] fArr = this.f15727b;
        if (i13 > fArr.length) {
            this.f15727b = Arrays.copyOf(fArr, i13);
        }
        System.arraycopy(vaVar.f15727b, 0, this.f15727b, this.f15728c, vaVar.f15728c);
        this.f15728c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.mb
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final jb i0(int i11) {
        if (i11 >= this.f15728c) {
            return new va(i11 == 0 ? f15726d : Arrays.copyOf(this.f15727b, i11), this.f15728c, true);
        }
        throw new IllegalArgumentException();
    }

    public final float c(int i11) {
        h(i11);
        return this.f15727b[i11];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(float f11) {
        a();
        int i11 = this.f15728c;
        int length = this.f15727b.length;
        if (i11 == length) {
            float[] fArr = new float[g(length)];
            System.arraycopy(this.f15727b, 0, fArr, 0, this.f15728c);
            this.f15727b = fArr;
        }
        float[] fArr2 = this.f15727b;
        int i12 = this.f15728c;
        this.f15728c = i12 + 1;
        fArr2[i12] = f11;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va)) {
            return super.equals(obj);
        }
        va vaVar = (va) obj;
        if (this.f15728c != vaVar.f15728c) {
            return false;
        }
        float[] fArr = vaVar.f15727b;
        for (int i11 = 0; i11 < this.f15728c; i11++) {
            if (Float.floatToIntBits(this.f15727b[i11]) != Float.floatToIntBits(fArr[i11])) {
                return false;
            }
        }
        return true;
    }

    final void f(int i11) {
        int length = this.f15727b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f15727b = new float[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = g(length);
        }
        this.f15727b = Arrays.copyOf(this.f15727b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        h(i11);
        return Float.valueOf(this.f15727b[i11]);
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i11 = 0; i11 < this.f15728c; i11++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f15727b[i11]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i11 = this.f15728c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f15727b[i12] == fFloatValue) {
                return i12;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        a();
        h(i11);
        float[] fArr = this.f15727b;
        float f11 = fArr[i11];
        if (i11 < this.f15728c - 1) {
            System.arraycopy(fArr, i11 + 1, fArr, i11, (r2 - i11) - 1);
        }
        this.f15728c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f15727b;
        System.arraycopy(fArr, i12, fArr, i11, this.f15728c - i12);
        this.f15728c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        h(i11);
        float[] fArr = this.f15727b;
        float f11 = fArr[i11];
        fArr[i11] = fFloatValue;
        return Float.valueOf(f11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15728c;
    }

    private va(float[] fArr, int i11, boolean z11) {
        super(z11);
        this.f15727b = fArr;
        this.f15728c = i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Float) obj).floatValue());
        return true;
    }
}
