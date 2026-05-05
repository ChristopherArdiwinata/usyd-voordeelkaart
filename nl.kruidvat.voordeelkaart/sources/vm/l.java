package vm;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: compiled from: Transform3D.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {
    public static void a(Matrix matrix, float f11, float f12, float f13, float f14, float f15) {
        if (f13 != 0.0f) {
            matrix.preRotate(f13);
        }
        if (f12 != 0.0f) {
            d(matrix, f15);
        }
        if (f11 != 0.0f) {
            c(matrix, f14);
        }
    }

    public static void b(Matrix matrix, PointF pointF, PointF pointF2, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        matrix.reset();
        if (pointF2 != null) {
            float f18 = pointF2.x;
            if (f18 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f18, pointF2.y);
            }
        }
        if (f15 != 0.0f) {
            matrix.preRotate(f15);
        }
        if (f14 != 0.0f) {
            d(matrix, f17);
        }
        if (f13 != 0.0f) {
            c(matrix, f16);
        }
        if (f11 != 1.0f || f12 != 1.0f) {
            matrix.preScale(f11, f12);
        }
        if (pointF != null) {
            float f19 = pointF.x;
            if (f19 == 0.0f && pointF.y == 0.0f) {
                return;
            }
            matrix.preTranslate(-f19, -pointF.y);
        }
    }

    private static void c(Matrix matrix, float f11) {
        matrix.preScale(1.0f, f11);
    }

    private static void d(Matrix matrix, float f11) {
        matrix.preScale(f11, 1.0f);
    }
}
