package r6;

import java.util.Arrays;

/* JADX INFO: compiled from: Oscillator.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double[] f64662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f64663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f64664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f64665f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float[] f64660a = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double[] f64661b = new double[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double f64666g = 6.283185307179586d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f64667h = false;

    public void a(double d11, float f11) {
        int length = this.f64660a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f64661b, d11);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f64661b = Arrays.copyOf(this.f64661b, length);
        this.f64660a = Arrays.copyOf(this.f64660a, length);
        this.f64662c = new double[length];
        double[] dArr = this.f64661b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f64661b[iBinarySearch] = d11;
        this.f64660a[iBinarySearch] = f11;
        this.f64667h = false;
    }

    double b(double d11) {
        if (d11 <= 0.0d) {
            return 0.0d;
        }
        if (d11 >= 1.0d) {
            return 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f64661b, d11);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        float[] fArr = this.f64660a;
        float f11 = fArr[iBinarySearch];
        int i11 = iBinarySearch - 1;
        float f12 = fArr[i11];
        double d12 = f11 - f12;
        double[] dArr = this.f64661b;
        double d13 = dArr[iBinarySearch];
        double d14 = dArr[i11];
        double d15 = d12 / (d13 - d14);
        return this.f64662c[i11] + ((((double) f12) - (d15 * d14)) * (d11 - d14)) + ((d15 * ((d11 * d11) - (d14 * d14))) / 2.0d);
    }

    public double c(double d11, double d12) {
        double dAbs;
        double dB = b(d11) + d12;
        switch (this.f64665f) {
            case 1:
                return Math.signum(0.5d - (dB % 1.0d));
            case 2:
                dAbs = Math.abs((((dB * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dB * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dB * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f64666g * (d12 + dB));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dB * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.f64664e.c(dB % 1.0d, 0);
            default:
                return Math.sin(this.f64666g * dB);
        }
        return 1.0d - dAbs;
    }

    public void d() {
        double d11 = 0.0d;
        int i11 = 0;
        while (true) {
            float[] fArr = this.f64660a;
            if (i11 >= fArr.length) {
                break;
            }
            d11 += (double) fArr[i11];
            i11++;
        }
        double d12 = 0.0d;
        int i12 = 1;
        while (true) {
            float[] fArr2 = this.f64660a;
            if (i12 >= fArr2.length) {
                break;
            }
            int i13 = i12 - 1;
            float f11 = (fArr2[i13] + fArr2[i12]) / 2.0f;
            double[] dArr = this.f64661b;
            d12 += (dArr[i12] - dArr[i13]) * ((double) f11);
            i12++;
        }
        int i14 = 0;
        while (true) {
            float[] fArr3 = this.f64660a;
            if (i14 >= fArr3.length) {
                break;
            }
            fArr3[i14] = fArr3[i14] * ((float) (d11 / d12));
            i14++;
        }
        this.f64662c[0] = 0.0d;
        int i15 = 1;
        while (true) {
            float[] fArr4 = this.f64660a;
            if (i15 >= fArr4.length) {
                this.f64667h = true;
                return;
            }
            int i16 = i15 - 1;
            float f12 = (fArr4[i16] + fArr4[i15]) / 2.0f;
            double[] dArr2 = this.f64661b;
            double d13 = dArr2[i15] - dArr2[i16];
            double[] dArr3 = this.f64662c;
            dArr3[i15] = dArr3[i16] + (d13 * ((double) f12));
            i15++;
        }
    }

    public void e(int i11, String str) {
        this.f64665f = i11;
        this.f64663d = str;
        if (str != null) {
            this.f64664e = g.h(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f64661b) + " period=" + Arrays.toString(this.f64660a);
    }
}
