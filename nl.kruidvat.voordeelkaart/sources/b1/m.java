package b1;

import android.os.Process;
import b1.m;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CameraExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f9467c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9468a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadPoolExecutor f9469b = b();

    /* JADX INFO: compiled from: CameraExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f9470a = new AtomicInteger(0);

        a() {
        }

        public static /* synthetic */ void a(Runnable runnable) {
            Process.setThreadPriority(-3);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: b1.l
                @Override // java.lang.Runnable
                public final void run() {
                    m.a.a(runnable);
                }
            });
            thread.setPriority(7);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f9470a.getAndIncrement())));
            return thread;
        }
    }

    private static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f9467c);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: b1.k
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                y0.c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    void c() {
        synchronized (this.f9468a) {
            try {
                if (!this.f9469b.isShutdown()) {
                    this.f9469b.shutdown();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void d(i1.c0 c0Var) {
        ThreadPoolExecutor threadPoolExecutor;
        n7.g.g(c0Var);
        synchronized (this.f9468a) {
            try {
                if (this.f9469b.isShutdown()) {
                    this.f9469b = b();
                }
                threadPoolExecutor = this.f9469b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iMax = Math.max(1, c0Var.d().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        n7.g.g(runnable);
        synchronized (this.f9468a) {
            this.f9469b.execute(runnable);
        }
    }
}
