package vv;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: ThrottledForwardingExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
class v implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f82035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Semaphore f82036b;

    v(int i11, Executor executor) {
        this.f82036b = new Semaphore(i11);
        this.f82035a = executor;
    }

    public static /* synthetic */ void a(v vVar, Runnable runnable) {
        vVar.getClass();
        runnable.run();
        vVar.f82036b.release();
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        if (!this.f82036b.tryAcquire()) {
            runnable.run();
            return;
        }
        try {
            this.f82035a.execute(new Runnable() { // from class: vv.u
                @Override // java.lang.Runnable
                public final void run() {
                    v.a(this.f82033a, runnable);
                }
            });
        } catch (RejectedExecutionException unused) {
            runnable.run();
        }
    }
}
