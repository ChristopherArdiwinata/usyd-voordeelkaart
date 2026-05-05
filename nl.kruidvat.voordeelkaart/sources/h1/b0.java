package h1;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil;
import i1.d2;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: Image2JpegBytes.java */
/* JADX INFO: loaded from: classes.dex */
final class b0 implements r1.a0<a, r1.b0<byte[]>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1.d f33439a;

    /* JADX INFO: compiled from: Image2JpegBytes.java */
    static abstract class a {
        a() {
        }

        static a c(r1.b0<androidx.camera.core.o> b0Var, int i11) {
            return new d(b0Var, i11);
        }

        abstract int a();

        abstract r1.b0<androidx.camera.core.o> b();
    }

    b0(d2 d2Var) {
        this.f33439a = new p1.d(d2Var);
    }

    private static j1.f b(byte[] bArr) throws ImageCaptureException {
        try {
            return j1.f.h(new ByteArrayInputStream(bArr));
        } catch (IOException e11) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e11);
        }
    }

    private r1.b0<byte[]> c(a aVar, int i11) {
        r1.b0<androidx.camera.core.o> b0VarB = aVar.b();
        byte[] bArrA = this.f33439a.a(b0VarB.c());
        j1.f fVarD = b0VarB.d();
        Objects.requireNonNull(fVarD);
        return r1.b0.m(bArrA, fVarD, i11, b0VarB.h(), b0VarB.b(), b0VarB.f(), b0VarB.g(), b0VarB.a());
    }

    private r1.b0<byte[]> d(a aVar) throws ImageCaptureException {
        r1.b0<androidx.camera.core.o> b0VarB = aVar.b();
        androidx.camera.core.o oVarC = b0VarB.c();
        Rect rectB = b0VarB.b();
        try {
            byte[] bArrL = ImageUtil.l(oVarC, rectB, aVar.a(), b0VarB.f());
            return r1.b0.m(bArrL, b(bArrL), 256, new Size(rectB.width(), rectB.height()), new Rect(0, 0, rectB.width(), rectB.height()), b0VarB.f(), j1.w.t(b0VarB.g(), rectB), b0VarB.a());
        } catch (ImageUtil.CodecFailedException e11) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e11);
        }
    }

    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r1.b0<byte[]> apply(a aVar) throws ImageCaptureException {
        r1.b0<byte[]> b0VarD;
        try {
            int iE = aVar.b().e();
            if (iE != 35) {
                if (iE != 256 && iE != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                b0VarD = c(aVar, iE);
            } else {
                b0VarD = d(aVar);
            }
            aVar.b().c().close();
            return b0VarD;
        } catch (Throwable th2) {
            aVar.b().c().close();
            throw th2;
        }
    }
}
