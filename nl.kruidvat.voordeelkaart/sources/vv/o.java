package vv;

import java.util.Date;
import vv.e;

/* JADX INFO: compiled from: ExponentialBackoff.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f82022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.d f82023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f82024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f82025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f82026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f82027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f82028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f82029h = new Date().getTime();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e.b f82030i;

    public o(e eVar, e.d dVar, long j11, double d11, long j12) {
        this.f82022a = eVar;
        this.f82023b = dVar;
        this.f82024c = j11;
        this.f82025d = d11;
        this.f82026e = j12;
        this.f82027f = j12;
        e();
    }

    public static /* synthetic */ void a(o oVar, Runnable runnable) {
        oVar.getClass();
        oVar.f82029h = new Date().getTime();
        runnable.run();
    }

    private long d() {
        return (long) ((Math.random() - 0.5d) * this.f82028g);
    }

    public void b(final Runnable runnable) {
        c();
        long jD = this.f82028g + d();
        long jMax = Math.max(0L, new Date().getTime() - this.f82029h);
        long jMax2 = Math.max(0L, jD - jMax);
        if (this.f82028g > 0) {
            r.a(getClass().getSimpleName(), "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)", Long.valueOf(jMax2), Long.valueOf(this.f82028g), Long.valueOf(jD), Long.valueOf(jMax));
        }
        this.f82030i = this.f82022a.h(this.f82023b, jMax2, new Runnable() { // from class: vv.n
            @Override // java.lang.Runnable
            public final void run() {
                o.a(this.f82020a, runnable);
            }
        });
        long j11 = (long) (this.f82028g * this.f82025d);
        this.f82028g = j11;
        long j12 = this.f82024c;
        if (j11 < j12) {
            this.f82028g = j12;
        } else {
            long j13 = this.f82027f;
            if (j11 > j13) {
                this.f82028g = j13;
            }
        }
        this.f82027f = this.f82026e;
    }

    public void c() {
        e.b bVar = this.f82030i;
        if (bVar != null) {
            bVar.c();
            this.f82030i = null;
        }
    }

    public void e() {
        this.f82028g = 0L;
    }

    public void f() {
        this.f82028g = this.f82027f;
    }

    public void g(long j11) {
        this.f82027f = j11;
    }
}
