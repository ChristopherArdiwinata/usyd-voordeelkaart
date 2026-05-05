package ra;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f64946a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile w f64947b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f64948c = 20;

    /* JADX INFO: compiled from: Logger.java */
    public static class a extends w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f64949d;

        public a(int i11) {
            super(i11);
            this.f64949d = i11;
        }

        @Override // ra.w
        public void a(String str, String str2) {
            if (this.f64949d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // ra.w
        public void b(String str, String str2, Throwable th2) {
            if (this.f64949d <= 3) {
                Log.d(str, str2, th2);
            }
        }

        @Override // ra.w
        public void c(String str, String str2) {
            if (this.f64949d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // ra.w
        public void d(String str, String str2, Throwable th2) {
            if (this.f64949d <= 6) {
                Log.e(str, str2, th2);
            }
        }

        @Override // ra.w
        public void f(String str, String str2) {
            if (this.f64949d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // ra.w
        public void g(String str, String str2, Throwable th2) {
            if (this.f64949d <= 4) {
                Log.i(str, str2, th2);
            }
        }

        @Override // ra.w
        public void j(String str, String str2) {
            if (this.f64949d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // ra.w
        public void k(String str, String str2) {
            if (this.f64949d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // ra.w
        public void l(String str, String str2, Throwable th2) {
            if (this.f64949d <= 5) {
                Log.w(str, str2, th2);
            }
        }
    }

    public w(int i11) {
    }

    public static w e() {
        w wVar;
        synchronized (f64946a) {
            try {
                if (f64947b == null) {
                    f64947b = new a(3);
                }
                wVar = f64947b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return wVar;
    }

    public static void h(w wVar) {
        synchronized (f64946a) {
            try {
                if (f64947b == null) {
                    f64947b = wVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i11 = f64948c;
        if (length >= i11) {
            sb2.append(str.substring(0, i11));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void a(String str, String str2);

    public abstract void b(String str, String str2, Throwable th2);

    public abstract void c(String str, String str2);

    public abstract void d(String str, String str2, Throwable th2);

    public abstract void f(String str, String str2);

    public abstract void g(String str, String str2, Throwable th2);

    public abstract void j(String str, String str2);

    public abstract void k(String str, String str2);

    public abstract void l(String str, String str2, Throwable th2);
}
