package h1;

import androidx.camera.core.ImageCaptureException;

/* JADX INFO: compiled from: JpegImage2Result.java */
/* JADX INFO: loaded from: classes.dex */
public class h0 implements r1.a0<r1.b0<androidx.camera.core.o>, androidx.camera.core.o> {
    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public androidx.camera.core.o apply(r1.b0<androidx.camera.core.o> b0Var) throws ImageCaptureException {
        androidx.camera.core.o oVarC = b0Var.c();
        androidx.camera.core.s sVar = new androidx.camera.core.s(oVarC, b0Var.h(), b1.w0.f(oVarC.v1().c(), oVarC.v1().d(), b0Var.f(), b0Var.g(), oVarC.v1().a()));
        sVar.m0(b0Var.b());
        return sVar;
    }
}
