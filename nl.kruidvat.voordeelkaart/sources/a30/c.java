package a30;

import android.graphics.PointF;
import com.tom_roush.harmony.awt.geom.AffineTransform;
import g20.k;
import java.util.Arrays;

/* JADX INFO: compiled from: Matrix.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f573a;

    public c() {
        this.f573a = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static c b(c cVar, c cVar2) {
        return cVar2.s(cVar);
    }

    public static c e(g20.b bVar) {
        if (!(bVar instanceof g20.a)) {
            return new c();
        }
        g20.a aVar = (g20.a) bVar;
        if (aVar.size() < 6) {
            return new c();
        }
        for (int i11 = 0; i11 < 6; i11++) {
            if (!(aVar.R1(i11) instanceof k)) {
                return new c();
            }
        }
        return new c(aVar);
    }

    public static c o(float f11, float f12) {
        return new c(1.0f, 0.0f, 0.0f, 1.0f, f11, f12);
    }

    private static boolean r(float f11) {
        return Math.abs(f11) <= Float.MAX_VALUE;
    }

    private void u(float[] fArr, float[] fArr2, float[] fArr3) {
        float f11 = fArr[0] * fArr2[0];
        float f12 = fArr[1];
        float f13 = fArr2[3];
        float f14 = fArr[2];
        float f15 = fArr2[6];
        fArr3[0] = f11 + (f12 * f13) + (f14 * f15);
        float f16 = fArr[0];
        float f17 = fArr2[1] * f16;
        float f18 = fArr2[4];
        float f19 = fArr2[7];
        fArr3[1] = f17 + (f12 * f18) + (f14 * f19);
        float f21 = f16 * fArr2[2];
        float f22 = fArr[1];
        float f23 = fArr2[5];
        float f24 = fArr2[8];
        fArr3[2] = f21 + (f22 * f23) + (f14 * f24);
        float f25 = fArr[3];
        float f26 = fArr2[0];
        float f27 = fArr[4];
        float f28 = (f25 * f26) + (f13 * f27);
        float f29 = fArr[5];
        fArr3[3] = f28 + (f29 * f15);
        float f31 = fArr[3];
        float f32 = fArr2[1];
        fArr3[4] = (f31 * f32) + (f27 * f18) + (f29 * f19);
        float f33 = fArr2[2];
        fArr3[5] = (f31 * f33) + (fArr[4] * f23) + (f29 * f24);
        float f34 = fArr[6] * f26;
        float f35 = fArr[7];
        float f36 = f34 + (fArr2[3] * f35);
        float f37 = fArr[8];
        fArr3[6] = f36 + (f15 * f37);
        float f38 = fArr[6];
        fArr3[7] = (f32 * f38) + (f35 * fArr2[4]) + (f19 * f37);
        fArr3[8] = (f38 * f33) + (fArr[7] * fArr2[5]) + (f37 * f24);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c clone() {
        return new c((float[]) this.f573a.clone());
    }

    public void c(c cVar) {
        cVar.t(this, this);
    }

    public AffineTransform d() {
        float[] fArr = this.f573a;
        return new AffineTransform(fArr[0], fArr[1], fArr[3], fArr[4], fArr[6], fArr[7]);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            return Arrays.equals(this.f573a, ((c) obj).f573a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f573a);
    }

    public float i() {
        return this.f573a[0];
    }

    public float j() {
        return this.f573a[4];
    }

    public float k() {
        float[] fArr = this.f573a;
        return fArr[1] != 0.0f ? (float) Math.sqrt(Math.pow(fArr[0], 2.0d) + Math.pow(this.f573a[1], 2.0d)) : fArr[0];
    }

    public float l() {
        float[] fArr = this.f573a;
        float f11 = fArr[3];
        return f11 != 0.0f ? (float) Math.sqrt(Math.pow(f11, 2.0d) + Math.pow(this.f573a[4], 2.0d)) : fArr[4];
    }

    public float m() {
        return this.f573a[3];
    }

    public float n() {
        return this.f573a[1];
    }

    public float p() {
        return this.f573a[6];
    }

    public float q() {
        return this.f573a[7];
    }

    public c s(c cVar) {
        return t(cVar, new c());
    }

    @Deprecated
    public c t(c cVar, c cVar2) {
        float[] fArr = (cVar2 == null || cVar2 == cVar || cVar2 == this) ? new float[9] : cVar2.f573a;
        u(this.f573a, cVar.f573a, fArr);
        if (!r(fArr[0]) || !r(fArr[1]) || !r(fArr[2]) || !r(fArr[3]) || !r(fArr[4]) || !r(fArr[5]) || !r(fArr[6]) || !r(fArr[7]) || !r(fArr[8])) {
            throw new IllegalArgumentException("Multiplying two matrices produces illegal values");
        }
        if (cVar2 == null) {
            return new c(fArr);
        }
        cVar2.f573a = fArr;
        return cVar2;
    }

    public String toString() {
        return "[" + this.f573a[0] + "," + this.f573a[1] + "," + this.f573a[3] + "," + this.f573a[4] + "," + this.f573a[6] + "," + this.f573a[7] + "]";
    }

    public e v(e eVar) {
        float[] fArr = this.f573a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[6];
        float f16 = fArr[7];
        float fA = eVar.a();
        float fB = eVar.b();
        return new e((f11 * fA) + (f13 * fB) + f15, (fA * f12) + (fB * f14) + f16);
    }

    public PointF w(float f11, float f12) {
        float[] fArr = this.f573a;
        float f13 = fArr[0];
        float f14 = fArr[1];
        float f15 = fArr[3];
        float f16 = fArr[4];
        return new PointF((f13 * f11) + (f15 * f12) + fArr[6], (f11 * f14) + (f12 * f16) + fArr[7]);
    }

    public void x(e eVar) {
        c(o(eVar.a(), eVar.b()));
    }

    private c(float[] fArr) {
        this.f573a = fArr;
    }

    public c(g20.a aVar) {
        float[] fArr = new float[9];
        this.f573a = fArr;
        fArr[0] = ((k) aVar.R1(0)).r0();
        this.f573a[1] = ((k) aVar.R1(1)).r0();
        this.f573a[3] = ((k) aVar.R1(2)).r0();
        this.f573a[4] = ((k) aVar.R1(3)).r0();
        this.f573a[6] = ((k) aVar.R1(4)).r0();
        this.f573a[7] = ((k) aVar.R1(5)).r0();
        this.f573a[8] = 1.0f;
    }

    public c(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f573a = new float[]{f11, f12, 0.0f, f13, f14, 0.0f, f15, f16, 1.0f};
    }
}
