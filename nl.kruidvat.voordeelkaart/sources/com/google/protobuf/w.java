package com.google.protobuf;

import com.google.protobuf.b0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class w extends c<Float> implements b0.f, RandomAccess, f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w f20501d = new w(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f20502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20503c;

    w() {
        this(new float[10], 0, true);
    }

    private void d(int i11, float f11) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f20503c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        float[] fArr = this.f20502b;
        if (i12 < fArr.length) {
            System.arraycopy(fArr, i11, fArr, i11 + 1, i12 - i11);
        } else {
            float[] fArr2 = new float[((i12 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i11);
            System.arraycopy(this.f20502b, i11, fArr2, i11 + 1, this.f20503c - i11);
            this.f20502b = fArr2;
        }
        this.f20502b[i11] = f11;
        this.f20503c++;
        ((AbstractList) this).modCount++;
    }

    private void f(int i11) {
        if (i11 < 0 || i11 >= this.f20503c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private String h(int i11) {
        return "Index:" + i11 + ", Size:" + this.f20503c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        a();
        b0.a(collection);
        if (!(collection instanceof w)) {
            return super.addAll(collection);
        }
        w wVar = (w) collection;
        int i11 = wVar.f20503c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f20503c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        float[] fArr = this.f20502b;
        if (i13 > fArr.length) {
            this.f20502b = Arrays.copyOf(fArr, i13);
        }
        System.arraycopy(wVar.f20502b, 0, this.f20502b, this.f20503c, wVar.f20503c);
        this.f20503c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addFloat(float f11) {
        a();
        int i11 = this.f20503c;
        float[] fArr = this.f20502b;
        if (i11 == fArr.length) {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i11);
            this.f20502b = fArr2;
        }
        float[] fArr3 = this.f20502b;
        int i12 = this.f20503c;
        this.f20503c = i12 + 1;
        fArr3[i12] = f11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Float f11) {
        d(i11, f11.floatValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f11) {
        addFloat(f11.floatValue());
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
        if (!(obj instanceof w)) {
            return super.equals(obj);
        }
        w wVar = (w) obj;
        if (this.f20503c != wVar.f20503c) {
            return false;
        }
        float[] fArr = wVar.f20502b;
        for (int i11 = 0; i11 < this.f20503c; i11++) {
            if (Float.floatToIntBits(this.f20502b[i11]) != Float.floatToIntBits(fArr[i11])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Float get(int i11) {
        return Float.valueOf(getFloat(i11));
    }

    public float getFloat(int i11) {
        f(i11);
        return this.f20502b[i11];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i11 = 0; i11 < this.f20503c; i11++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f20502b[i11]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.protobuf.b0.i, com.google.protobuf.b0.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b0.f mutableCopyWithCapacity2(int i11) {
        if (i11 >= this.f20503c) {
            return new w(Arrays.copyOf(this.f20502b, i11), this.f20503c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f20502b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Float remove(int i11) {
        a();
        f(i11);
        float[] fArr = this.f20502b;
        float f11 = fArr[i11];
        if (i11 < this.f20503c - 1) {
            System.arraycopy(fArr, i11 + 1, fArr, i11, (r2 - i11) - 1);
        }
        this.f20503c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Float set(int i11, Float f11) {
        return Float.valueOf(setFloat(i11, f11.floatValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f20502b;
        System.arraycopy(fArr, i12, fArr, i11, this.f20503c - i12);
        this.f20503c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public float setFloat(int i11, float f11) {
        a();
        f(i11);
        float[] fArr = this.f20502b;
        float f12 = fArr[i11];
        fArr[i11] = f11;
        return f12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20503c;
    }

    private w(float[] fArr, int i11, boolean z11) {
        super(z11);
        this.f20502b = fArr;
        this.f20503c = i11;
    }
}
