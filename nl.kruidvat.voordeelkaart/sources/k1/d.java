package k1;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: HighPriorityExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f42948b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f42949a = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: compiled from: HighPriorityExecutor.java */
    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    d() {
    }

    static Executor a() {
        if (f42948b != null) {
            return f42948b;
        }
        synchronized (d.class) {
            try {
                if (f42948b == null) {
                    f42948b = new d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42948b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f42949a.execute(runnable);
    }
}
