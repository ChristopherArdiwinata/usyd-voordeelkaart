package x7;

import x7.e;

/* JADX INFO: compiled from: SpringForce.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f86214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f86215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f86217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f86218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f86219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f86220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f86221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f86222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final e.p f86223j;

    public j() {
        this.f86214a = Math.sqrt(1500.0d);
        this.f86215b = 0.5d;
        this.f86216c = false;
        this.f86222i = Double.MAX_VALUE;
        this.f86223j = new e.p();
    }

    private void d() {
        if (this.f86216c) {
            return;
        }
        if (this.f86222i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d11 = this.f86215b;
        if (d11 > 1.0d) {
            double d12 = this.f86214a;
            this.f86219f = ((-d11) * d12) + (d12 * Math.sqrt((d11 * d11) - 1.0d));
            double d13 = this.f86215b;
            double d14 = this.f86214a;
            this.f86220g = ((-d13) * d14) - (d14 * Math.sqrt((d13 * d13) - 1.0d));
        } else if (d11 >= 0.0d && d11 < 1.0d) {
            this.f86221h = this.f86214a * Math.sqrt(1.0d - (d11 * d11));
        }
        this.f86216c = true;
    }

    public float a() {
        return (float) this.f86215b;
    }

    public float b() {
        return (float) this.f86222i;
    }

    public float c() {
        double d11 = this.f86214a;
        return (float) (d11 * d11);
    }

    public boolean e(float f11, float f12) {
        return ((double) Math.abs(f12)) < this.f86218e && ((double) Math.abs(f11 - b())) < this.f86217d;
    }

    public j f(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f86215b = f11;
        this.f86216c = false;
        return this;
    }

    public j g(float f11) {
        this.f86222i = f11;
        return this;
    }

    public j h(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f86214a = Math.sqrt(f11);
        this.f86216c = false;
        return this;
    }

    void i(double d11) {
        double dAbs = Math.abs(d11);
        this.f86217d = dAbs;
        this.f86218e = dAbs * 62.5d;
    }

    e.p j(double d11, double d12, long j11) {
        double dPow;
        double dCos;
        d();
        double d13 = j11 / 1000.0d;
        double d14 = d11 - this.f86222i;
        double d15 = this.f86215b;
        if (d15 > 1.0d) {
            double d16 = this.f86220g;
            double d17 = this.f86219f;
            double d18 = d14 - (((d16 * d14) - d12) / (d16 - d17));
            double d19 = ((d14 * d16) - d12) / (d16 - d17);
            dPow = (Math.pow(2.718281828459045d, d16 * d13) * d18) + (Math.pow(2.718281828459045d, this.f86219f * d13) * d19);
            double d21 = this.f86220g;
            double dPow2 = d18 * d21 * Math.pow(2.718281828459045d, d21 * d13);
            double d22 = this.f86219f;
            dCos = dPow2 + (d19 * d22 * Math.pow(2.718281828459045d, d22 * d13));
        } else if (d15 == 1.0d) {
            double d23 = this.f86214a;
            double d24 = d12 + (d23 * d14);
            double d25 = d14 + (d24 * d13);
            dPow = Math.pow(2.718281828459045d, (-d23) * d13) * d25;
            double dPow3 = d25 * Math.pow(2.718281828459045d, (-this.f86214a) * d13);
            double d26 = this.f86214a;
            dCos = (d24 * Math.pow(2.718281828459045d, (-d26) * d13)) + (dPow3 * (-d26));
        } else {
            double d27 = 1.0d / this.f86221h;
            double d28 = this.f86214a;
            double d29 = d27 * ((d15 * d28 * d14) + d12);
            dPow = Math.pow(2.718281828459045d, (-d15) * d28 * d13) * ((Math.cos(this.f86221h * d13) * d14) + (Math.sin(this.f86221h * d13) * d29));
            double d31 = this.f86214a;
            double d32 = this.f86215b;
            double dPow4 = Math.pow(2.718281828459045d, (-d32) * d31 * d13);
            double d33 = this.f86221h;
            double dSin = (-d33) * d14 * Math.sin(d33 * d13);
            double d34 = this.f86221h;
            dCos = ((-d31) * dPow * d32) + (dPow4 * (dSin + (d29 * d34 * Math.cos(d34 * d13))));
        }
        e.p pVar = this.f86223j;
        pVar.f86210a = (float) (dPow + this.f86222i);
        pVar.f86211b = (float) dCos;
        return pVar;
    }

    public j(float f11) {
        this.f86214a = Math.sqrt(1500.0d);
        this.f86215b = 0.5d;
        this.f86216c = false;
        this.f86222i = Double.MAX_VALUE;
        this.f86223j = new e.p();
        this.f86222i = f11;
    }
}
