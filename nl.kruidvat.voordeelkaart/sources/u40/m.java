package u40;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes5.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f75099a = new m();

    private m() {
    }

    public final String a(Constructor<?> constructor) {
        s.i(constructor, "constructor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        s.h(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            s.f(cls);
            sb2.append(v40.f.f(cls));
        }
        sb2.append(")V");
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }

    public final String b(Field field) {
        s.i(field, "field");
        Class<?> type = field.getType();
        s.h(type, "getType(...)");
        return v40.f.f(type);
    }

    public final String c(Method method) {
        s.i(method, "method");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Class<?>[] parameterTypes = method.getParameterTypes();
        s.h(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            s.f(cls);
            sb2.append(v40.f.f(cls));
        }
        sb2.append(")");
        Class<?> returnType = method.getReturnType();
        s.h(returnType, "getReturnType(...)");
        sb2.append(v40.f.f(returnType));
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }
}
