package y1;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.o;
import androidx.camera.core.p;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import b1.y0;
import i1.g1;

/* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageWriter f88552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g1 f88553c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f88555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f88556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f88557g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f88551a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f88554d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f88558h = -1;

    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class a {
        static void a(Image image, long j11) {
            image.setTimestamp(j11);
        }
    }

    /* JADX INFO: renamed from: y1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    static final class C1306b {
        static void a(ImageWriter imageWriter) {
            imageWriter.close();
        }

        static ImageWriter b(Surface surface, int i11, int i12) {
            return ImageWriter.newInstance(surface, i11, i12);
        }

        static void c(ImageWriter imageWriter, Image image) {
            imageWriter.queueInputImage(image);
        }
    }

    public b(Surface surface, Size size, boolean z11) {
        this.f88557g = z11;
        boolean z12 = androidx.camera.extensions.internal.compat.quirk.a.b(CaptureOutputSurfaceOccupiedQuirk.class) != null || z11;
        this.f88556f = z12;
        if (Build.VERSION.SDK_INT < 29 || !z12) {
            this.f88555e = surface;
            this.f88553c = null;
            this.f88552b = null;
        } else {
            y0.a("CaptureOutputSurface", "Enabling intermediate surface");
            g1 g1VarA = p.a(size.getWidth(), size.getHeight(), 35, 2);
            this.f88553c = g1VarA;
            this.f88555e = g1VarA.getSurface();
            this.f88552b = C1306b.b(surface, 2, 35);
            g1VarA.h(new g1.a() { // from class: y1.a
                @Override // i1.g1.a
                public final void a(g1 g1Var) {
                    b.a(this.f88550a, g1Var);
                }
            }, k1.a.a());
        }
    }

    public static /* synthetic */ void a(b bVar, g1 g1Var) {
        Image imageY;
        synchronized (bVar.f88551a) {
            try {
                if (bVar.f88554d) {
                    return;
                }
                o oVarI = g1Var.i();
                if (oVarI != null && (imageY = oVarI.y()) != null) {
                    if (bVar.f88557g) {
                        long j11 = bVar.f88558h;
                        if (j11 != -1) {
                            a.a(imageY, j11);
                        }
                    }
                    C1306b.c(bVar.f88552b, imageY);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b() {
        synchronized (this.f88551a) {
            try {
                this.f88554d = true;
                if (Build.VERSION.SDK_INT >= 29 && this.f88556f) {
                    this.f88553c.f();
                    this.f88553c.close();
                    C1306b.a(this.f88552b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Surface c() {
        return this.f88555e;
    }

    public void d(long j11) {
        if (this.f88557g) {
            this.f88558h = j11;
        }
    }
}
