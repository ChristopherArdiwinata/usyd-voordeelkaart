package v40;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f80043a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C1174a f80044b;

    /* JADX INFO: renamed from: v40.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
    public static final class C1174a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f80045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f80046b;

        public C1174a(Method method, Method method2) {
            this.f80045a = method;
            this.f80046b = method2;
        }

        public final Method a() {
            return this.f80046b;
        }

        public final Method b() {
            return this.f80045a;
        }
    }

    private a() {
    }

    private final C1174a a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new C1174a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new C1174a(null, null);
        }
    }

    private final C1174a b(Object obj) {
        C1174a c1174a = f80044b;
        if (c1174a != null) {
            return c1174a;
        }
        C1174a c1174aA = a(obj);
        f80044b = c1174aA;
        return c1174aA;
    }

    public final Method c(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.s.i(recordComponent, "recordComponent");
        Method methodA = b(recordComponent).a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(recordComponent, null);
        kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    public final Class<?> d(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.s.i(recordComponent, "recordComponent");
        Method methodB = b(recordComponent).b();
        if (methodB == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(recordComponent, null);
        kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
