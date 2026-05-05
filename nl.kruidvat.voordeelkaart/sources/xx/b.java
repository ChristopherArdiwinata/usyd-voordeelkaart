package xx;

import android.media.Image;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f88414a;

    b(Image image) {
        this.f88414a = image;
    }

    final Image a() {
        return this.f88414a;
    }

    final Image.Plane[] b() {
        return this.f88414a.getPlanes();
    }
}
