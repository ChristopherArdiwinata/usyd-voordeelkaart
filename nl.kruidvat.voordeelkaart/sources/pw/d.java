package pw;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.perf.util.l;
import com.google.firebase.perf.util.o;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RateLimiter.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.perf.config.a f62010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f62011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f62012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f62013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f62014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62015f;

    /* JADX INFO: compiled from: RateLimiter.java */
    static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final kw.a f62016k = kw.a.e();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f62017l = TimeUnit.SECONDS.toMicros(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.perf.util.a f62018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f62019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private l f62020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.firebase.perf.util.i f62021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f62022e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private double f62023f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.google.firebase.perf.util.i f62024g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.google.firebase.perf.util.i f62025h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f62026i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f62027j;

        a(com.google.firebase.perf.util.i iVar, long j11, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.config.a aVar2, String str, boolean z11) {
            this.f62018a = aVar;
            this.f62022e = j11;
            this.f62021d = iVar;
            this.f62023f = j11;
            this.f62020c = aVar.a();
            g(aVar2, str, z11);
            this.f62019b = z11;
        }

        private static long c(com.google.firebase.perf.config.a aVar, String str) {
            return str == "Trace" ? aVar.E() : aVar.q();
        }

        private static long d(com.google.firebase.perf.config.a aVar, String str) {
            return str == "Trace" ? aVar.t() : aVar.t();
        }

        private static long e(com.google.firebase.perf.config.a aVar, String str) {
            return str == "Trace" ? aVar.F() : aVar.r();
        }

        private static long f(com.google.firebase.perf.config.a aVar, String str) {
            return str == "Trace" ? aVar.t() : aVar.t();
        }

        private void g(com.google.firebase.perf.config.a aVar, String str, boolean z11) {
            long jF = f(aVar, str);
            long jE = e(aVar, str);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            com.google.firebase.perf.util.i iVar = new com.google.firebase.perf.util.i(jE, jF, timeUnit);
            this.f62024g = iVar;
            this.f62026i = jE;
            if (z11) {
                f62016k.b("Foreground %s logging rate:%f, burst capacity:%d", str, iVar, Long.valueOf(jE));
            }
            long jD = d(aVar, str);
            long jC = c(aVar, str);
            com.google.firebase.perf.util.i iVar2 = new com.google.firebase.perf.util.i(jC, jD, timeUnit);
            this.f62025h = iVar2;
            this.f62027j = jC;
            if (z11) {
                f62016k.b("Background %s logging rate:%f, capacity:%d", str, iVar2, Long.valueOf(jC));
            }
        }

        synchronized void a(boolean z11) {
            try {
                this.f62021d = z11 ? this.f62024g : this.f62025h;
                this.f62022e = z11 ? this.f62026i : this.f62027j;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        synchronized boolean b(@NonNull qw.i iVar) {
            try {
                l lVarA = this.f62018a.a();
                double dG = (this.f62020c.g(lVarA) * this.f62021d.a()) / f62017l;
                if (dG > 0.0d) {
                    this.f62023f = Math.min(this.f62023f + dG, this.f62022e);
                    this.f62020c = lVarA;
                }
                double d11 = this.f62023f;
                if (d11 >= 1.0d) {
                    this.f62023f = d11 - 1.0d;
                    return true;
                }
                if (this.f62019b) {
                    f62016k.j("Exceeded log rate limit, dropping the log.");
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public d(@NonNull Context context, com.google.firebase.perf.util.i iVar, long j11) {
        this(iVar, j11, new com.google.firebase.perf.util.a(), b(), b(), com.google.firebase.perf.config.a.g());
        this.f62015f = o.b(context);
    }

    static double b() {
        return new Random().nextDouble();
    }

    private boolean c(List<qw.k> list) {
        return list.size() > 0 && list.get(0).f0() > 0 && list.get(0).e0(0) == qw.l.GAUGES_AND_SYSTEM_EVENTS;
    }

    private boolean d() {
        return this.f62012c < this.f62010a.f();
    }

    private boolean e() {
        return this.f62011b < this.f62010a.s();
    }

    private boolean f() {
        return this.f62011b < this.f62010a.G();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z11) {
        this.f62013d.a(z11);
        this.f62014e.a(z11);
    }

    boolean g(qw.i iVar) {
        boolean zB;
        if (!j(iVar)) {
            return false;
        }
        if (iVar.b()) {
            zB = this.f62014e.b(iVar);
        } else {
            if (!iVar.e()) {
                return true;
            }
            zB = this.f62013d.b(iVar);
        }
        return !zB;
    }

    boolean h(qw.i iVar) {
        if (iVar.e() && !f() && !c(iVar.i().y0())) {
            return false;
        }
        if (!i(iVar) || d() || c(iVar.i().y0())) {
            return !iVar.b() || e() || c(iVar.c().u0());
        }
        return false;
    }

    protected boolean i(qw.i iVar) {
        return iVar.e() && iVar.i().x0().startsWith("_st_") && iVar.i().n0("Hosting_activity");
    }

    boolean j(@NonNull qw.i iVar) {
        return (!iVar.e() || (!(iVar.i().x0().equals(com.google.firebase.perf.util.c.FOREGROUND_TRACE_NAME.toString()) || iVar.i().x0().equals(com.google.firebase.perf.util.c.BACKGROUND_TRACE_NAME.toString())) || iVar.i().q0() <= 0)) && !iVar.a();
    }

    d(com.google.firebase.perf.util.i iVar, long j11, com.google.firebase.perf.util.a aVar, double d11, double d12, com.google.firebase.perf.config.a aVar2) {
        this.f62013d = null;
        this.f62014e = null;
        boolean z11 = false;
        this.f62015f = false;
        o.a(0.0d <= d11 && d11 < 1.0d, "Sampling bucket ID should be in range [0.0, 1.0).");
        if (0.0d <= d12 && d12 < 1.0d) {
            z11 = true;
        }
        o.a(z11, "Fragment sampling bucket ID should be in range [0.0, 1.0).");
        this.f62011b = d11;
        this.f62012c = d12;
        this.f62010a = aVar2;
        this.f62013d = new a(iVar, j11, aVar, aVar2, "Trace", this.f62015f);
        this.f62014e = new a(iVar, j11, aVar, aVar2, "Network", this.f62015f);
    }
}
