package gy;

import java.util.Arrays;

/* JADX INFO: compiled from: BitMatrix.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f33051d;

    public b(int i11) {
        this(i11, i11);
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f33049b * (this.f33048a + 1));
        for (int i11 = 0; i11 < this.f33049b; i11++) {
            for (int i12 = 0; i12 < this.f33048a; i12++) {
                sb2.append(d(i12, i11) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public void b() {
        int length = this.f33051d.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f33051d[i11] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f33048a, this.f33049b, this.f33050c, (int[]) this.f33051d.clone());
    }

    public boolean d(int i11, int i12) {
        return ((this.f33051d[(i12 * this.f33050c) + (i11 / 32)] >>> (i11 & 31)) & 1) != 0;
    }

    public int e() {
        return this.f33049b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f33048a == bVar.f33048a && this.f33049b == bVar.f33049b && this.f33050c == bVar.f33050c && Arrays.equals(this.f33051d, bVar.f33051d);
    }

    public int hashCode() {
        int i11 = this.f33048a;
        return (((((((i11 * 31) + i11) * 31) + this.f33049b) * 31) + this.f33050c) * 31) + Arrays.hashCode(this.f33051d);
    }

    public int i() {
        return this.f33048a;
    }

    public void j(int i11, int i12) {
        int i13 = (i12 * this.f33050c) + (i11 / 32);
        int[] iArr = this.f33051d;
        iArr[i13] = (1 << (i11 & 31)) | iArr[i13];
    }

    public void k(int i11, int i12, int i13, int i14) {
        if (i12 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i14 <= 0 || i13 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i15 = i13 + i11;
        int i16 = i14 + i12;
        if (i16 > this.f33049b || i15 > this.f33048a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i12 < i16) {
            int i17 = this.f33050c * i12;
            for (int i18 = i11; i18 < i15; i18++) {
                int[] iArr = this.f33051d;
                int i19 = (i18 / 32) + i17;
                iArr[i19] = iArr[i19] | (1 << (i18 & 31));
            }
            i12++;
        }
    }

    public String l(String str, String str2) {
        return a(str, str2, "\n");
    }

    public String toString() {
        return l("X ", "  ");
    }

    public b(int i11, int i12) {
        if (i11 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f33048a = i11;
        this.f33049b = i12;
        int i13 = (i11 + 31) / 32;
        this.f33050c = i13;
        this.f33051d = new int[i13 * i12];
    }

    private b(int i11, int i12, int i13, int[] iArr) {
        this.f33048a = i11;
        this.f33049b = i12;
        this.f33050c = i13;
        this.f33051d = iArr;
    }
}
