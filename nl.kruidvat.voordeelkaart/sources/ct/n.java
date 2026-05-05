package ct;

import java.util.Locale;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes4.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f22736a = c();

    /* JADX INFO: compiled from: Platform.java */
    private static final class b implements m {
        private b() {
        }
    }

    static String a(double d11) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d11));
    }

    static String b(String str, Object... objArr) {
        return t.b(str, objArr);
    }

    private static m c() {
        return new b();
    }

    static boolean d(String str) {
        return str == null || str.isEmpty();
    }

    static String e(Object obj) {
        return String.valueOf(obj);
    }
}
