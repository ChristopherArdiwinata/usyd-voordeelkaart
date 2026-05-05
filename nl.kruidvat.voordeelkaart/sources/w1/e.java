package w1;

import androidx.camera.extensions.impl.ExtensionVersionImpl;
import b1.y0;

/* JADX INFO: compiled from: ExtensionVersion.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile e f82186a;

    /* JADX INFO: compiled from: ExtensionVersion.java */
    private static class a extends e {
        a() {
        }

        @Override // w1.e
        h c() {
            return null;
        }
    }

    /* JADX INFO: compiled from: ExtensionVersion.java */
    private static class b extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static ExtensionVersionImpl f82187c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h f82188b;

        b() {
            if (f82187c == null) {
                f82187c = new ExtensionVersionImpl();
            }
            h hVarL = h.l(f82187c.checkApiVersion(d.a().d()));
            if (hVarL != null && d.a().b().i() == hVarL.i()) {
                this.f82188b = hVarL;
            }
            y0.a("ExtenderVersion", "Selected vendor runtime: " + this.f82188b);
        }

        @Override // w1.e
        h c() {
            return this.f82188b;
        }
    }

    private static e a() {
        if (f82186a != null) {
            return f82186a;
        }
        synchronized (e.class) {
            if (f82186a == null) {
                try {
                    f82186a = new b();
                } catch (NoClassDefFoundError unused) {
                    y0.a("ExtenderVersion", "No versioning extender found. Falling back to default.");
                    f82186a = new a();
                }
            }
        }
        return f82186a;
    }

    public static h b() {
        return a().c();
    }

    public static boolean d(h hVar) {
        return b().a(hVar.i(), hVar.j()) >= 0;
    }

    abstract h c();
}
