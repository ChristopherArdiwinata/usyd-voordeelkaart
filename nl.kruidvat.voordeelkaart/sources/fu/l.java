package fu;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DefaultTokenRefresher.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f30688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f30689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f30690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ScheduledFuture<?> f30691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile long f30692e = -1;

    l(@NonNull i iVar, @du.c Executor executor, @du.b ScheduledExecutorService scheduledExecutorService) {
        this.f30688a = (i) kq.q.l(iVar);
        this.f30689b = executor;
        this.f30690c = scheduledExecutorService;
    }

    private long d() {
        if (this.f30692e == -1) {
            return 30L;
        }
        if (this.f30692e * 2 < 960) {
            return this.f30692e * 2;
        }
        return 960L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f30688a.k().e(this.f30689b, new sr.f() { // from class: fu.k
            @Override // sr.f
            public final void d(Exception exc) {
                this.f30687a.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        c();
        this.f30692e = d();
        this.f30691d = this.f30690c.schedule(new j(this), this.f30692e, TimeUnit.SECONDS);
    }

    public void c() {
        if (this.f30691d == null || this.f30691d.isDone()) {
            return;
        }
        this.f30691d.cancel(false);
    }

    public void f(long j11) {
        c();
        this.f30692e = -1L;
        this.f30691d = this.f30690c.schedule(new j(this), Math.max(0L, j11), TimeUnit.MILLISECONDS);
    }
}
