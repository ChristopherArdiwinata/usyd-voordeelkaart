package io.grpc.internal;

import c30.n0;
import io.grpc.internal.j;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: BackoffPolicyRetryScheduler.java */
/* JADX INFO: loaded from: classes5.dex */
final class l implements e2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f39265f = Logger.getLogger(l.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f39266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c30.n0 f39267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.a f39268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f39269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n0.d f39270e;

    l(j.a aVar, ScheduledExecutorService scheduledExecutorService, c30.n0 n0Var) {
        this.f39268c = aVar;
        this.f39266a = scheduledExecutorService;
        this.f39267b = n0Var;
    }

    public static /* synthetic */ void b(l lVar) {
        n0.d dVar = lVar.f39270e;
        if (dVar != null && dVar.b()) {
            lVar.f39270e.a();
        }
        lVar.f39269d = null;
    }

    @Override // io.grpc.internal.e2
    public void a(Runnable runnable) {
        this.f39267b.e();
        if (this.f39269d == null) {
            this.f39269d = this.f39268c.get();
        }
        n0.d dVar = this.f39270e;
        if (dVar == null || !dVar.b()) {
            long jA = this.f39269d.a();
            this.f39270e = this.f39267b.c(runnable, jA, TimeUnit.NANOSECONDS, this.f39266a);
            f39265f.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jA));
        }
    }

    @Override // io.grpc.internal.e2
    public void reset() {
        this.f39267b.e();
        this.f39267b.execute(new Runnable() { // from class: io.grpc.internal.k
            @Override // java.lang.Runnable
            public final void run() {
                l.b(this.f39260a);
            }
        });
    }
}
