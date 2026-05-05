package tu;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import sr.j;
import sr.l0;
import sr.m;

/* JADX INFO: compiled from: CrashlyticsWorker.java */
/* JADX INFO: loaded from: classes4.dex */
public class e implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f74196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f74197b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j<?> f74198c = m.f(null);

    e(ExecutorService executorService) {
        this.f74196a = executorService;
    }

    public static /* synthetic */ j a(Runnable runnable, j jVar) {
        runnable.run();
        return m.f(null);
    }

    public static /* synthetic */ j b(Callable callable, j jVar) {
        return (j) callable.call();
    }

    public ExecutorService c() {
        return this.f74196a;
    }

    public j<Void> d(final Runnable runnable) {
        j jVarJ;
        synchronized (this.f74197b) {
            jVarJ = this.f74198c.j(this.f74196a, new sr.c() { // from class: tu.d
                @Override // sr.c
                public final Object a(j jVar) {
                    return e.a(runnable, jVar);
                }
            });
            this.f74198c = jVarJ;
        }
        return jVarJ;
    }

    public <T> j<T> e(final Callable<j<T>> callable) {
        l0 l0Var;
        synchronized (this.f74197b) {
            l0Var = (j<T>) this.f74198c.j(this.f74196a, new sr.c() { // from class: tu.c
                @Override // sr.c
                public final Object a(j jVar) {
                    return e.b(callable, jVar);
                }
            });
            this.f74198c = l0Var;
        }
        return l0Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f74196a.execute(runnable);
    }
}
