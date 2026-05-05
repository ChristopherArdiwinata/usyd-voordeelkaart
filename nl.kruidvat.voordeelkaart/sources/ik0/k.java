package ik0;

import gk0.h;
import gk0.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import ve0.c0;
import ve0.e0;

/* JADX INFO: compiled from: ScalarsConverterFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k extends h.a {
    private k() {
    }

    public static k f() {
        return new k();
    }

    @Override // gk0.h.a
    public gk0.h<?, c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, z zVar) {
        if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
            return a.f38581a;
        }
        return null;
    }

    @Override // gk0.h.a
    public gk0.h<e0, ?> d(Type type, Annotation[] annotationArr, z zVar) {
        if (type == String.class) {
            return j.f38591a;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return b.f38583a;
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return c.f38584a;
        }
        if (type == Character.class || type == Character.TYPE) {
            return d.f38585a;
        }
        if (type == Double.class || type == Double.TYPE) {
            return e.f38586a;
        }
        if (type == Float.class || type == Float.TYPE) {
            return f.f38587a;
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return g.f38588a;
        }
        if (type == Long.class || type == Long.TYPE) {
            return h.f38589a;
        }
        if (type == Short.class || type == Short.TYPE) {
            return i.f38590a;
        }
        return null;
    }
}
