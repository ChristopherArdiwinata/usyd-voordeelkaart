package u40;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final Class<?> a(ClassLoader classLoader, String fqName) {
        s.i(classLoader, "<this>");
        s.i(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
