package vm;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import vm.k;

/* JADX INFO: compiled from: DropShadow.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f81273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f81274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f81275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f81276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f81277e = null;

    public b(float f11, float f12, float f13, int i11) {
        this.f81273a = f11;
        this.f81274b = f12;
        this.f81275c = f13;
        this.f81276d = i11;
    }

    public void a(Paint paint) {
        if (Color.alpha(this.f81276d) > 0) {
            paint.setShadowLayer(Math.max(this.f81273a, Float.MIN_VALUE), this.f81274b, this.f81275c, this.f81276d);
        } else {
            paint.clearShadowLayer();
        }
    }

    public void b(k.b bVar) {
        if (Color.alpha(this.f81276d) > 0) {
            bVar.f81332d = this;
        } else {
            bVar.f81332d = null;
        }
    }

    public void c(int i11, Paint paint) {
        int iK = m.k(Color.alpha(this.f81276d), j.c(i11, 0, 255));
        if (iK <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f81273a, Float.MIN_VALUE), this.f81274b, this.f81275c, Color.argb(iK, Color.red(this.f81276d), Color.green(this.f81276d), Color.blue(this.f81276d)));
        }
    }

    public void d(int i11, k.b bVar) {
        b bVar2 = new b(this);
        bVar.f81332d = bVar2;
        bVar2.i(i11);
    }

    public int e() {
        return this.f81276d;
    }

    public float f() {
        return this.f81274b;
    }

    public float g() {
        return this.f81275c;
    }

    public float h() {
        return this.f81273a;
    }

    public void i(int i11) {
        this.f81276d = Color.argb(Math.round((Color.alpha(this.f81276d) * j.c(i11, 0, 255)) / 255.0f), Color.red(this.f81276d), Color.green(this.f81276d), Color.blue(this.f81276d));
    }

    public boolean j(b bVar) {
        return this.f81273a == bVar.f81273a && this.f81274b == bVar.f81274b && this.f81275c == bVar.f81275c && this.f81276d == bVar.f81276d;
    }

    public void k(Matrix matrix) {
        if (this.f81277e == null) {
            this.f81277e = new float[2];
        }
        float[] fArr = this.f81277e;
        fArr[0] = this.f81274b;
        fArr[1] = this.f81275c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f81277e;
        this.f81274b = fArr2[0];
        this.f81275c = fArr2[1];
        this.f81273a = matrix.mapRadius(this.f81273a);
    }

    public b(b bVar) {
        this.f81273a = 0.0f;
        this.f81274b = 0.0f;
        this.f81275c = 0.0f;
        this.f81276d = 0;
        this.f81273a = bVar.f81273a;
        this.f81274b = bVar.f81274b;
        this.f81275c = bVar.f81275c;
        this.f81276d = bVar.f81276d;
    }
}
