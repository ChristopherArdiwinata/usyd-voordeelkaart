package h1;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import b1.p0;

/* JADX INFO: compiled from: TakePictureCallback.java */
/* JADX INFO: loaded from: classes.dex */
interface a1 {
    void a(Bitmap bitmap);

    void b();

    void c(ImageCaptureException imageCaptureException);

    void d(androidx.camera.core.o oVar);

    void e(ImageCaptureException imageCaptureException);

    void f();

    void g(p0.i iVar);

    boolean isAborted();

    void onCaptureProcessProgressed(int i11);
}
