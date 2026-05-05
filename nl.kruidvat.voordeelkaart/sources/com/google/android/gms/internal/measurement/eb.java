package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class eb extends r9 implements RandomAccess, kb, qc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f15344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final eb f15345e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f15346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15347c;

    static {
        int[] iArr = new int[0];
        f15344d = iArr;
        f15345e = new eb(iArr, 0, false);
    }

    eb() {
        this(f15344d, 0, true);
    }

    public static eb b() {
        return f15345e;
    }

    private static int g(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    private final void h(int i11) {
        if (i11 < 0 || i11 >= this.f15347c) {
            throw new IndexOutOfBoundsException(i(i11));
        }
    }

    private final String i(int i11) {
        return t9.a(this.f15347c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i11 < 0 || i11 > (i12 = this.f15347c)) {
            throw new IndexOutOfBoundsException(i(i11));
        }
        int i13 = i11 + 1;
        int[] iArr = this.f15346b;
        int length = iArr.length;
        if (i12 < length) {
            System.arraycopy(iArr, i11, iArr, i13, i12 - i11);
        } else {
            int[] iArr2 = new int[g(length)];
            System.arraycopy(this.f15346b, 0, iArr2, 0, i11);
            System.arraycopy(this.f15346b, i11, iArr2, i13, this.f15347c - i11);
            this.f15346b = iArr2;
        }
        this.f15346b[i11] = iIntValue;
        this.f15347c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = nb.f15561b;
        collection.getClass();
        if (!(collection instanceof eb)) {
            return super.addAll(collection);
        }
        eb ebVar = (eb) collection;
        int i11 = ebVar.f15347c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f15347c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        int[] iArr = this.f15346b;
        if (i13 > iArr.length) {
            this.f15346b = Arrays.copyOf(iArr, i13);
        }
        System.arraycopy(ebVar.f15346b, 0, this.f15346b, this.f15347c, ebVar.f15347c);
        this.f15347c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i11) {
        h(i11);
        return this.f15346b[i11];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i11) {
        a();
        int i12 = this.f15347c;
        int length = this.f15346b.length;
        if (i12 == length) {
            int[] iArr = new int[g(length)];
            System.arraycopy(this.f15346b, 0, iArr, 0, this.f15347c);
            this.f15346b = iArr;
        }
        int[] iArr2 = this.f15346b;
        int i13 = this.f15347c;
        this.f15347c = i13 + 1;
        iArr2[i13] = i11;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb)) {
            return super.equals(obj);
        }
        eb ebVar = (eb) obj;
        if (this.f15347c != ebVar.f15347c) {
            return false;
        }
        int[] iArr = ebVar.f15346b;
        for (int i11 = 0; i11 < this.f15347c; i11++) {
            if (this.f15346b[i11] != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    final void f(int i11) {
        int length = this.f15346b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f15346b = new int[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = g(length);
        }
        this.f15346b = Arrays.copyOf(this.f15346b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        h(i11);
        return Integer.valueOf(this.f15346b[i11]);
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f15347c; i12++) {
            i11 = (i11 * 31) + this.f15346b[i12];
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i11 = this.f15347c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f15346b[i12] == iIntValue) {
                return i12;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.r9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        a();
        h(i11);
        int[] iArr = this.f15346b;
        int i12 = iArr[i11];
        if (i11 < this.f15347c - 1) {
            System.arraycopy(iArr, i11 + 1, iArr, i11, (r2 - i11) - 1);
        }
        this.f15347c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i11, int i12) {
        a();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f15346b;
        System.arraycopy(iArr, i12, iArr, i11, this.f15347c - i12);
        this.f15347c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        h(i11);
        int[] iArr = this.f15346b;
        int i12 = iArr[i11];
        iArr[i11] = iIntValue;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15347c;
    }

    @Override // com.google.android.gms.internal.measurement.mb
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final kb i0(int i11) {
        if (i11 >= this.f15347c) {
            return new eb(i11 == 0 ? f15344d : Arrays.copyOf(this.f15346b, i11), this.f15347c, true);
        }
        throw new IllegalArgumentException();
    }

    private eb(int[] iArr, int i11, boolean z11) {
        super(z11);
        this.f15346b = iArr;
        this.f15347c = i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Integer) obj).intValue());
        return true;
    }
}
