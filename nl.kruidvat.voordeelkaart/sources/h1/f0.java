package h1;

import androidx.camera.core.ImageCaptureException;
import b1.p0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: JpegBytes2Disk.java */
/* JADX INFO: loaded from: classes.dex */
public class f0 implements r1.a0<a, p0.i> {

    /* JADX INFO: compiled from: JpegBytes2Disk.java */
    public static abstract class a {
        public static a c(r1.b0<byte[]> b0Var, p0.h hVar) {
            return new e(b0Var, hVar);
        }

        abstract p0.h a();

        abstract r1.b0<byte[]> b();
    }

    static void b(File file, byte[] bArr) throws ImageCaptureException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new p1.c().b(bArr));
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e11) {
            throw new ImageCaptureException(1, "Failed to write to temp file", e11);
        }
    }

    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p0.i apply(a aVar) throws ImageCaptureException {
        r1.b0<byte[]> b0VarB = aVar.b();
        p0.h hVarA = aVar.a();
        File fileE = z.e(hVarA);
        b(fileE, b0VarB.c());
        j1.f fVarD = b0VarB.d();
        Objects.requireNonNull(fVarD);
        z.l(fileE, fVarD, hVarA, b0VarB.f());
        return new p0.i(z.j(fileE, hVarA), 256);
    }
}
