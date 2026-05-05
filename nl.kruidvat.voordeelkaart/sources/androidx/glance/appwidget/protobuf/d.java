package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f7363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f7364b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f7365c;

    static {
        f7365c = (f7363a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f7364b;
    }

    static boolean c() {
        if (f7363a) {
            return true;
        }
        return (f7364b == null || f7365c) ? false : true;
    }
}
