package k30;

/* JADX INFO: compiled from: PerfMark.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f43046a;

    static {
        Object obj;
        Class<?> cls;
        a aVar;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th2) {
            obj = th2;
            cls = null;
        }
        if (cls != null) {
            try {
                aVar = (a) cls.asSubclass(a.class).getConstructor(d.class).newInstance(a.f43043a);
            } catch (Throwable th3) {
                obj = th3;
                aVar = null;
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            f43046a = aVar;
        } else {
            f43046a = new a(a.f43043a);
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, c.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private c() {
    }

    public static void a(d dVar) {
        f43046a.a(dVar);
    }

    public static d b(String str) {
        return f43046a.b(str, Long.MIN_VALUE);
    }

    public static d c(String str, long j11) {
        return f43046a.b(str, j11);
    }

    public static void d(String str, d dVar) {
        f43046a.c(str, dVar);
    }

    public static void e(b bVar) {
        f43046a.d(bVar);
    }

    public static b f() {
        return f43046a.e();
    }

    public static void g() {
        f43046a.g();
    }

    public static e h(String str) {
        f43046a.f(str);
        return e.f43049a;
    }
}
