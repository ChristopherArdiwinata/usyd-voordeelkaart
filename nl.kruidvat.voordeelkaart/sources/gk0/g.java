package gk0;

import gk0.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import retrofit2.HttpException;

/* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
/* JADX INFO: loaded from: classes6.dex */
final class g extends e.a {

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    private static final class a<R> implements e<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f32558a;

        /* JADX INFO: renamed from: gk0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        private class C0456a implements f<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CompletableFuture<R> f32559a;

            public C0456a(CompletableFuture<R> completableFuture) {
                this.f32559a = completableFuture;
            }

            @Override // gk0.f
            public void a(d<R> dVar, Throwable th2) {
                this.f32559a.completeExceptionally(th2);
            }

            @Override // gk0.f
            public void b(d<R> dVar, y<R> yVar) {
                if (yVar.g()) {
                    this.f32559a.complete(yVar.a());
                } else {
                    this.f32559a.completeExceptionally(new HttpException(yVar));
                }
            }
        }

        a(Type type) {
            this.f32558a = type;
        }

        @Override // gk0.e
        public Type a() {
            return this.f32558a;
        }

        @Override // gk0.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> b(d<R> dVar) {
            b bVar = new b(dVar);
            dVar.r0(new C0456a(bVar));
            return bVar;
        }
    }

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    private static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<?> f32561a;

        b(d<?> dVar) {
            this.f32561a = dVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            if (z11) {
                this.f32561a.cancel();
            }
            return super.cancel(z11);
        }
    }

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    private static final class c<R> implements e<R, CompletableFuture<y<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f32562a;

        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        private class a implements f<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CompletableFuture<y<R>> f32563a;

            public a(CompletableFuture<y<R>> completableFuture) {
                this.f32563a = completableFuture;
            }

            @Override // gk0.f
            public void a(d<R> dVar, Throwable th2) {
                this.f32563a.completeExceptionally(th2);
            }

            @Override // gk0.f
            public void b(d<R> dVar, y<R> yVar) {
                this.f32563a.complete(yVar);
            }
        }

        c(Type type) {
            this.f32562a = type;
        }

        @Override // gk0.e
        public Type a() {
            return this.f32562a;
        }

        @Override // gk0.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<y<R>> b(d<R> dVar) {
            b bVar = new b(dVar);
            dVar.r0(new a(bVar));
            return bVar;
        }
    }

    g() {
    }

    @Override // gk0.e.a
    public e<?, ?> a(Type type, Annotation[] annotationArr, z zVar) {
        if (e.a.c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeB = e.a.b(0, (ParameterizedType) type);
        if (e.a.c(typeB) != y.class) {
            return new a(typeB);
        }
        if (typeB instanceof ParameterizedType) {
            return new c(e.a.b(0, (ParameterizedType) typeB));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
