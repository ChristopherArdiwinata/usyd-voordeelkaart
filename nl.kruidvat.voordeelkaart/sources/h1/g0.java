package h1;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import java.util.Objects;

/* JADX INFO: compiled from: JpegBytes2Image.java */
/* JADX INFO: loaded from: classes.dex */
public class g0 implements r1.a0<r1.b0<byte[]>, r1.b0<androidx.camera.core.o>> {
    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r1.b0<androidx.camera.core.o> apply(r1.b0<byte[]> b0Var) throws ImageCaptureException {
        androidx.camera.core.r rVar = new androidx.camera.core.r(androidx.camera.core.p.a(b0Var.h().getWidth(), b0Var.h().getHeight(), 256, 2));
        androidx.camera.core.o oVarE = ImageProcessingUtil.e(rVar, b0Var.c());
        rVar.l();
        Objects.requireNonNull(oVarE);
        j1.f fVarD = b0Var.d();
        Objects.requireNonNull(fVarD);
        return r1.b0.k(oVarE, fVarD, b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a());
    }
}
