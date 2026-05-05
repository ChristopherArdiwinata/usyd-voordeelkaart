package j1;

import android.opengl.Matrix;

/* JADX INFO: compiled from: MatrixExt.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f40937a = new float[16];

    private static void a(float[] fArr, float f11, float f12) {
        Matrix.translateM(fArr, 0, -f11, -f12, 0.0f);
    }

    private static void b(float[] fArr, float f11, float f12) {
        Matrix.translateM(fArr, 0, f11, f12, 0.0f);
    }

    public static void c(float[] fArr, float f11, float f12, float f13) {
        b(fArr, f12, f13);
        Matrix.rotateM(fArr, 0, f11, 0.0f, 0.0f, 1.0f);
        a(fArr, f12, f13);
    }

    public static void d(float[] fArr, float f11) {
        b(fArr, 0.0f, f11);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        a(fArr, 0.0f, f11);
    }
}
