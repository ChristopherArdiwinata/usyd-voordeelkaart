package u60;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: exceptionUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final boolean a(Throwable th2) {
        s.i(th2, "<this>");
        Class<?> superclass = th2.getClass();
        while (!s.e(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final RuntimeException b(Throwable e11) throws Throwable {
        s.i(e11, "e");
        throw e11;
    }
}
