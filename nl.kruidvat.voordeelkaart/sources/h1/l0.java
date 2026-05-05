package h1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil;
import h1.u0;
import i1.v;
import java.io.IOException;

/* JADX INFO: compiled from: ProcessingInput2Packet.java */
/* JADX INFO: loaded from: classes.dex */
final class l0 implements r1.a0<u0.b, r1.b0<androidx.camera.core.o>> {
    l0() {
    }

    private static r1.b0<androidx.camera.core.o> b(v0 v0Var, j1.f fVar, androidx.camera.core.o oVar) {
        return r1.b0.k(oVar, fVar, v0Var.b(), v0Var.f(), v0Var.h(), d(oVar));
    }

    private static r1.b0<androidx.camera.core.o> c(v0 v0Var, j1.f fVar, androidx.camera.core.o oVar) {
        Size size = new Size(oVar.c(), oVar.b());
        int iF = v0Var.f() - fVar.n();
        Size sizeE = e(iF, size);
        Matrix matrixD = j1.w.d(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, sizeE.getWidth(), sizeE.getHeight()), iF);
        return r1.b0.l(oVar, fVar, sizeE, f(v0Var.b(), matrixD), fVar.n(), g(v0Var.h(), matrixD), d(oVar));
    }

    private static i1.v d(androidx.camera.core.o oVar) {
        return oVar.v1() instanceof m1.b ? ((m1.b) oVar.v1()).f() : v.a.l();
    }

    private static Size e(int i11, Size size) {
        return j1.w.i(j1.w.u(i11)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    private static Rect f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    private static Matrix g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r1.b0<androidx.camera.core.o> apply(u0.b bVar) throws ImageCaptureException {
        j1.f fVarG;
        androidx.camera.core.o oVarA = bVar.a();
        v0 v0VarB = bVar.b();
        if (ImageUtil.h(oVarA.getFormat())) {
            try {
                fVarG = j1.f.g(oVarA);
                oVarA.O0()[0].j().rewind();
            } catch (IOException e11) {
                throw new ImageCaptureException(1, "Failed to extract EXIF data.", e11);
            }
        } else {
            fVarG = null;
        }
        if (!d0.f33447g.b(oVarA)) {
            return b(v0VarB, fVarG, oVarA);
        }
        n7.g.h(fVarG, "JPEG image must have exif.");
        return c(v0VarB, fVarG, oVarA);
    }
}
