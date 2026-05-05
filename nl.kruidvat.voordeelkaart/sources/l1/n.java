package l1;

import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import l1.o;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p0.a<?, ?> f45704a = new b();

    /* JADX INFO: Add missing generic type declarations: [I, O] */
    /* JADX INFO: compiled from: Futures.java */
    class a<I, O> implements l1.a<I, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p0.a f45705a;

        a(p0.a aVar) {
            this.f45705a = aVar;
        }

        @Override // l1.a
        public com.google.common.util.concurrent.f<O> apply(I i11) {
            return n.p(this.f45705a.apply(i11));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: compiled from: Futures.java */
    class c<I> implements l1.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f45706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p0.a f45707b;

        c(c.a aVar, p0.a aVar2) {
            this.f45706a = aVar;
            this.f45707b = aVar2;
        }

        @Override // l1.c
        public void a(I i11) {
            try {
                this.f45706a.c(this.f45707b.apply(i11));
            } catch (Throwable th2) {
                this.f45706a.f(th2);
            }
        }

        @Override // l1.c
        public void b(Throwable th2) {
            this.f45706a.f(th2);
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f45708a;

        d(com.google.common.util.concurrent.f fVar) {
            this.f45708a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45708a.cancel(true);
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    private static final class e<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f45709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l1.c<? super V> f45710b;

        e(Future<V> future, l1.c<? super V> cVar) {
            this.f45709a = future;
            this.f45710b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f45710b.a(n.l(this.f45709a));
            } catch (Error e11) {
                e = e11;
                this.f45710b.b(e);
            } catch (RuntimeException e12) {
                e = e12;
                this.f45710b.b(e);
            } catch (ExecutionException e13) {
                Throwable cause = e13.getCause();
                if (cause == null) {
                    this.f45710b.b(e13);
                } else {
                    this.f45710b.b(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f45710b;
        }
    }

    public static /* synthetic */ Object a(final com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z11, long j11, final c.a aVar) {
        t(fVar, aVar);
        if (!fVar.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: l1.l
                @Override // java.lang.Runnable
                public final void run() {
                    n.h(aVar, obj, z11, fVar);
                }
            }, j11, TimeUnit.MILLISECONDS);
            fVar.h(new Runnable() { // from class: l1.m
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, k1.a.a());
        }
        return "TimeoutFuture[" + fVar + "]";
    }

    public static /* synthetic */ Object c(com.google.common.util.concurrent.f fVar, c.a aVar) {
        v(false, fVar, f45704a, aVar, k1.a.a());
        return "nonCancellationPropagating[" + fVar + "]";
    }

    public static /* synthetic */ Object d(final com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, final long j11, final c.a aVar) {
        t(fVar, aVar);
        if (!fVar.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: l1.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(aVar.f(new TimeoutException("Future[" + fVar + "] is not done within " + j11 + " ms.")));
                }
            }, j11, TimeUnit.MILLISECONDS);
            fVar.h(new Runnable() { // from class: l1.j
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, k1.a.a());
        }
        return "TimeoutFuture[" + fVar + "]";
    }

    public static /* synthetic */ Object f(com.google.common.util.concurrent.f fVar, final c.a aVar) {
        fVar.h(new Runnable() { // from class: l1.g
            @Override // java.lang.Runnable
            public final void run() {
                aVar.c(null);
            }
        }, k1.a.a());
        return "transformVoidFuture [" + fVar + "]";
    }

    public static /* synthetic */ void h(c.a aVar, Object obj, boolean z11, com.google.common.util.concurrent.f fVar) {
        aVar.c(obj);
        if (z11) {
            fVar.cancel(true);
        }
    }

    public static <V> void j(com.google.common.util.concurrent.f<V> fVar, l1.c<? super V> cVar, Executor executor) {
        n7.g.g(cVar);
        fVar.h(new e(fVar, cVar), executor);
    }

    public static <V> com.google.common.util.concurrent.f<List<V>> k(Collection<? extends com.google.common.util.concurrent.f<? extends V>> collection) {
        return new p(new ArrayList(collection), true, k1.a.a());
    }

    public static <V> V l(Future<V> future) throws ExecutionException {
        n7.g.j(future.isDone(), "Future was expected to be done, " + future);
        return (V) m(future);
    }

    public static <V> V m(Future<V> future) throws ExecutionException {
        V v11;
        boolean z11 = false;
        while (true) {
            try {
                v11 = future.get();
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        return v11;
    }

    public static <V> com.google.common.util.concurrent.f<V> n(Throwable th2) {
        return new o.a(th2);
    }

    public static <V> ScheduledFuture<V> o(Throwable th2) {
        return new o.b(th2);
    }

    public static <V> com.google.common.util.concurrent.f<V> p(V v11) {
        return v11 == null ? o.a() : new o.c(v11);
    }

    public static <V> com.google.common.util.concurrent.f<V> q(final long j11, final ScheduledExecutorService scheduledExecutorService, final com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: l1.h
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return n.d(fVar, scheduledExecutorService, j11, aVar);
            }
        });
    }

    public static <V> com.google.common.util.concurrent.f<V> r(final long j11, final ScheduledExecutorService scheduledExecutorService, final V v11, final boolean z11, final com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: l1.k
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return n.a(fVar, scheduledExecutorService, v11, z11, j11, aVar);
            }
        });
    }

    public static <V> com.google.common.util.concurrent.f<V> s(final com.google.common.util.concurrent.f<V> fVar) {
        n7.g.g(fVar);
        return fVar.isDone() ? fVar : androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: l1.e
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return n.c(fVar, aVar);
            }
        });
    }

    public static <V> void t(com.google.common.util.concurrent.f<V> fVar, c.a<V> aVar) {
        u(fVar, f45704a, aVar, k1.a.a());
    }

    public static <I, O> void u(com.google.common.util.concurrent.f<I> fVar, p0.a<? super I, ? extends O> aVar, c.a<O> aVar2, Executor executor) {
        v(true, fVar, aVar, aVar2, executor);
    }

    private static <I, O> void v(boolean z11, com.google.common.util.concurrent.f<I> fVar, p0.a<? super I, ? extends O> aVar, c.a<O> aVar2, Executor executor) {
        n7.g.g(fVar);
        n7.g.g(aVar);
        n7.g.g(aVar2);
        n7.g.g(executor);
        j(fVar, new c(aVar2, aVar), executor);
        if (z11) {
            aVar2.a(new d(fVar), k1.a.a());
        }
    }

    public static <V> com.google.common.util.concurrent.f<List<V>> w(Collection<? extends com.google.common.util.concurrent.f<? extends V>> collection) {
        return new p(new ArrayList(collection), false, k1.a.a());
    }

    public static <I, O> com.google.common.util.concurrent.f<O> x(com.google.common.util.concurrent.f<I> fVar, p0.a<? super I, ? extends O> aVar, Executor executor) {
        n7.g.g(aVar);
        return y(fVar, new a(aVar), executor);
    }

    public static <I, O> com.google.common.util.concurrent.f<O> y(com.google.common.util.concurrent.f<I> fVar, l1.a<? super I, ? extends O> aVar, Executor executor) {
        l1.b bVar = new l1.b(aVar, fVar);
        fVar.h(bVar, executor);
        return bVar;
    }

    public static <V> com.google.common.util.concurrent.f<Void> z(final com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: l1.f
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return n.f(fVar, aVar);
            }
        });
    }

    /* JADX INFO: compiled from: Futures.java */
    class b implements p0.a<Object, Object> {
        b() {
        }

        @Override // p0.a
        public Object apply(Object obj) {
            return obj;
        }
    }
}
