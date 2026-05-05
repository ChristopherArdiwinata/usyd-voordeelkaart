package v40;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f80054a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f80055b;

    /* JADX INFO: compiled from: ReflectJavaMember.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f80056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f80057b;

        public a(Method method, Method method2) {
            this.f80056a = method;
            this.f80057b = method2;
        }

        public final Method a() {
            return this.f80057b;
        }

        public final Method b() {
            return this.f80056a;
        }
    }

    private c() {
    }

    public final a a(Member member) {
        kotlin.jvm.internal.s.i(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", null), f.j(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    public final List<String> b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodA;
        kotlin.jvm.internal.s.i(member, "member");
        a aVarA = f80055b;
        if (aVarA == null) {
            synchronized (this) {
                aVarA = f80055b;
                if (aVarA == null) {
                    aVarA = f80054a.a(member);
                    f80055b = aVarA;
                }
            }
        }
        Method methodB = aVarA.b();
        if (methodB == null || (methodA = aVarA.a()) == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(member, null);
        kotlin.jvm.internal.s.g(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodA.invoke(obj, null);
            kotlin.jvm.internal.s.g(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
