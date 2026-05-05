package rx;

import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f66380b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f66381c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final o f66379a = new o();

    @NonNull
    public <T> sr.j<T> a(@NonNull final Executor executor, @NonNull final Callable<T> callable, @NonNull final sr.a aVar) {
        kq.q.p(this.f66380b.get() > 0);
        if (aVar.a()) {
            return sr.m.d();
        }
        final sr.b bVar = new sr.b();
        final sr.k kVar = new sr.k(bVar.b());
        this.f66379a.a(new Executor() { // from class: rx.z
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e11) {
                    if (aVar.a()) {
                        bVar.a();
                    } else {
                        kVar.b(e11);
                    }
                    throw e11;
                }
            }
        }, new Runnable() { // from class: rx.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f66356a.g(aVar, bVar, callable, kVar);
            }
        });
        return kVar.a();
    }

    public abstract void b() throws MlKitException;

    public void c() {
        this.f66380b.incrementAndGet();
    }

    protected abstract void d();

    public void e(@NonNull Executor executor) {
        f(executor);
    }

    @NonNull
    public sr.j<Void> f(@NonNull Executor executor) {
        kq.q.p(this.f66380b.get() > 0);
        final sr.k kVar = new sr.k();
        this.f66379a.a(executor, new Runnable() { // from class: rx.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f66424a.h(kVar);
            }
        });
        return kVar.a();
    }

    final /* synthetic */ void g(sr.a aVar, sr.b bVar, Callable callable, sr.k kVar) {
        try {
            if (aVar.a()) {
                bVar.a();
                return;
            }
            try {
                if (!this.f66381c.get()) {
                    b();
                    this.f66381c.set(true);
                }
                if (aVar.a()) {
                    bVar.a();
                    return;
                }
                Object objCall = callable.call();
                if (aVar.a()) {
                    bVar.a();
                } else {
                    kVar.c(objCall);
                }
            } catch (RuntimeException e11) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e11);
            }
        } catch (Exception e12) {
            if (aVar.a()) {
                bVar.a();
            } else {
                kVar.b(e12);
            }
        }
    }

    final /* synthetic */ void h(sr.k kVar) {
        int iDecrementAndGet = this.f66380b.decrementAndGet();
        kq.q.p(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            d();
            this.f66381c.set(false);
        }
        ar.b0.a();
        kVar.c(null);
    }
}
