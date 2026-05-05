package gk0;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DefaultMethodSupport.java */
/* JADX INFO: loaded from: classes6.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Constructor<MethodHandles.Lookup> f32579a;

    static Object a(Method method, Class<?> cls, Object obj, Object[] objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> declaredConstructor = f32579a;
        if (declaredConstructor == null) {
            declaredConstructor = l.a().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            f32579a = declaredConstructor;
        }
        return m.a(declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
