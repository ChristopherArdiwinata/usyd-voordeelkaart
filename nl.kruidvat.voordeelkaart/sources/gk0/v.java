package gk0;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes6.dex */
class v {

    /* JADX INFO: compiled from: Reflection.java */
    static final class a extends v {
        a() {
        }

        @Override // gk0.v
        Object b(Method method, Class<?> cls, Object obj, Object[] objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return n.a(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }

        @Override // gk0.v
        boolean c(Method method) {
            return method.isDefault();
        }
    }

    /* JADX INFO: compiled from: Reflection.java */
    static class b extends v {
        b() {
        }

        @Override // gk0.v
        String a(Method method, int i11) {
            Parameter parameter = method.getParameters()[i11];
            if (!parameter.isNamePresent()) {
                return super.a(method, i11);
            }
            return "parameter '" + parameter.getName() + '\'';
        }

        @Override // gk0.v
        Object b(Method method, Class<?> cls, Object obj, Object[] objArr) throws Throwable {
            return n.a(method, cls, obj, objArr);
        }

        @Override // gk0.v
        boolean c(Method method) {
            return method.isDefault();
        }
    }

    v() {
    }

    String a(Method method, int i11) {
        return "parameter #" + (i11 + 1);
    }

    Object b(Method method, Class<?> cls, Object obj, Object[] objArr) throws Throwable {
        throw new AssertionError();
    }

    boolean c(Method method) {
        return false;
    }
}
