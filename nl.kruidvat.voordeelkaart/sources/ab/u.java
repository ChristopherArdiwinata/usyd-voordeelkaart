package ab;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class u implements bb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f1358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f1359c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<a> f1357a = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f1360d = new Object();

    /* JADX INFO: compiled from: SerialExecutorImpl.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u f1361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f1362b;

        a(u uVar, Runnable runnable) {
            this.f1361a = uVar;
            this.f1362b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1362b.run();
                synchronized (this.f1361a.f1360d) {
                    this.f1361a.a();
                }
            } catch (Throwable th2) {
                synchronized (this.f1361a.f1360d) {
                    this.f1361a.a();
                    throw th2;
                }
            }
        }
    }

    public u(Executor executor) {
        this.f1358b = executor;
    }

    void a() {
        a aVarPoll = this.f1357a.poll();
        this.f1359c = aVarPoll;
        if (aVarPoll != null) {
            this.f1358b.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f1360d) {
            try {
                this.f1357a.add(new a(this, runnable));
                if (this.f1359c == null) {
                    a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
