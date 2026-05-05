package h1;

import androidx.camera.core.ImageCaptureException;

/* JADX INFO: compiled from: TakePictureManager.java */
/* JADX INFO: loaded from: classes.dex */
public interface b1 {

    /* JADX INFO: compiled from: TakePictureManager.java */
    public static abstract class a {
        static a c(int i11, ImageCaptureException imageCaptureException) {
            return new i(i11, imageCaptureException);
        }

        abstract ImageCaptureException a();

        abstract int b();
    }

    /* JADX INFO: compiled from: TakePictureManager.java */
    public interface b {
        b1 a(c0 c0Var);
    }

    void a(d0 d0Var);

    void b();

    void c();

    void e();
}
