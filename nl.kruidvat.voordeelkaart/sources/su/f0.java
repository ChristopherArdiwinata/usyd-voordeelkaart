package su;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ExecutorUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f69483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicLong f69484b;

        /* JADX INFO: renamed from: su.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorUtils.java */
        class C1060a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f69485a;

            C1060a(Runnable runnable) {
                this.f69485a = runnable;
            }

            @Override // su.d
            public void a() {
                this.f69485a.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.f69483a = str;
            this.f69484b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C1060a(runnable));
            threadNewThread.setName(this.f69483a + this.f69484b.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f69487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExecutorService f69488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f69489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TimeUnit f69490d;

        b(String str, ExecutorService executorService, long j11, TimeUnit timeUnit) {
            this.f69487a = str;
            this.f69488b = executorService;
            this.f69489c = j11;
            this.f69490d = timeUnit;
        }

        @Override // su.d
        public void a() {
            try {
                pu.g.f().b("Executing shutdown hook for " + this.f69487a);
                this.f69488b.shutdown();
                if (this.f69488b.awaitTermination(this.f69489c, this.f69490d)) {
                    return;
                }
                pu.g.f().b(this.f69487a + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f69488b.shutdownNow();
            } catch (InterruptedException unused) {
                pu.g.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f69487a));
                this.f69488b.shutdownNow();
            }
        }
    }

    private static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    private static void b(String str, ExecutorService executorService, long j11, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j11, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceE = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceE);
        return executorServiceE;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    private static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
