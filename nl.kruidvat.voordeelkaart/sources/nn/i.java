package nn;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f54933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f54934d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f54935i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f54936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f54937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f54938c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f54940e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f54939d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f54941f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f54942g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f54943h = 4194304;

        static {
            f54935i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f54940e = f54935i;
            this.f54936a = context;
            this.f54937b = (ActivityManager) context.getSystemService("activity");
            this.f54938c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !i.e(this.f54937b)) {
                return;
            }
            this.f54940e = 0.0f;
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f54944a;

        b(DisplayMetrics displayMetrics) {
            this.f54944a = displayMetrics;
        }

        @Override // nn.i.c
        public int a() {
            return this.f54944a.heightPixels;
        }

        @Override // nn.i.c
        public int b() {
            return this.f54944a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f54933c = aVar.f54936a;
        int i11 = e(aVar.f54937b) ? aVar.f54943h / 2 : aVar.f54943h;
        this.f54934d = i11;
        int iC = c(aVar.f54937b, aVar.f54941f, aVar.f54942g);
        float fB = aVar.f54938c.b() * aVar.f54938c.a() * 4;
        int iRound = Math.round(aVar.f54940e * fB);
        int iRound2 = Math.round(fB * aVar.f54939d);
        int i12 = iC - i11;
        int i13 = iRound2 + iRound;
        if (i13 <= i12) {
            this.f54932b = iRound2;
            this.f54931a = iRound;
        } else {
            float f11 = i12;
            float f12 = aVar.f54940e;
            float f13 = aVar.f54939d;
            float f14 = f11 / (f12 + f13);
            this.f54932b = Math.round(f13 * f14);
            this.f54931a = Math.round(f14 * aVar.f54940e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f54932b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f54931a));
            sb2.append(", byte array size: ");
            sb2.append(f(i11));
            sb2.append(", memory class limited? ");
            sb2.append(i13 > iC);
            sb2.append(", max size: ");
            sb2.append(f(iC));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f54937b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f54937b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f11, float f12) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f11 = f12;
        }
        return Math.round(memoryClass * f11);
    }

    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i11) {
        return Formatter.formatFileSize(this.f54933c, i11);
    }

    public int a() {
        return this.f54934d;
    }

    public int b() {
        return this.f54931a;
    }

    public int d() {
        return this.f54932b;
    }
}
