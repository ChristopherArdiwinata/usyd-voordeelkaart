package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3821a;

    public ImageCaptureException(int i11, String str, Throwable th2) {
        super(str, th2);
        this.f3821a = i11;
    }
}
