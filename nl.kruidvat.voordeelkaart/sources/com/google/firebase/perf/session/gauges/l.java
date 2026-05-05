package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.o;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MemoryGaugeCollector.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final kw.a f19990f = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f19991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue<qw.b> f19992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runtime f19993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScheduledFuture f19994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f19995e;

    l() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    public static /* synthetic */ void a(l lVar, com.google.firebase.perf.util.l lVar2) {
        qw.b bVarJ = lVar.j(lVar2);
        if (bVarJ != null) {
            lVar.f19992b.add(bVarJ);
        }
    }

    public static /* synthetic */ void b(l lVar, com.google.firebase.perf.util.l lVar2) {
        qw.b bVarJ = lVar.j(lVar2);
        if (bVarJ != null) {
            lVar.f19992b.add(bVarJ);
        }
    }

    private int d() {
        return o.c(com.google.firebase.perf.util.k.BYTES.b(this.f19993c.totalMemory() - this.f19993c.freeMemory()));
    }

    public static boolean e(long j11) {
        return j11 <= 0;
    }

    private synchronized void f(final com.google.firebase.perf.util.l lVar) {
        try {
            this.f19991a.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.k
                @Override // java.lang.Runnable
                public final void run() {
                    l.b(this.f19988a, lVar);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            f19990f.j("Unable to collect Memory Metric: " + e11.getMessage());
        }
    }

    private synchronized void g(long j11, final com.google.firebase.perf.util.l lVar) {
        this.f19995e = j11;
        try {
            this.f19994d = this.f19991a.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.j
                @Override // java.lang.Runnable
                public final void run() {
                    l.a(this.f19986a, lVar);
                }
            }, 0L, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            f19990f.j("Unable to start collecting Memory Metrics: " + e11.getMessage());
        }
    }

    private qw.b j(com.google.firebase.perf.util.l lVar) {
        if (lVar == null) {
            return null;
        }
        return qw.b.c0().B(lVar.e()).C(d()).build();
    }

    public void c(com.google.firebase.perf.util.l lVar) {
        f(lVar);
    }

    public void h(long j11, com.google.firebase.perf.util.l lVar) {
        if (e(j11)) {
            return;
        }
        if (this.f19994d == null) {
            g(j11, lVar);
        } else if (this.f19995e != j11) {
            i();
            g(j11, lVar);
        }
    }

    public void i() {
        ScheduledFuture scheduledFuture = this.f19994d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f19994d = null;
        this.f19995e = -1L;
    }

    l(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.f19994d = null;
        this.f19995e = -1L;
        this.f19991a = scheduledExecutorService;
        this.f19992b = new ConcurrentLinkedQueue<>();
        this.f19993c = runtime;
    }
}
