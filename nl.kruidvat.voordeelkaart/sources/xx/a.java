package xx;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import cr.fc;
import cr.hc;
import java.nio.ByteBuffer;
import kq.q;
import rx.h;
import yx.c;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Bitmap f88406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile ByteBuffer f88407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile b f88408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f88409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f88410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f88411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f88412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f88413h;

    private a(@NonNull Bitmap bitmap, int i11) {
        this.f88406a = (Bitmap) q.l(bitmap);
        this.f88409d = bitmap.getWidth();
        this.f88410e = bitmap.getHeight();
        k(i11);
        this.f88411f = i11;
        this.f88412g = -1;
        this.f88413h = null;
    }

    @NonNull
    public static a a(@NonNull Image image, int i11) {
        return l(image, i11, null);
    }

    private static int k(int i11) {
        boolean z11 = true;
        if (i11 != 0 && i11 != 90 && i11 != 180) {
            if (i11 == 270) {
                i11 = 270;
            } else {
                z11 = false;
            }
        }
        q.b(z11, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i11;
    }

    private static a l(@NonNull Image image, int i11, Matrix matrix) {
        Image image2;
        int i12;
        int iLimit;
        a aVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        q.m(image, "Please provide a valid image");
        k(i11);
        boolean z11 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z11 = false;
        }
        q.b(z11, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            image2 = image;
            i12 = i11;
            aVar = new a(c.d().b(image, i11), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            image2 = image;
            i12 = i11;
            a aVar2 = new a(image2, image.getWidth(), image.getHeight(), i12, matrix);
            iLimit = (image2.getPlanes()[0].getBuffer().limit() * 3) / 2;
            aVar = aVar2;
        }
        m(image2.getFormat(), 5, jElapsedRealtime, image2.getHeight(), image2.getWidth(), iLimit, i12);
        return aVar;
    }

    private static void m(int i11, int i12, long j11, int i13, int i14, int i15, int i16) {
        hc.a(fc.b("vision-common"), i11, i12, j11, i13, i14, i15, i16);
    }

    public Bitmap b() {
        return this.f88406a;
    }

    public ByteBuffer c() {
        return this.f88407b;
    }

    public Matrix d() {
        return this.f88413h;
    }

    public int e() {
        return this.f88412g;
    }

    public int f() {
        return this.f88410e;
    }

    public Image g() {
        if (this.f88408c == null) {
            return null;
        }
        return this.f88408c.a();
    }

    public Image.Plane[] h() {
        if (this.f88408c == null) {
            return null;
        }
        return this.f88408c.b();
    }

    public int i() {
        return this.f88411f;
    }

    public int j() {
        return this.f88409d;
    }

    private a(@NonNull Image image, int i11, int i12, int i13, Matrix matrix) {
        q.l(image);
        this.f88408c = new b(image);
        this.f88409d = i11;
        this.f88410e = i12;
        k(i13);
        this.f88411f = i13;
        this.f88412g = 35;
        this.f88413h = matrix;
    }
}
