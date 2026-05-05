package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import i1.g1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AndroidImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
class d implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageReader f3840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3841b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3842c = true;

    d(ImageReader imageReader) {
        this.f3840a = imageReader;
    }

    public static /* synthetic */ void d(final d dVar, Executor executor, final g1.a aVar, ImageReader imageReader) {
        synchronized (dVar.f3841b) {
            try {
                if (!dVar.f3842c) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.j(this.f3838a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void j(d dVar, g1.a aVar) {
        dVar.getClass();
        aVar.a(dVar);
    }

    private boolean k(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    @Override // i1.g1
    public o a() {
        Image imageAcquireLatestImage;
        synchronized (this.f3841b) {
            try {
                imageAcquireLatestImage = this.f3840a.acquireLatestImage();
            } catch (RuntimeException e11) {
                if (!k(e11)) {
                    throw e11;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new a(imageAcquireLatestImage);
        }
    }

    @Override // i1.g1
    public int b() {
        int height;
        synchronized (this.f3841b) {
            height = this.f3840a.getHeight();
        }
        return height;
    }

    @Override // i1.g1
    public int c() {
        int width;
        synchronized (this.f3841b) {
            width = this.f3840a.getWidth();
        }
        return width;
    }

    @Override // i1.g1
    public void close() {
        synchronized (this.f3841b) {
            this.f3840a.close();
        }
    }

    @Override // i1.g1
    public int e() {
        int imageFormat;
        synchronized (this.f3841b) {
            imageFormat = this.f3840a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // i1.g1
    public void f() {
        synchronized (this.f3841b) {
            this.f3842c = true;
            this.f3840a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // i1.g1
    public int g() {
        int maxImages;
        synchronized (this.f3841b) {
            maxImages = this.f3840a.getMaxImages();
        }
        return maxImages;
    }

    @Override // i1.g1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f3841b) {
            surface = this.f3840a.getSurface();
        }
        return surface;
    }

    @Override // i1.g1
    public void h(final g1.a aVar, final Executor executor) {
        synchronized (this.f3841b) {
            this.f3842c = false;
            this.f3840a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    d.d(this.f3835a, executor, aVar, imageReader);
                }
            }, j1.l.a());
        }
    }

    @Override // i1.g1
    public o i() {
        Image imageAcquireNextImage;
        synchronized (this.f3841b) {
            try {
                imageAcquireNextImage = this.f3840a.acquireNextImage();
            } catch (RuntimeException e11) {
                if (!k(e11)) {
                    throw e11;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new a(imageAcquireNextImage);
        }
    }
}
