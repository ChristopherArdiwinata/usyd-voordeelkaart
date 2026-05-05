package io.grpc.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Rescheduler.java */
/* JADX INFO: loaded from: classes5.dex */
final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f38774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f38775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f38776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ct.s f38777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f38778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduledFuture<?> f38780g;

    /* JADX INFO: compiled from: Rescheduler.java */
    private final class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!b2.this.f38779f) {
                b2.this.f38780g = null;
                return;
            }
            long j11 = b2.this.j();
            if (b2.this.f38778e - j11 > 0) {
                b2 b2Var = b2.this;
                b2Var.f38780g = b2Var.f38774a.schedule(new c(), b2.this.f38778e - j11, TimeUnit.NANOSECONDS);
            } else {
                b2.this.f38779f = false;
                b2.this.f38780g = null;
                b2.this.f38776c.run();
            }
        }
    }

    /* JADX INFO: compiled from: Rescheduler.java */
    private final class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b2.this.f38775b.execute(new b());
        }
    }

    b2(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, ct.s sVar) {
        this.f38776c = runnable;
        this.f38775b = executor;
        this.f38774a = scheduledExecutorService;
        this.f38777d = sVar;
        sVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long j() {
        return this.f38777d.d(TimeUnit.NANOSECONDS);
    }

    void i(boolean z11) {
        ScheduledFuture<?> scheduledFuture;
        this.f38779f = false;
        if (!z11 || (scheduledFuture = this.f38780g) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f38780g = null;
    }

    void k(long j11, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j11);
        long j12 = j() + nanos;
        this.f38779f = true;
        if (j12 - this.f38778e < 0 || this.f38780g == null) {
            ScheduledFuture<?> scheduledFuture = this.f38780g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.f38780g = this.f38774a.schedule(new c(), nanos, TimeUnit.NANOSECONDS);
        }
        this.f38778e = j12;
    }
}
