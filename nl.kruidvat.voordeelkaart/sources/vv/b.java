package vv;

/* JADX INFO: compiled from: Assert.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static AssertionError a(String str, Object... objArr) {
        throw new AssertionError(b(str, objArr));
    }

    private static String b(String str, Object... objArr) {
        return "INTERNAL ASSERTION FAILED: " + String.format(str, objArr);
    }

    public static void c(boolean z11, String str, Object... objArr) {
        if (!z11) {
            throw a(str, objArr);
        }
    }

    public static <T> T d(T t11, String str, Object... objArr) {
        if (t11 != null) {
            return t11;
        }
        throw a(str, objArr);
    }
}
