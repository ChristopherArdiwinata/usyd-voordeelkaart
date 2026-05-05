package com.google.common.util.concurrent;

import ct.o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends d {

    /* JADX INFO: compiled from: Futures.java */
    private static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f18686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<? super V> f18687b;

        a(Future<V> future, b<? super V> bVar) {
            this.f18686a = future;
            this.f18687b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.f18686a;
            if ((future instanceof ht.a) && (thA = ht.b.a((ht.a) future)) != null) {
                this.f18687b.b(thA);
                return;
            }
            try {
                this.f18687b.a(c.b(this.f18686a));
            } catch (ExecutionException e11) {
                this.f18687b.b(e11.getCause());
            } catch (Throwable th2) {
                this.f18687b.b(th2);
            }
        }

        public String toString() {
            return ct.i.c(this).k(this.f18687b).toString();
        }
    }

    public static <V> void a(f<V> fVar, b<? super V> bVar, Executor executor) {
        o.n(bVar);
        fVar.h(new a(fVar, bVar), executor);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        o.w(future.isDone(), "Future was expected to be done: %s", future);
        return (V) i.a(future);
    }
}
