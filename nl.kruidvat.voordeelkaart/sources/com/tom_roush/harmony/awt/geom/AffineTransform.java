package com.tom_roush.harmony.awt.geom;

import android.graphics.PointF;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class AffineTransform implements Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f21632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f21633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f21634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f21635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f21636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    double f21637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient int f21638g;

    public class NoninvertibleTransformException extends Exception {
    }

    public AffineTransform() {
        this.f21638g = 0;
        this.f21635d = 1.0d;
        this.f21632a = 1.0d;
        this.f21637f = 0.0d;
        this.f21636e = 0.0d;
        this.f21634c = 0.0d;
        this.f21633b = 0.0d;
    }

    public static AffineTransform b(double d11, double d12) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.i(d11, d12);
        return affineTransform;
    }

    public static AffineTransform c(double d11, double d12) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.j(d11, d12);
        return affineTransform;
    }

    public void a(AffineTransform affineTransform) {
        l(d(affineTransform, this));
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    AffineTransform d(AffineTransform affineTransform, AffineTransform affineTransform2) {
        double d11 = affineTransform.f21632a;
        double d12 = affineTransform2.f21632a;
        double d13 = affineTransform.f21633b;
        double d14 = affineTransform2.f21634c;
        double d15 = (d11 * d12) + (d13 * d14);
        double d16 = affineTransform2.f21633b;
        double d17 = affineTransform2.f21635d;
        double d18 = (d11 * d16) + (d13 * d17);
        double d19 = affineTransform.f21634c;
        double d21 = d19 * d12;
        double d22 = affineTransform.f21635d;
        double d23 = d21 + (d22 * d14);
        double d24 = (d19 * d16) + (d22 * d17);
        double d25 = affineTransform.f21636e;
        double d26 = d12 * d25;
        double d27 = affineTransform.f21637f;
        return new AffineTransform(d15, d18, d23, d24, d26 + (d14 * d27) + affineTransform2.f21636e, (d25 * d16) + (d27 * d17) + affineTransform2.f21637f);
    }

    public void e(double d11, double d12) {
        a(b(d11, d12));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AffineTransform) {
            AffineTransform affineTransform = (AffineTransform) obj;
            if (this.f21632a == affineTransform.f21632a && this.f21634c == affineTransform.f21634c && this.f21636e == affineTransform.f21636e && this.f21633b == affineTransform.f21633b && this.f21635d == affineTransform.f21635d && this.f21637f == affineTransform.f21637f) {
                return true;
            }
        }
        return false;
    }

    public void i(double d11, double d12) {
        this.f21632a = d11;
        this.f21635d = d12;
        this.f21637f = 0.0d;
        this.f21636e = 0.0d;
        this.f21634c = 0.0d;
        this.f21633b = 0.0d;
        if (d11 == 1.0d && d12 == 1.0d) {
            this.f21638g = 0;
        } else {
            this.f21638g = -1;
        }
    }

    public void j(double d11, double d12) {
        this.f21635d = 1.0d;
        this.f21632a = 1.0d;
        this.f21633b = 0.0d;
        this.f21634c = 0.0d;
        this.f21636e = d11;
        this.f21637f = d12;
        if (d11 == 0.0d && d12 == 0.0d) {
            this.f21638g = 0;
        } else {
            this.f21638g = 1;
        }
    }

    public void k(double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f21638g = -1;
        this.f21632a = d11;
        this.f21633b = d12;
        this.f21634c = d13;
        this.f21635d = d14;
        this.f21636e = d15;
        this.f21637f = d16;
    }

    public void l(AffineTransform affineTransform) {
        this.f21638g = affineTransform.f21638g;
        k(affineTransform.f21632a, affineTransform.f21633b, affineTransform.f21634c, affineTransform.f21635d, affineTransform.f21636e, affineTransform.f21637f);
    }

    public PointF m(PointF pointF, PointF pointF2) {
        float f11 = pointF.x;
        double d11 = ((double) f11) * this.f21632a;
        float f12 = pointF.y;
        pointF2.set((float) (d11 + (((double) f12) * this.f21634c) + this.f21636e), (float) ((((double) f11) * this.f21633b) + (((double) f12) * this.f21635d) + this.f21637f));
        return pointF2;
    }

    public void n(float[] fArr, int i11, float[] fArr2, int i12, int i13) {
        int i14;
        int i15;
        int i16 = 2;
        if (fArr == fArr2 && i11 < i12 && i12 < (i15 = i11 + (i14 = i13 * 2))) {
            i11 = i15 - 2;
            i12 = (i12 + i14) - 2;
            i16 = -2;
        }
        while (true) {
            i13--;
            if (i13 < 0) {
                return;
            }
            double d11 = fArr[i11];
            double d12 = fArr[i11 + 1];
            fArr2[i12] = (float) ((this.f21632a * d11) + (this.f21634c * d12) + this.f21636e);
            fArr2[i12 + 1] = (float) ((d11 * this.f21633b) + (d12 * this.f21635d) + this.f21637f);
            i11 += i16;
            i12 += i16;
        }
    }

    public String toString() {
        return getClass().getName() + "[[" + this.f21632a + ", " + this.f21634c + ", " + this.f21636e + "], [" + this.f21633b + ", " + this.f21635d + ", " + this.f21637f + "]]";
    }

    public AffineTransform(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f21638g = -1;
        this.f21632a = f11;
        this.f21633b = f12;
        this.f21634c = f13;
        this.f21635d = f14;
        this.f21636e = f15;
        this.f21637f = f16;
    }

    public AffineTransform(double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f21638g = -1;
        this.f21632a = d11;
        this.f21633b = d12;
        this.f21634c = d13;
        this.f21635d = d14;
        this.f21636e = d15;
        this.f21637f = d16;
    }
}
