package k1;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: IoExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f42951b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f42952a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: compiled from: IoExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f42953a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f42953a.getAndIncrement())));
            return thread;
        }
    }

    e() {
    }

    static Executor a() {
        if (f42951b != null) {
            return f42951b;
        }
        synchronized (e.class) {
            try {
                if (f42951b == null) {
                    f42951b = new e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42951b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f42952a.execute(runnable);
    }
}
