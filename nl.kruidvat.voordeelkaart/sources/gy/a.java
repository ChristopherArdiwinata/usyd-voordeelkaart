package gy;

import com.modiface.mfecommon.utils.h;
import java.util.Arrays;

/* JADX INFO: compiled from: BitArray.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f33046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33047b;

    public a() {
        this.f33047b = 0;
        this.f33046a = new int[1];
    }

    private void e(int i11) {
        if (i11 > (this.f33046a.length << 5)) {
            int[] iArrL = l(i11);
            int[] iArr = this.f33046a;
            System.arraycopy(iArr, 0, iArrL, 0, iArr.length);
            this.f33046a = iArrL;
        }
    }

    private static int[] l(int i11) {
        return new int[(i11 + 31) / 32];
    }

    public void a(boolean z11) {
        e(this.f33047b + 1);
        if (z11) {
            int[] iArr = this.f33046a;
            int i11 = this.f33047b;
            int i12 = i11 / 32;
            iArr[i12] = (1 << (i11 & 31)) | iArr[i12];
        }
        this.f33047b++;
    }

    public void b(a aVar) {
        int i11 = aVar.f33047b;
        e(this.f33047b + i11);
        for (int i12 = 0; i12 < i11; i12++) {
            a(aVar.i(i12));
        }
    }

    public void c(int i11, int i12) {
        if (i12 < 0 || i12 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        e(this.f33047b + i12);
        while (i12 > 0) {
            boolean z11 = true;
            if (((i11 >> (i12 - 1)) & 1) != 1) {
                z11 = false;
            }
            a(z11);
            i12--;
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f33046a.clone(), this.f33047b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33047b == aVar.f33047b && Arrays.equals(this.f33046a, aVar.f33046a);
    }

    public int hashCode() {
        return (this.f33047b * 31) + Arrays.hashCode(this.f33046a);
    }

    public boolean i(int i11) {
        return ((1 << (i11 & 31)) & this.f33046a[i11 / 32]) != 0;
    }

    public int j() {
        return this.f33047b;
    }

    public int k() {
        return (this.f33047b + 7) / 8;
    }

    public void m(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < 8; i16++) {
                if (i(i11)) {
                    i15 |= 1 << (7 - i16);
                }
                i11++;
            }
            bArr[i12 + i14] = (byte) i15;
        }
    }

    public void n(a aVar) {
        if (this.f33047b != aVar.f33047b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i11 = 0;
        while (true) {
            int[] iArr = this.f33046a;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = iArr[i11] ^ aVar.f33046a[i11];
            i11++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.f33047b);
        for (int i11 = 0; i11 < this.f33047b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(i(i11) ? 'X' : h.f20778d);
        }
        return sb2.toString();
    }

    a(int[] iArr, int i11) {
        this.f33046a = iArr;
        this.f33047b = i11;
    }
}
