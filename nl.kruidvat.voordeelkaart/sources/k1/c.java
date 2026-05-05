package k1;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.concurrent.futures.c;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import l1.n;
import t0.j;

/* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<ScheduledExecutorService> f42936b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f42937a;

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    class a extends ThreadLocal<ScheduledExecutorService> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return k1.a.d();
            }
            if (Looper.myLooper() != null) {
                return new c(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f42938a;

        b(Runnable runnable) {
            this.f42938a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.f42938a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: k1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    private static class RunnableScheduledFutureC0611c<V> implements RunnableScheduledFuture<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<c.a<V>> f42940a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f42941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Callable<V> f42942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final com.google.common.util.concurrent.f<V> f42943d;

        /* JADX INFO: renamed from: k1.c$c$a */
        /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
        class a implements c.InterfaceC0062c<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Handler f42944a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Callable f42945b;

            /* JADX INFO: renamed from: k1.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
            class RunnableC0612a implements Runnable {
                RunnableC0612a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (RunnableScheduledFutureC0611c.this.f42940a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f42944a.removeCallbacks(RunnableScheduledFutureC0611c.this);
                    }
                }
            }

            a(Handler handler, Callable callable) {
                this.f42944a = handler;
                this.f42945b = callable;
            }

            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public Object a(c.a<V> aVar) throws RejectedExecutionException {
                aVar.a(new RunnableC0612a(), k1.a.a());
                RunnableScheduledFutureC0611c.this.f42940a.set(aVar);
                return "HandlerScheduledFuture-" + this.f42945b.toString();
            }
        }

        RunnableScheduledFutureC0611c(Handler handler, long j11, Callable<V> callable) {
            this.f42941b = j11;
            this.f42942c = callable;
            this.f42943d = androidx.concurrent.futures.c.a(new a(handler, callable));
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            return this.f42943d.cancel(z11);
        }

        @Override // java.util.concurrent.Future
        public V get() throws ExecutionException, InterruptedException {
            return this.f42943d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f42941b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f42943d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f42943d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            c.a andSet = this.f42940a.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.c(this.f42942c.call());
                } catch (Exception e11) {
                    andSet.f(e11);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public V get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f42943d.get(j11, timeUnit);
        }
    }

    c(Handler handler) {
        this.f42937a = handler;
    }

    private RejectedExecutionException e() {
        return new RejectedExecutionException(this.f42937a + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        j.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f42937a.post(runnable)) {
            throw e();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j11, TimeUnit timeUnit) {
        return schedule(new b(runnable), j11, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j11, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j11, timeUnit);
        RunnableScheduledFutureC0611c runnableScheduledFutureC0611c = new RunnableScheduledFutureC0611c(this.f42937a, jUptimeMillis, callable);
        return this.f42937a.postAtTime(runnableScheduledFutureC0611c, jUptimeMillis) ? runnableScheduledFutureC0611c : n.o(e());
    }
}
