package io.grpc.internal;

import io.grpc.internal.t;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: KeepAliveManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class c1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f38839l = TimeUnit.SECONDS.toNanos(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f38840m = TimeUnit.MILLISECONDS.toNanos(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f38841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ct.s f38842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f38843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f38844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f38845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ScheduledFuture<?> f38846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduledFuture<?> f38847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f38848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f38849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f38850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f38851k;

    /* JADX INFO: compiled from: KeepAliveManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            synchronized (c1.this) {
                try {
                    e eVar = c1.this.f38845e;
                    e eVar2 = e.DISCONNECTED;
                    if (eVar != eVar2) {
                        c1.this.f38845e = eVar2;
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z11) {
                c1.this.f38843c.b();
            }
        }
    }

    /* JADX INFO: compiled from: KeepAliveManager.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            synchronized (c1.this) {
                try {
                    c1.this.f38847g = null;
                    e eVar = c1.this.f38845e;
                    e eVar2 = e.PING_SCHEDULED;
                    if (eVar == eVar2) {
                        c1.this.f38845e = e.PING_SENT;
                        c1 c1Var = c1.this;
                        c1Var.f38846f = c1Var.f38841a.schedule(c1.this.f38848h, c1.this.f38851k, TimeUnit.NANOSECONDS);
                        z11 = true;
                    } else {
                        if (c1.this.f38845e == e.PING_DELAYED) {
                            c1 c1Var2 = c1.this;
                            ScheduledExecutorService scheduledExecutorService = c1Var2.f38841a;
                            Runnable runnable = c1.this.f38849i;
                            long j11 = c1.this.f38850j;
                            ct.s sVar = c1.this.f38842b;
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            c1Var2.f38847g = scheduledExecutorService.schedule(runnable, j11 - sVar.d(timeUnit), timeUnit);
                            c1.this.f38845e = eVar2;
                        }
                        z11 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z11) {
                c1.this.f38843c.a();
            }
        }
    }

    /* JADX INFO: compiled from: KeepAliveManager.java */
    public interface d {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: KeepAliveManager.java */
    private enum e {
        IDLE,
        PING_SCHEDULED,
        PING_DELAYED,
        PING_SENT,
        IDLE_AND_PING_SENT,
        DISCONNECTED
    }

    public c1(d dVar, ScheduledExecutorService scheduledExecutorService, long j11, long j12, boolean z11) {
        this(dVar, scheduledExecutorService, ct.s.c(), j11, j12, z11);
    }

    public static long l(long j11) {
        return Math.max(j11, f38839l);
    }

    public synchronized void m() {
        try {
            this.f38842b.f().g();
            e eVar = this.f38845e;
            e eVar2 = e.PING_SCHEDULED;
            if (eVar == eVar2) {
                this.f38845e = e.PING_DELAYED;
            } else if (eVar == e.PING_SENT || eVar == e.IDLE_AND_PING_SENT) {
                ScheduledFuture<?> scheduledFuture = this.f38846f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.f38845e == e.IDLE_AND_PING_SENT) {
                    this.f38845e = e.IDLE;
                } else {
                    this.f38845e = eVar2;
                    ct.o.u(this.f38847g == null, "There should be no outstanding pingFuture");
                    this.f38847g = this.f38841a.schedule(this.f38849i, this.f38850j, TimeUnit.NANOSECONDS);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void n() {
        try {
            e eVar = this.f38845e;
            if (eVar == e.IDLE) {
                this.f38845e = e.PING_SCHEDULED;
                if (this.f38847g == null) {
                    ScheduledExecutorService scheduledExecutorService = this.f38841a;
                    Runnable runnable = this.f38849i;
                    long j11 = this.f38850j;
                    ct.s sVar = this.f38842b;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    this.f38847g = scheduledExecutorService.schedule(runnable, j11 - sVar.d(timeUnit), timeUnit);
                }
            } else if (eVar == e.IDLE_AND_PING_SENT) {
                this.f38845e = e.PING_SENT;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void o() {
        try {
            if (this.f38844d) {
                return;
            }
            e eVar = this.f38845e;
            if (eVar == e.PING_SCHEDULED || eVar == e.PING_DELAYED) {
                this.f38845e = e.IDLE;
            }
            if (this.f38845e == e.PING_SENT) {
                this.f38845e = e.IDLE_AND_PING_SENT;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void p() {
        if (this.f38844d) {
            n();
        }
    }

    public synchronized void q() {
        try {
            e eVar = this.f38845e;
            e eVar2 = e.DISCONNECTED;
            if (eVar != eVar2) {
                this.f38845e = eVar2;
                ScheduledFuture<?> scheduledFuture = this.f38846f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ScheduledFuture<?> scheduledFuture2 = this.f38847g;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                    this.f38847g = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    c1(d dVar, ScheduledExecutorService scheduledExecutorService, ct.s sVar, long j11, long j12, boolean z11) {
        this.f38845e = e.IDLE;
        this.f38848h = new d1(new a());
        this.f38849i = new d1(new b());
        this.f38843c = (d) ct.o.o(dVar, "keepAlivePinger");
        this.f38841a = (ScheduledExecutorService) ct.o.o(scheduledExecutorService, "scheduler");
        this.f38842b = (ct.s) ct.o.o(sVar, "stopwatch");
        this.f38850j = j11;
        this.f38851k = j12;
        this.f38844d = z11;
        sVar.f().g();
    }

    /* JADX INFO: compiled from: KeepAliveManager.java */
    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f38854a;

        public c(w wVar) {
            this.f38854a = wVar;
        }

        @Override // io.grpc.internal.c1.d
        public void a() {
            this.f38854a.e(new a(), com.google.common.util.concurrent.g.a());
        }

        @Override // io.grpc.internal.c1.d
        public void b() {
            this.f38854a.b(io.grpc.x.f39811t.q("Keepalive failed. The connection is likely gone"));
        }

        /* JADX INFO: compiled from: KeepAliveManager.java */
        class a implements t.a {
            a() {
            }

            @Override // io.grpc.internal.t.a
            public void b(Throwable th2) {
                c.this.f38854a.b(io.grpc.x.f39811t.q("Keepalive failed. The connection is likely gone"));
            }

            @Override // io.grpc.internal.t.a
            public void a(long j11) {
            }
        }
    }
}
