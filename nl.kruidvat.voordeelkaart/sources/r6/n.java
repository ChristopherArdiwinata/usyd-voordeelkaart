package r6;

/* JADX INFO: compiled from: StopLogicEngine.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f64687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f64688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f64689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f64690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f64691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f64692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f64693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f64694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f64695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f64696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f64697k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f64699m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f64700n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f64701o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f64698l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f64702p = false;

    private float c(float f11) {
        this.f64702p = false;
        float f12 = this.f64690d;
        if (f11 <= f12) {
            float f13 = this.f64687a;
            return (f13 * f11) + ((((this.f64688b - f13) * f11) * f11) / (f12 * 2.0f));
        }
        int i11 = this.f64696j;
        if (i11 == 1) {
            return this.f64693g;
        }
        float f14 = f11 - f12;
        float f15 = this.f64691e;
        if (f14 < f15) {
            float f16 = this.f64693g;
            float f17 = this.f64688b;
            return f16 + (f17 * f14) + ((((this.f64689c - f17) * f14) * f14) / (f15 * 2.0f));
        }
        if (i11 == 2) {
            return this.f64694h;
        }
        float f18 = f14 - f15;
        float f19 = this.f64692f;
        if (f18 > f19) {
            this.f64702p = true;
            return this.f64695i;
        }
        float f21 = this.f64694h;
        float f22 = this.f64689c;
        return (f21 + (f22 * f18)) - (((f22 * f18) * f18) / (f19 * 2.0f));
    }

    private void f(float f11, float f12, float f13, float f14, float f15) {
        this.f64702p = false;
        this.f64695i = f12;
        if (f11 == 0.0f) {
            f11 = 1.0E-4f;
        }
        float f16 = f11 / f13;
        float f17 = (f16 * f11) / 2.0f;
        if (f11 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f12 - ((((-f11) / f13) * f11) / 2.0f)) * f13);
            if (fSqrt < f14) {
                this.f64697k = "backward accelerate, decelerate";
                this.f64696j = 2;
                this.f64687a = f11;
                this.f64688b = fSqrt;
                this.f64689c = 0.0f;
                float f18 = (fSqrt - f11) / f13;
                this.f64690d = f18;
                this.f64691e = fSqrt / f13;
                this.f64693g = ((f11 + fSqrt) * f18) / 2.0f;
                this.f64694h = f12;
                this.f64695i = f12;
                return;
            }
            this.f64697k = "backward accelerate cruse decelerate";
            this.f64696j = 3;
            this.f64687a = f11;
            this.f64688b = f14;
            this.f64689c = f14;
            float f19 = (f14 - f11) / f13;
            this.f64690d = f19;
            float f21 = f14 / f13;
            this.f64692f = f21;
            float f22 = ((f11 + f14) * f19) / 2.0f;
            float f23 = (f21 * f14) / 2.0f;
            this.f64691e = ((f12 - f22) - f23) / f14;
            this.f64693g = f22;
            this.f64694h = f12 - f23;
            this.f64695i = f12;
            return;
        }
        if (f17 >= f12) {
            this.f64697k = "hard stop";
            this.f64696j = 1;
            this.f64687a = f11;
            this.f64688b = 0.0f;
            this.f64693g = f12;
            this.f64690d = (2.0f * f12) / f11;
            return;
        }
        float f24 = f12 - f17;
        float f25 = f24 / f11;
        if (f25 + f16 < f15) {
            this.f64697k = "cruse decelerate";
            this.f64696j = 2;
            this.f64687a = f11;
            this.f64688b = f11;
            this.f64689c = 0.0f;
            this.f64693g = f24;
            this.f64694h = f12;
            this.f64690d = f25;
            this.f64691e = f16;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f13 * f12) + ((f11 * f11) / 2.0f));
        float f26 = (fSqrt2 - f11) / f13;
        this.f64690d = f26;
        float f27 = fSqrt2 / f13;
        this.f64691e = f27;
        if (fSqrt2 < f14) {
            this.f64697k = "accelerate decelerate";
            this.f64696j = 2;
            this.f64687a = f11;
            this.f64688b = fSqrt2;
            this.f64689c = 0.0f;
            this.f64690d = f26;
            this.f64691e = f27;
            this.f64693g = ((f11 + fSqrt2) * f26) / 2.0f;
            this.f64694h = f12;
            return;
        }
        this.f64697k = "accelerate cruse decelerate";
        this.f64696j = 3;
        this.f64687a = f11;
        this.f64688b = f14;
        this.f64689c = f14;
        float f28 = (f14 - f11) / f13;
        this.f64690d = f28;
        float f29 = f14 / f13;
        this.f64692f = f29;
        float f31 = ((f11 + f14) * f28) / 2.0f;
        float f32 = (f29 * f14) / 2.0f;
        this.f64691e = ((f12 - f31) - f32) / f14;
        this.f64693g = f31;
        this.f64694h = f12 - f32;
        this.f64695i = f12;
    }

    @Override // r6.m
    public float a() {
        return this.f64698l ? -e(this.f64701o) : e(this.f64701o);
    }

    @Override // r6.m
    public boolean b() {
        return a() < 1.0E-5f && Math.abs(this.f64695i - this.f64700n) < 1.0E-5f;
    }

    public void d(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f64702p = false;
        this.f64699m = f11;
        boolean z11 = f11 > f12;
        this.f64698l = z11;
        if (z11) {
            f(-f13, f11 - f12, f15, f16, f14);
        } else {
            f(f13, f12 - f11, f15, f16, f14);
        }
    }

    public float e(float f11) {
        float f12 = this.f64690d;
        if (f11 <= f12) {
            float f13 = this.f64687a;
            return f13 + (((this.f64688b - f13) * f11) / f12);
        }
        int i11 = this.f64696j;
        if (i11 == 1) {
            return 0.0f;
        }
        float f14 = f11 - f12;
        float f15 = this.f64691e;
        if (f14 < f15) {
            float f16 = this.f64688b;
            return f16 + (((this.f64689c - f16) * f14) / f15);
        }
        if (i11 == 2) {
            return 0.0f;
        }
        float f17 = f14 - f15;
        float f18 = this.f64692f;
        if (f17 >= f18) {
            return 0.0f;
        }
        float f19 = this.f64689c;
        return f19 - ((f17 * f19) / f18);
    }

    @Override // r6.m
    public float getInterpolation(float f11) {
        float fC = c(f11);
        this.f64700n = fC;
        this.f64701o = f11;
        return this.f64698l ? this.f64699m - fC : this.f64699m + fC;
    }
}
