package h1;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import androidx.camera.core.ImageCaptureException;
import b1.p0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: DngImage2Disk.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements r1.a0<a, p0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DngCreator f33567a;

    /* JADX INFO: compiled from: DngImage2Disk.java */
    static abstract class a {
        a() {
        }

        static a d(androidx.camera.core.o oVar, int i11, p0.h hVar) {
            return new c(oVar, i11, hVar);
        }

        abstract androidx.camera.core.o a();

        abstract p0.h b();

        abstract int c();
    }

    public y(CameraCharacteristics cameraCharacteristics, CaptureResult captureResult) {
        this(new DngCreator(cameraCharacteristics, captureResult));
    }

    static int b(int i11) {
        if (i11 == 0) {
            return 1;
        }
        if (i11 == 90) {
            return 6;
        }
        if (i11 != 180) {
            return i11 != 270 ? 0 : 8;
        }
        return 3;
    }

    private void c(File file, androidx.camera.core.o oVar, int i11) throws ImageCaptureException {
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.f33567a.setOrientation(b(i11));
                    this.f33567a.writeImage(fileOutputStream, oVar.y());
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e11) {
                throw new ImageCaptureException(1, "Failed to write to temp file", e11);
            } catch (IllegalArgumentException e12) {
                throw new ImageCaptureException(1, "Image with an unsupported format was used", e12);
            } catch (IllegalStateException e13) {
                throw new ImageCaptureException(1, "Not enough metadata information has been set to write a well-formatted DNG file", e13);
            }
        } finally {
            oVar.close();
        }
    }

    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p0.i apply(a aVar) throws ImageCaptureException {
        p0.h hVarB = aVar.b();
        File fileE = z.e(hVarB);
        c(fileE, aVar.a(), aVar.c());
        return new p0.i(z.j(fileE, hVarB), 32);
    }

    y(DngCreator dngCreator) {
        this.f33567a = dngCreator;
    }
}
