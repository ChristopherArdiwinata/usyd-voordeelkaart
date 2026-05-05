package k1;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f42935a;

    b() {
    }

    static Executor a() {
        if (f42935a != null) {
            return f42935a;
        }
        synchronized (b.class) {
            try {
                if (f42935a == null) {
                    f42935a = new b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42935a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
