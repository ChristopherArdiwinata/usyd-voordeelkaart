package gk0;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: CallAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public interface e<R, T> {

    /* JADX INFO: compiled from: CallAdapter.java */
    public static abstract class a {
        protected static Type b(int i11, ParameterizedType parameterizedType) {
            return d0.g(i11, parameterizedType);
        }

        protected static Class<?> c(Type type) {
            return d0.h(type);
        }

        public abstract e<?, ?> a(Type type, Annotation[] annotationArr, z zVar);
    }

    Type a();

    T b(d<R> dVar);
}
