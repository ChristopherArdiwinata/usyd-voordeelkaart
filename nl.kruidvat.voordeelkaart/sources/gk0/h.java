package gk0;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import ve0.e0;

/* JADX INFO: compiled from: Converter.java */
/* JADX INFO: loaded from: classes6.dex */
public interface h<F, T> {

    /* JADX INFO: compiled from: Converter.java */
    public static abstract class a {
        protected static Type a(int i11, ParameterizedType parameterizedType) {
            return d0.g(i11, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return d0.h(type);
        }

        public h<?, ve0.c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, z zVar) {
            return null;
        }

        public h<e0, ?> d(Type type, Annotation[] annotationArr, z zVar) {
            return null;
        }

        public h<?, String> e(Type type, Annotation[] annotationArr, z zVar) {
            return null;
        }
    }

    T convert(F f11) throws IOException;
}
