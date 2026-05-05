package yr;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MatrixEvaluator.java */
/* JADX INFO: loaded from: classes4.dex */
public class h implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f91162a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f91163b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f91164c = new Matrix();

    @NonNull
    public Matrix a(float f11, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        matrix.getValues(this.f91162a);
        matrix2.getValues(this.f91163b);
        for (int i11 = 0; i11 < 9; i11++) {
            float[] fArr = this.f91163b;
            float f12 = fArr[i11];
            float f13 = this.f91162a[i11];
            fArr[i11] = f13 + ((f12 - f13) * f11);
        }
        this.f91164c.setValues(this.f91163b);
        return this.f91164c;
    }
}
