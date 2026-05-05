package pp;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f61855a;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f61856a;

        a(Runnable runnable) {
            this.f61856a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f61856a.run();
            } catch (Exception e11) {
                tp.a.d("Executor", "Background execution failure.", e11);
            }
        }
    }

    n(Executor executor) {
        this.f61855a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f61855a.execute(new a(runnable));
    }
}
