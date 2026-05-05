package r6;

/* JADX INFO: compiled from: SpringStopEngine.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f64677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f64678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f64679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f64680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f64681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f64682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f64683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f64684j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f64675a = 0.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f64676b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64685k = 0;

    private void c(double d11) {
        if (d11 <= 0.0d) {
            return;
        }
        double d12 = this.f64677c;
        double d13 = this.f64675a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d12 / ((double) this.f64683i)) * d11) * 4.0d)) + 1.0d);
        double d14 = d11 / ((double) iSqrt);
        int i11 = 0;
        while (i11 < iSqrt) {
            float f11 = this.f64681g;
            double d15 = this.f64678d;
            float f12 = this.f64682h;
            double d16 = d12;
            double d17 = ((-d12) * (((double) f11) - d15)) - (((double) f12) * d13);
            float f13 = this.f64683i;
            double d18 = d13;
            double d19 = ((double) f12) + (((d17 / ((double) f13)) * d14) / 2.0d);
            double d21 = ((((-((((double) f11) + ((d14 * d19) / 2.0d)) - d15)) * d16) - (d19 * d18)) / ((double) f13)) * d14;
            double d22 = ((double) f12) + (d21 / 2.0d);
            float f14 = f12 + ((float) d21);
            this.f64682h = f14;
            float f15 = f11 + ((float) (d22 * d14));
            this.f64681g = f15;
            int i12 = this.f64685k;
            if (i12 > 0) {
                if (f15 < 0.0f && (i12 & 1) == 1) {
                    this.f64681g = -f15;
                    this.f64682h = -f14;
                }
                float f16 = this.f64681g;
                if (f16 > 1.0f && (i12 & 2) == 2) {
                    this.f64681g = 2.0f - f16;
                    this.f64682h = -this.f64682h;
                }
            }
            i11++;
            d12 = d16;
            d13 = d18;
        }
    }

    @Override // r6.m
    public float a() {
        return 0.0f;
    }

    @Override // r6.m
    public boolean b() {
        double d11 = ((double) this.f64681g) - this.f64678d;
        double d12 = this.f64677c;
        double d13 = this.f64682h;
        return Math.sqrt((((d13 * d13) * ((double) this.f64683i)) + ((d12 * d11) * d11)) / d12) <= ((double) this.f64684j);
    }

    public void d(float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i11) {
        this.f64678d = f12;
        this.f64675a = f16;
        this.f64676b = false;
        this.f64681g = f11;
        this.f64679e = f13;
        this.f64677c = f15;
        this.f64683i = f14;
        this.f64684j = f17;
        this.f64685k = i11;
        this.f64680f = 0.0f;
    }

    @Override // r6.m
    public float getInterpolation(float f11) {
        c(f11 - this.f64680f);
        this.f64680f = f11;
        if (b()) {
            this.f64681g = (float) this.f64678d;
        }
        return this.f64681g;
    }
}
