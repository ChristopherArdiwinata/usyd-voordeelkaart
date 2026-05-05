package qm;

import java.util.Arrays;

/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f63392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f63393b;

    public d(float[] fArr, int[] iArr) {
        this.f63392a = fArr;
        this.f63393b = iArr;
    }

    private void a(d dVar) {
        int i11 = 0;
        while (true) {
            int[] iArr = dVar.f63393b;
            if (i11 >= iArr.length) {
                return;
            }
            this.f63392a[i11] = dVar.f63392a[i11];
            this.f63393b[i11] = iArr[i11];
            i11++;
        }
    }

    private int c(float f11) {
        int iBinarySearch = Arrays.binarySearch(this.f63392a, f11);
        if (iBinarySearch >= 0) {
            return this.f63393b[iBinarySearch];
        }
        int i11 = -(iBinarySearch + 1);
        if (i11 == 0) {
            return this.f63393b[0];
        }
        int[] iArr = this.f63393b;
        if (i11 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f63392a;
        int i12 = i11 - 1;
        float f12 = fArr[i12];
        return vm.c.c((f11 - f12) / (fArr[i11] - f12), iArr[i12], iArr[i11]);
    }

    public d b(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            iArr[i11] = c(fArr[i11]);
        }
        return new d(fArr, iArr);
    }

    public int[] d() {
        return this.f63393b;
    }

    public float[] e() {
        return this.f63392a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            d dVar = (d) obj;
            if (Arrays.equals(this.f63392a, dVar.f63392a) && Arrays.equals(this.f63393b, dVar.f63393b)) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.f63393b.length;
    }

    public void g(d dVar, d dVar2, float f11) {
        int[] iArr;
        if (dVar.equals(dVar2)) {
            a(dVar);
            return;
        }
        if (f11 <= 0.0f) {
            a(dVar);
            return;
        }
        if (f11 >= 1.0f) {
            a(dVar2);
            return;
        }
        if (dVar.f63393b.length != dVar2.f63393b.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + dVar.f63393b.length + " vs " + dVar2.f63393b.length + ")");
        }
        int i11 = 0;
        while (true) {
            iArr = dVar.f63393b;
            if (i11 >= iArr.length) {
                break;
            }
            this.f63392a[i11] = vm.j.i(dVar.f63392a[i11], dVar2.f63392a[i11], f11);
            this.f63393b[i11] = vm.c.c(f11, dVar.f63393b[i11], dVar2.f63393b[i11]);
            i11++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.f63392a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = dVar.f63393b;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.f63393b;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f63392a) * 31) + Arrays.hashCode(this.f63393b);
    }
}
