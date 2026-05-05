package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.UninitializedPropertyAccessException;

/* JADX INFO: compiled from: Intrinsics.java */
/* JADX INFO: loaded from: classes5.dex */
public class s {

    /* JADX INFO: compiled from: Intrinsics.java */
    public static class a {
        private a() {
        }
    }

    private s() {
    }

    public static boolean a(float f11, Float f12) {
        return f12 != null && f11 == f12.floatValue();
    }

    public static boolean b(Double d11, double d12) {
        return d11 != null && d11.doubleValue() == d12;
    }

    public static boolean c(Double d11, Double d12) {
        return d11 == null ? d12 == null : d12 != null && d11.doubleValue() == d12.doubleValue();
    }

    public static boolean d(Float f11, float f12) {
        return f11 != null && f11.floatValue() == f12;
    }

    public static boolean e(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static void f(Object obj) {
        if (obj == null) {
            q();
        }
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            r(str);
        }
    }

    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) o(new NullPointerException(str + " must not be null")));
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            u(str);
        }
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            t(str);
        }
    }

    public static int k(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i11 == i12 ? 0 : 1;
    }

    public static int l(long j11, long j12) {
        if (j11 < j12) {
            return -1;
        }
        return j11 == j12 ? 0 : 1;
    }

    private static String m(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = s.class.getName();
        int i11 = 0;
        while (!stackTrace[i11].getClassName().equals(name)) {
            i11++;
        }
        while (stackTrace[i11].getClassName().equals(name)) {
            i11++;
        }
        StackTraceElement stackTraceElement = stackTrace[i11];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static void n(int i11, String str) {
        v();
    }

    private static <T extends Throwable> T o(T t11) {
        return (T) p(t11, s.class.getName());
    }

    static <T extends Throwable> T p(T t11, String str) {
        StackTraceElement[] stackTrace = t11.getStackTrace();
        int length = stackTrace.length;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            if (str.equals(stackTrace[i12].getClassName())) {
                i11 = i12;
            }
        }
        t11.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i11 + 1, length));
        return t11;
    }

    public static void q() {
        throw ((NullPointerException) o(new NullPointerException()));
    }

    public static void r(String str) {
        throw ((NullPointerException) o(new NullPointerException(str)));
    }

    public static void s() {
        throw ((KotlinNullPointerException) o(new KotlinNullPointerException()));
    }

    private static void t(String str) {
        throw ((IllegalArgumentException) o(new IllegalArgumentException(m(str))));
    }

    private static void u(String str) {
        throw ((NullPointerException) o(new NullPointerException(m(str))));
    }

    public static void v() {
        w("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void w(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void x(String str) {
        throw ((UninitializedPropertyAccessException) o(new UninitializedPropertyAccessException(str)));
    }

    public static void y(String str) {
        x("lateinit property " + str + " has not been initialized");
    }
}
