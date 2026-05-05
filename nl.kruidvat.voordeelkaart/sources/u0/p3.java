package u0;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;

/* JADX INFO: compiled from: DisplayInfoManager.java */
/* JADX INFO: loaded from: classes.dex */
public class p3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Size f74599e = new Size(1920, 1080);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Size f74600f = new Size(320, 240);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Size f74601g = new Size(640, 480);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f74602h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile p3 f74603i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayManager f74604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Size f74605b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y0.l f74606c = new y0.l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y0.d f74607d = new y0.d();

    private p3(Context context) {
        this.f74604a = (DisplayManager) context.getSystemService("display");
    }

    private Size a() {
        Size sizeB = b();
        int width = sizeB.getWidth() * sizeB.getHeight();
        Size size = f74599e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeB = size;
        }
        return this.f74606c.a(sizeB);
    }

    private Size b() {
        Point point = new Point();
        d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (q1.c.c(size, f74600f) && (size = this.f74607d.a()) == null) {
            size = f74601g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static p3 c(Context context) {
        if (f74603i == null) {
            synchronized (f74602h) {
                try {
                    if (f74603i == null) {
                        f74603i = new p3(context);
                    }
                } finally {
                }
            }
        }
        return f74603i;
    }

    private Display e(Display[] displayArr, boolean z11) {
        Display display = null;
        int i11 = -1;
        for (Display display2 : displayArr) {
            if (!z11 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i12 = point.x;
                int i13 = point.y;
                if (i12 * i13 > i11) {
                    display = display2;
                    i11 = i12 * i13;
                }
            }
        }
        return display;
    }

    public Display d(boolean z11) {
        Display[] displays = this.f74604a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayE = e(displays, z11);
        if (displayE == null && z11) {
            displayE = e(displays, false);
        }
        if (displayE != null) {
            return displayE;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    Size f() {
        if (this.f74605b != null) {
            return this.f74605b;
        }
        this.f74605b = a();
        return this.f74605b;
    }

    void g() {
        this.f74605b = a();
    }
}
