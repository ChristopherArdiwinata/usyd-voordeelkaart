package h1;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.utils.ImageUtil;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Image2Bitmap.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 implements r1.a0<r1.b0<androidx.camera.core.o>, Bitmap> {
    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(r1.b0<androidx.camera.core.o> b0Var) throws Throwable {
        androidx.camera.core.r rVar;
        Bitmap bitmapK;
        androidx.camera.core.r rVar2 = null;
        try {
            try {
                int iE = b0Var.e();
                if (iE == 35) {
                    androidx.camera.core.o oVarC = b0Var.c();
                    boolean z11 = b0Var.f() % 180 != 0;
                    rVar = new androidx.camera.core.r(androidx.camera.core.p.a(z11 ? oVarC.b() : oVarC.c(), z11 ? oVarC.c() : oVarC.b(), 1, 2));
                    try {
                        androidx.camera.core.o oVarG = ImageProcessingUtil.g(oVarC, rVar, ByteBuffer.allocateDirect(oVarC.c() * oVarC.b() * 4), b0Var.f(), false);
                        oVarC.close();
                        if (oVarG == null) {
                            throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapK = ImageUtil.a(oVarG);
                        oVarG.close();
                    } catch (UnsupportedOperationException e11) {
                        e = e11;
                        throw new ImageCaptureException(0, "Can't convert " + (b0Var.e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        rVar2 = rVar;
                        if (rVar2 != null) {
                            rVar2.close();
                        }
                        throw th;
                    }
                } else {
                    if (iE != 256 && iE != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + b0Var.e());
                    }
                    androidx.camera.core.o oVarC2 = b0Var.c();
                    Bitmap bitmapA = ImageUtil.a(oVarC2);
                    oVarC2.close();
                    rVar = null;
                    bitmapK = ImageUtil.k(bitmapA, b0Var.f());
                }
                if (rVar != null) {
                    rVar.close();
                }
                return bitmapK;
            } catch (UnsupportedOperationException e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
