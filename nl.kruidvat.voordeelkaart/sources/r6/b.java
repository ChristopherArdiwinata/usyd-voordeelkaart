package r6;

/* JADX INFO: compiled from: CurveFit.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: CurveFit.java */
    static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f64609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double[] f64610b;

        a(double d11, double[] dArr) {
            this.f64609a = d11;
            this.f64610b = dArr;
        }

        @Override // r6.b
        public double c(double d11, int i11) {
            return this.f64610b[i11];
        }

        @Override // r6.b
        public void d(double d11, double[] dArr) {
            double[] dArr2 = this.f64610b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // r6.b
        public void e(double d11, float[] fArr) {
            int i11 = 0;
            while (true) {
                double[] dArr = this.f64610b;
                if (i11 >= dArr.length) {
                    return;
                }
                fArr[i11] = (float) dArr[i11];
                i11++;
            }
        }

        @Override // r6.b
        public void f(double d11, double[] dArr) {
            for (int i11 = 0; i11 < this.f64610b.length; i11++) {
                dArr[i11] = 0.0d;
            }
        }

        @Override // r6.b
        public double[] g() {
            return new double[]{this.f64609a};
        }
    }

    public static b a(int i11, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i11 = 2;
        }
        return i11 != 0 ? i11 != 2 ? new f(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new g(dArr, dArr2);
    }

    public static b b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new r6.a(iArr, dArr, dArr2);
    }

    public abstract double c(double d11, int i11);

    public abstract void d(double d11, double[] dArr);

    public abstract void e(double d11, float[] fArr);

    public abstract void f(double d11, double[] dArr);

    public abstract double[] g();
}
