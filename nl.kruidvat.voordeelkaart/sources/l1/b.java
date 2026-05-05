package l1;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ChainingListenableFuture.java */
/* JADX INFO: loaded from: classes.dex */
class b<I, O> extends d<O> implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l1.a<? super I, ? extends O> f45674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BlockingQueue<Boolean> f45675d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CountDownLatch f45676e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.common.util.concurrent.f<? extends I> f45677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile com.google.common.util.concurrent.f<? extends O> f45678g;

    /* JADX INFO: compiled from: ChainingListenableFuture.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f45679a;

        a(com.google.common.util.concurrent.f fVar) {
            this.f45679a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        b.this.b(n.m(this.f45679a));
                    } catch (CancellationException unused) {
                        b.this.cancel(false);
                    }
                } catch (ExecutionException e11) {
                    b.this.c(e11.getCause());
                }
            } finally {
                b.this.f45678g = null;
            }
        }
    }

    b(l1.a<? super I, ? extends O> aVar, com.google.common.util.concurrent.f<? extends I> fVar) {
        this.f45674c = (l1.a) n7.g.g(aVar);
        this.f45677f = (com.google.common.util.concurrent.f) n7.g.g(fVar);
    }

    private void f(Future<?> future, boolean z11) {
        if (future != null) {
            future.cancel(z11);
        }
    }

    private <E> void g(BlockingQueue<E> blockingQueue, E e11) {
        boolean z11 = false;
        while (true) {
            try {
                blockingQueue.put(e11);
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
    }

    private <E> E i(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z11 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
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
        return eTake;
    }

    @Override // l1.d, java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        if (!super.cancel(z11)) {
            return false;
        }
        g(this.f45675d, Boolean.valueOf(z11));
        f(this.f45677f, z11);
        f(this.f45678g, z11);
        return true;
    }

    @Override // l1.d, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            com.google.common.util.concurrent.f<? extends I> fVar = this.f45677f;
            if (fVar != null) {
                fVar.get();
            }
            this.f45676e.await();
            com.google.common.util.concurrent.f<? extends O> fVar2 = this.f45678g;
            if (fVar2 != null) {
                fVar2.get();
            }
        }
        return (O) super.get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.common.util.concurrent.f<? extends I>, l1.a<? super I, ? extends O>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.util.concurrent.f<? extends I>, l1.a<? super I, ? extends O>] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.common.util.concurrent.f<? extends I>, l1.a<? super I, ? extends O>] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r02;
        ?? r03 = (l1.a<? super I, ? extends O>) null;
        try {
            try {
                try {
                    try {
                        try {
                            com.google.common.util.concurrent.f<? extends O> fVarApply = this.f45674c.apply(n.m(this.f45677f));
                            this.f45678g = fVarApply;
                            if (isCancelled()) {
                                fVarApply.cancel(((Boolean) i(this.f45675d)).booleanValue());
                                this.f45678g = null;
                            } else {
                                fVarApply.h(new a(fVarApply), k1.a.a());
                            }
                        } catch (Exception e11) {
                            c(e11);
                            r02 = r03;
                        }
                    } catch (Error e12) {
                        c(e12);
                        r02 = r03;
                    }
                } finally {
                    this.f45674c = (l1.a<? super I, ? extends O>) r03;
                    this.f45677f = (com.google.common.util.concurrent.f<? extends I>) r03;
                    this.f45676e.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e13) {
                c(e13.getCause());
            }
        } catch (UndeclaredThrowableException e14) {
            c(e14.getCause());
            r02 = r03;
        }
    }

    @Override // l1.d, java.util.concurrent.Future
    public O get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j11 = timeUnit2.convert(j11, timeUnit);
                timeUnit = timeUnit2;
            }
            com.google.common.util.concurrent.f<? extends I> fVar = this.f45677f;
            if (fVar != null) {
                long jNanoTime = System.nanoTime();
                fVar.get(j11, timeUnit);
                j11 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f45676e.await(j11, timeUnit)) {
                j11 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                com.google.common.util.concurrent.f<? extends O> fVar2 = this.f45678g;
                if (fVar2 != null) {
                    fVar2.get(j11, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j11, timeUnit);
    }
}
