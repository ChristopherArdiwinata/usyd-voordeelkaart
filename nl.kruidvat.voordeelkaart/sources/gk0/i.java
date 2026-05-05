package gk0;

import gk0.e;
import gk0.i;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
/* JADX INFO: loaded from: classes6.dex */
final class i extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f32565a;

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    class a implements e<Object, d<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f32566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f32567b;

        a(Type type, Executor executor) {
            this.f32566a = type;
            this.f32567b = executor;
        }

        @Override // gk0.e
        public Type a() {
            return this.f32566a;
        }

        @Override // gk0.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d<Object> b(d<Object> dVar) {
            Executor executor = this.f32567b;
            return executor == null ? dVar : new b(executor, dVar);
        }
    }

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    static final class b<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f32569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d<T> f32570b;

        /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
        class a implements f<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f32571a;

            a(f fVar) {
                this.f32571a = fVar;
            }

            public static /* synthetic */ void d(a aVar, f fVar, y yVar) {
                if (b.this.f32570b.g()) {
                    fVar.a(b.this, new IOException("Canceled"));
                } else {
                    fVar.b(b.this, yVar);
                }
            }

            @Override // gk0.f
            public void a(d<T> dVar, final Throwable th2) {
                Executor executor = b.this.f32569a;
                final f fVar = this.f32571a;
                executor.execute(new Runnable() { // from class: gk0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        fVar.a(i.b.this, th2);
                    }
                });
            }

            @Override // gk0.f
            public void b(d<T> dVar, final y<T> yVar) {
                Executor executor = b.this.f32569a;
                final f fVar = this.f32571a;
                executor.execute(new Runnable() { // from class: gk0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.b.a.d(this.f32573a, fVar, yVar);
                    }
                });
            }
        }

        b(Executor executor, d<T> dVar) {
            this.f32569a = executor;
            this.f32570b = dVar;
        }

        @Override // gk0.d
        public void cancel() {
            this.f32570b.cancel();
        }

        @Override // gk0.d
        public ve0.b0 f() {
            return this.f32570b.f();
        }

        @Override // gk0.d
        public boolean g() {
            return this.f32570b.g();
        }

        @Override // gk0.d
        public y<T> h() throws IOException {
            return this.f32570b.h();
        }

        @Override // gk0.d
        public void r0(f<T> fVar) {
            Objects.requireNonNull(fVar, "callback == null");
            this.f32570b.r0(new a(fVar));
        }

        @Override // gk0.d
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public d<T> m70clone() {
            return new b(this.f32569a, this.f32570b.m70clone());
        }
    }

    i(Executor executor) {
        this.f32565a = executor;
    }

    @Override // gk0.e.a
    public e<?, ?> a(Type type, Annotation[] annotationArr, z zVar) {
        if (e.a.c(type) != d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(d0.g(0, (ParameterizedType) type), d0.l(annotationArr, b0.class) ? null : this.f32565a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
