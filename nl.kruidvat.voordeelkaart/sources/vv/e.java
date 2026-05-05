package vv;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import vv.e;

/* JADX INFO: compiled from: AsyncQueue.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<d> f81974c = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f81973b = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f81972a = new c();

    /* JADX INFO: compiled from: AsyncQueue.java */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f81975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f81976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f81977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ScheduledFuture f81978d;

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            e.this.n();
            if (this.f81978d != null) {
                e();
                this.f81977c.run();
            }
        }

        private void e() {
            vv.b.c(this.f81978d != null, "Caller should have verified scheduledFuture is non-null.", new Object[0]);
            this.f81978d = null;
            e.this.m(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(long j11) {
            this.f81978d = e.this.f81972a.schedule(new Runnable() { // from class: vv.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81989a.d();
                }
            }, j11, TimeUnit.MILLISECONDS);
        }

        public void c() {
            e.this.n();
            ScheduledFuture scheduledFuture = this.f81978d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                e();
            }
        }

        private b(d dVar, long j11, Runnable runnable) {
            this.f81975a = dVar;
            this.f81976b = j11;
            this.f81977c = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AsyncQueue.java */
    class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScheduledThreadPoolExecutor f81980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f81981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Thread f81982c;

        /* JADX INFO: compiled from: AsyncQueue.java */
        class a extends ScheduledThreadPoolExecutor implements AutoCloseable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e f81984a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i11, ThreadFactory threadFactory, e eVar) {
                super(i11, threadFactory);
                this.f81984a = eVar;
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void afterExecute(Runnable runnable, Throwable th2) {
                super.afterExecute(runnable, th2);
                if (th2 == null && (runnable instanceof Future)) {
                    Future future = (Future) runnable;
                    try {
                        if (future.isDone()) {
                            future.get();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    } catch (CancellationException unused2) {
                    } catch (ExecutionException e11) {
                        th2 = e11.getCause();
                    }
                }
                if (th2 != null) {
                    e.this.l(th2);
                }
            }

            @Override // java.lang.AutoCloseable
            public /* synthetic */ void close() {
                t0.j.a(this);
            }
        }

        /* JADX INFO: compiled from: AsyncQueue.java */
        private class b implements Runnable, ThreadFactory {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CountDownLatch f81986a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Runnable f81987b;

            private b() {
                this.f81986a = new CountDownLatch(1);
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull Runnable runnable) {
                vv.b.c(this.f81987b == null, "Only one thread may be created in an AsyncQueue.", new Object[0]);
                this.f81987b = runnable;
                this.f81986a.countDown();
                return c.this.f81982c;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f81986a.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                this.f81987b.run();
            }
        }

        c() {
            b bVar = new b();
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(bVar);
            this.f81982c = threadNewThread;
            threadNewThread.setName("FirestoreWorker");
            threadNewThread.setDaemon(true);
            threadNewThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: vv.g
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th2) {
                    e.this.l(th2);
                }
            });
            a aVar = new a(1, bVar, e.this);
            this.f81980a = aVar;
            aVar.setKeepAliveTime(3L, TimeUnit.SECONDS);
            this.f81981b = false;
        }

        public static /* synthetic */ void a(sr.k kVar, Callable callable) {
            try {
                kVar.c(callable.call());
            } catch (Exception e11) {
                kVar.b(e11);
                throw new RuntimeException(e11);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> sr.j<T> h(final Callable<T> callable) {
            final sr.k kVar = new sr.k();
            try {
                execute(new Runnable() { // from class: vv.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.c.a(kVar, callable);
                    }
                });
            } catch (RejectedExecutionException unused) {
                r.d(e.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
            }
            return kVar.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean i() {
            return this.f81981b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            this.f81980a.shutdownNow();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized ScheduledFuture<?> schedule(Runnable runnable, long j11, TimeUnit timeUnit) {
            if (this.f81981b) {
                return null;
            }
            return this.f81980a.schedule(runnable, j11, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(Runnable runnable) {
            if (!this.f81981b) {
                this.f81980a.execute(runnable);
            }
        }
    }

    /* JADX INFO: compiled from: AsyncQueue.java */
    public enum d {
        ALL,
        LISTEN_STREAM_IDLE,
        LISTEN_STREAM_CONNECTION_BACKOFF,
        WRITE_STREAM_IDLE,
        WRITE_STREAM_CONNECTION_BACKOFF,
        HEALTH_CHECK_TIMEOUT,
        ONLINE_STATE_TIMEOUT,
        GARBAGE_COLLECTION,
        RETRY_TRANSACTION,
        CONNECTIVITY_ATTEMPT_TIMER,
        INDEX_BACKFILL
    }

    public static /* synthetic */ Void a(Runnable runnable) {
        runnable.run();
        return null;
    }

    public static /* synthetic */ void b(Throwable th2) {
        if (!(th2 instanceof OutOfMemoryError)) {
            throw new RuntimeException("Internal error in Cloud Firestore (26.1.0).", th2);
        }
        OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (26.1.0) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
        outOfMemoryError.initCause(th2);
        throw outOfMemoryError;
    }

    private b e(d dVar, long j11, Runnable runnable) {
        b bVar = new b(dVar, System.currentTimeMillis() + j11, runnable);
        bVar.f(j11);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(b bVar) {
        vv.b.c(this.f81973b.remove(bVar), "Delayed task not found.", new Object[0]);
    }

    public sr.j<Void> f(final Runnable runnable) {
        return g(new Callable() { // from class: vv.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e.a(runnable);
            }
        });
    }

    public <T> sr.j<T> g(Callable<T> callable) {
        return this.f81972a.h(callable);
    }

    public b h(d dVar, long j11, Runnable runnable) {
        if (this.f81974c.contains(dVar)) {
            j11 = 0;
        }
        b bVarE = e(dVar, j11, runnable);
        this.f81973b.add(bVarE);
        return bVarE;
    }

    public void i(Runnable runnable) {
        f(runnable);
    }

    public Executor j() {
        return this.f81972a;
    }

    public boolean k() {
        return this.f81972a.i();
    }

    public void l(final Throwable th2) {
        this.f81972a.j();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: vv.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(th2);
            }
        });
    }

    public void n() {
        Thread threadCurrentThread = Thread.currentThread();
        if (this.f81972a.f81982c != threadCurrentThread) {
            throw vv.b.a("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", this.f81972a.f81982c.getName(), Long.valueOf(this.f81972a.f81982c.getId()), threadCurrentThread.getName(), Long.valueOf(threadCurrentThread.getId()));
        }
    }
}
