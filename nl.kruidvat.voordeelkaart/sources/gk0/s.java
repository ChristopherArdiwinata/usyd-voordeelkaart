package gk0;

import gk0.h;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import ve0.e0;

/* JADX INFO: compiled from: OptionalConverterFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public final class s extends h.a {

    /* JADX INFO: compiled from: OptionalConverterFactory.java */
    static final class a<T> implements h<e0, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h<e0, T> f32620a;

        a(h<e0, T> hVar) {
            this.f32620a = hVar;
        }

        @Override // gk0.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Optional<T> convert(e0 e0Var) throws IOException {
            return Optional.ofNullable(this.f32620a.convert(e0Var));
        }
    }

    s() {
    }

    @Override // gk0.h.a
    public h<e0, ?> d(Type type, Annotation[] annotationArr, z zVar) {
        if (h.a.b(type) != Optional.class) {
            return null;
        }
        return new a(zVar.h(h.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
