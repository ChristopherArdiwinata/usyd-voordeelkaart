package l1;

import androidx.concurrent.futures.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: FutureChain.java */
/* JADX INFO: loaded from: classes.dex */
public class d<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<V> f45681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c.a<V> f45682b;

    /* JADX INFO: compiled from: FutureChain.java */
    class a implements c.InterfaceC0062c<V> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0062c
        public Object a(c.a<V> aVar) {
            n7.g.j(d.this.f45682b == null, "The result can only set once!");
            d.this.f45682b = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    d(com.google.common.util.concurrent.f<V> fVar) {
        this.f45681a = (com.google.common.util.concurrent.f) n7.g.g(fVar);
    }

    public static <V> d<V> a(com.google.common.util.concurrent.f<V> fVar) {
        return fVar instanceof d ? (d) fVar : new d<>(fVar);
    }

    boolean b(V v11) {
        c.a<V> aVar = this.f45682b;
        if (aVar != null) {
            return aVar.c(v11);
        }
        return false;
    }

    boolean c(Throwable th2) {
        c.a<V> aVar = this.f45682b;
        if (aVar != null) {
            return aVar.f(th2);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        return this.f45681a.cancel(z11);
    }

    public final <T> d<T> d(p0.a<? super V, T> aVar, Executor executor) {
        return (d) n.x(this, aVar, executor);
    }

    public final <T> d<T> e(l1.a<? super V, T> aVar, Executor executor) {
        return (d) n.y(this, aVar, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return this.f45681a.get();
    }

    @Override // com.google.common.util.concurrent.f
    public void h(Runnable runnable, Executor executor) {
        this.f45681a.h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f45681a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f45681a.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f45681a.get(j11, timeUnit);
    }

    d() {
        this.f45681a = androidx.concurrent.futures.c.a(new a());
    }
}
