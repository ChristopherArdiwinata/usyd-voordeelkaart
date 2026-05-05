package io.grpc.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ReflectionLongAdderCounter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a2 implements e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f38742b = Logger.getLogger(a2.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Constructor<?> f38743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f38744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f38745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final RuntimeException f38746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object[] f38747g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f38748a;

    static {
        Method method;
        Method method2;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                method2 = cls.getMethod("sum", null);
                try {
                    Constructor<?>[] constructors = cls.getConstructors();
                    int length = constructors.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            constructor = null;
                            break;
                        }
                        constructor = constructors[i11];
                        if (constructor.getParameterTypes().length == 0) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                    f38742b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                    constructor = null;
                }
            } catch (Throwable th3) {
                th = th3;
                method2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            method = null;
            method2 = null;
        }
        if (th != null || constructor == null) {
            f38743c = null;
            f38744d = null;
            f38745e = null;
            f38746f = new RuntimeException(th);
        } else {
            f38743c = constructor;
            f38744d = method;
            f38745e = method2;
            f38746f = null;
        }
        f38747g = new Object[]{1L};
    }

    a2() {
        RuntimeException runtimeException = f38746f;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.f38748a = f38743c.newInstance(null);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException(e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException(e13);
        }
    }

    static boolean a() {
        return f38746f == null;
    }

    @Override // io.grpc.internal.e1
    public void add(long j11) {
        try {
            f38744d.invoke(this.f38748a, j11 == 1 ? f38747g : new Object[]{Long.valueOf(j11)});
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }
}
