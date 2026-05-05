package h1;

import androidx.camera.core.ImageCaptureException;
import h1.b1;

/* JADX INFO: compiled from: AutoValue_TakePictureManager_CaptureError.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageCaptureException f33479b;

    i(int i11, ImageCaptureException imageCaptureException) {
        this.f33478a = i11;
        if (imageCaptureException == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f33479b = imageCaptureException;
    }

    @Override // h1.b1.a
    ImageCaptureException a() {
        return this.f33479b;
    }

    @Override // h1.b1.a
    int b() {
        return this.f33478a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b1.a) {
            b1.a aVar = (b1.a) obj;
            if (this.f33478a == aVar.b() && this.f33479b.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33478a ^ 1000003) * 1000003) ^ this.f33479b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f33478a + ", imageCaptureException=" + this.f33479b + "}";
    }
}
