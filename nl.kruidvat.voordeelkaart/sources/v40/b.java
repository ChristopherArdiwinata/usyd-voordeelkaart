package v40;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f80047a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f80048b;

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f80049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f80050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f80051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f80052d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f80049a = method;
            this.f80050b = method2;
            this.f80051c = method3;
            this.f80052d = method4;
        }

        public final Method a() {
            return this.f80050b;
        }

        public final Method b() {
            return this.f80052d;
        }

        public final Method c() {
            return this.f80051c;
        }

        public final Method d() {
            return this.f80049a;
        }
    }

    private b() {
    }

    private final a a() {
        try {
            return new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    private final a b() {
        a aVar = f80048b;
        if (aVar != null) {
            return aVar;
        }
        a aVarA = a();
        f80048b = aVarA;
        return aVarA;
    }

    public final Class<?>[] c(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.s.i(clazz, "clazz");
        Method methodA = b().a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(clazz, null);
        kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    public final Object[] d(Class<?> clazz) {
        kotlin.jvm.internal.s.i(clazz, "clazz");
        Method methodB = b().b();
        if (methodB == null) {
            return null;
        }
        return (Object[]) methodB.invoke(clazz, null);
    }

    public final Boolean e(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.s.i(clazz, "clazz");
        Method methodC = b().c();
        if (methodC == null) {
            return null;
        }
        Object objInvoke = methodC.invoke(clazz, null);
        kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    public final Boolean f(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.s.i(clazz, "clazz");
        Method methodD = b().d();
        if (methodD == null) {
            return null;
        }
        Object objInvoke = methodD.invoke(clazz, null);
        kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
