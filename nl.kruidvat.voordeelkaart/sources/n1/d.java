package n1;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;
import j1.l;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageWriterCompatApi23Impl.java */
/* JADX INFO: loaded from: classes.dex */
final class d {
    static void c(ImageWriter imageWriter) {
        imageWriter.close();
    }

    static Image d(ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }

    static ImageWriter e(Surface surface, int i11) {
        return ImageWriter.newInstance(surface, i11);
    }

    static void f(ImageWriter imageWriter, Image image) {
        imageWriter.queueInputImage(image);
    }

    static void g(ImageWriter imageWriter, final ImageWriter.OnImageReleasedListener onImageReleasedListener, final Executor executor) {
        imageWriter.setOnImageReleasedListener(new ImageWriter.OnImageReleasedListener() { // from class: n1.b
            @Override // android.media.ImageWriter.OnImageReleasedListener
            public final void onImageReleased(ImageWriter imageWriter2) {
                executor.execute(new Runnable() { // from class: n1.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        onImageReleasedListener.onImageReleased(imageWriter2);
                    }
                });
            }
        }, l.a());
    }
}
