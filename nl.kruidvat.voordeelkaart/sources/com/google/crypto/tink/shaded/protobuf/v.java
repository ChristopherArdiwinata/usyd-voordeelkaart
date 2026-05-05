package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.z;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
final class v extends c<Float> implements z.f, RandomAccess, y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v f18918d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f18919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18920c;

    static {
        v vVar = new v(new float[0], 0);
        f18918d = vVar;
        vVar.makeImmutable();
    }

    v() {
        this(new float[10], 0);
    }

    private void d(int i11, float f11) {
        int i12;
        a();
        if (i11 < 0 || i11 > (i12 = this.f18920c)) {
            throw new IndexOutOfBoundsException(h(i11));
        }
        float[] fArr = this.f18919b;
        if (i12 < fArr.length) {
            System.arraycopy(fArr, i11, fArr, i11 + 1, i12 - i11);
        } else {
            float[] fArr2 = new float[((i12 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i11);
            System.arraycopy(this.f18919b, i11, fArr2, i11 + 1, this.f18920c - i11);
            this.f18919b = fArr2;
        }
        this.f18919b[i11] = f11;
        this.f18920c++;
        ((AbstractList) this).modCount++;
    }

    private void f(int i11) {
        if (i11 < 0 || i11 >= this.f18920c) {
            throw new IndexOutOfBoundsException(h(i11));
        }
    }

    private String h(int i11) {
        return "Index:" + i11 + ", Size:" + this.f18920c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        a();
        z.a(collection);
        if (!(collection instanceof v)) {
            return super.addAll(collection);
        }
        v vVar = (v) collection;
        int i11 = vVar.f18920c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f18920c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        float[] fArr = this.f18919b;
        if (i13 > fArr.length) {
            this.f18919b = Arrays.copyOf(fArr, i13);
        }
        System.arraycopy(vVar.f18919b, 0, this.f18919b, this.f18920c, vVar.f18920c);
        this.f18920c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addFloat(float f11) {
        a();
        int i11 = this.f18920c;
        float[] fArr = this.f18919b;
        if (i11 == fArr.length) {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i11);
            this.f18919b = fArr2;
        }
        float[] fArr3 = this.f18919b;
        int i12 = this.f18920c;
        this.f18920c = i12 + 1;
        fArr3[i12] = f11;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Float f11) {
        d(i11, f11.floatValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f11) {
        addFloat(f11.floatValue());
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
        if (!(obj instanceof v)) {
            return super.equals(obj);
        }
        v vVar = (v) obj;
        if (this.f18920c != vVar.f18920c) {
            return false;
        }
        float[] fArr = vVar.f18919b;
        for (int i11 = 0; i11 < this.f18920c; i11++) {
            if (Float.floatToIntBits(this.f18919b[i11]) != Float.floatToIntBits(fArr[i11])) {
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
        return this.f18919b[i11];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i11 = 0; i11 < this.f18920c; i11++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f18919b[i11]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public z.f mutableCopyWithCapacity(int i11) {
        if (i11 >= this.f18920c) {
            return new v(Arrays.copyOf(this.f18919b, i11), this.f18920c);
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
            if (this.f18919b[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Float remove(int i11) {
        a();
        f(i11);
        float[] fArr = this.f18919b;
        float f11 = fArr[i11];
        if (i11 < this.f18920c - 1) {
            System.arraycopy(fArr, i11 + 1, fArr, i11, (r2 - i11) - 1);
        }
        this.f18920c--;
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
        float[] fArr = this.f18919b;
        System.arraycopy(fArr, i12, fArr, i11, this.f18920c - i12);
        this.f18920c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    public float setFloat(int i11, float f11) {
        a();
        f(i11);
        float[] fArr = this.f18919b;
        float f12 = fArr[i11];
        fArr[i11] = f11;
        return f12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18920c;
    }

    private v(float[] fArr, int i11) {
        this.f18919b = fArr;
        this.f18920c = i11;
    }
}
