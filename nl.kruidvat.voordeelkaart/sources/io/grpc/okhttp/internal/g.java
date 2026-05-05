package io.grpc.okhttp.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: OptionalMethod.java */
/* JADX INFO: loaded from: classes5.dex */
public class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f39711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class[] f39713c;

    public g(Class<?> cls, String str, Class... clsArr) {
        this.f39711a = cls;
        this.f39712b = str;
        this.f39713c = clsArr;
    }

    private Method a(Class<?> cls) {
        Class<?> cls2;
        String str = this.f39712b;
        if (str == null) {
            return null;
        }
        Method methodB = b(cls, str, this.f39713c);
        if (methodB == null || (cls2 = this.f39711a) == null || cls2.isAssignableFrom(methodB.getReturnType())) {
            return methodB;
        }
        return null;
    }

    private static Method b(Class<?> cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return b(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
                return method;
            } catch (NoSuchMethodException unused) {
                return method;
            }
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    public Object c(T t11, Object... objArr) throws InvocationTargetException {
        Method methodA = a(t11.getClass());
        if (methodA == null) {
            throw new AssertionError("Method " + this.f39712b + " not supported for object " + t11);
        }
        try {
            return methodA.invoke(t11, objArr);
        } catch (IllegalAccessException e11) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodA);
            assertionError.initCause(e11);
            throw assertionError;
        }
    }

    public Object d(T t11, Object... objArr) throws InvocationTargetException {
        Method methodA = a(t11.getClass());
        if (methodA == null) {
            return null;
        }
        try {
            return methodA.invoke(t11, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public Object e(T t11, Object... objArr) {
        try {
            return d(t11, objArr);
        } catch (InvocationTargetException e11) {
            Throwable targetException = e11.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object f(T t11, Object... objArr) {
        try {
            return c(t11, objArr);
        } catch (InvocationTargetException e11) {
            Throwable targetException = e11.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public boolean g(T t11) {
        return a(t11.getClass()) != null;
    }
}
