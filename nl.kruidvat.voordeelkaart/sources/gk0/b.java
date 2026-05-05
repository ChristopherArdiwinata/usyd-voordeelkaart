package gk0;

import gk0.h;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import l30.j0;
import ve0.e0;

/* JADX INFO: compiled from: BuiltInConverters.java */
/* JADX INFO: loaded from: classes6.dex */
final class b extends h.a {

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class a implements h<e0, e0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f32543a = new a();

        a() {
        }

        @Override // gk0.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e0 convert(e0 e0Var) throws IOException {
            try {
                return d0.a(e0Var);
            } finally {
                e0Var.close();
            }
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class d implements h<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f32546a = new d();

        d() {
        }

        @Override // gk0.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class e implements h<e0, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f32547a = new e();

        e() {
        }

        @Override // gk0.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j0 convert(e0 e0Var) {
            e0Var.close();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class f implements h<e0, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f32548a = new f();

        f() {
        }

        @Override // gk0.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void convert(e0 e0Var) {
            e0Var.close();
            return null;
        }
    }

    b() {
    }

    @Override // gk0.h.a
    public h<?, ve0.c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, z zVar) {
        if (ve0.c0.class.isAssignableFrom(d0.h(type))) {
            return C0455b.f32544a;
        }
        return null;
    }

    @Override // gk0.h.a
    public h<e0, ?> d(Type type, Annotation[] annotationArr, z zVar) {
        if (type == e0.class) {
            return d0.l(annotationArr, jk0.w.class) ? c.f32545a : a.f32543a;
        }
        if (type == Void.class) {
            return f.f32548a;
        }
        if (d0.m(type)) {
            return e.f32547a;
        }
        return null;
    }

    /* JADX INFO: renamed from: gk0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class C0455b implements h<ve0.c0, ve0.c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0455b f32544a = new C0455b();

        C0455b() {
        }

        @Override // gk0.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ve0.c0 convert(ve0.c0 c0Var) {
            return c0Var;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class c implements h<e0, e0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f32545a = new c();

        c() {
        }

        @Override // gk0.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e0 convert(e0 e0Var) {
            return e0Var;
        }
    }
}
