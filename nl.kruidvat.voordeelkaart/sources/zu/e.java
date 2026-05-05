package zu;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import np.f;
import np.i;
import pp.l;
import pu.g;
import sr.k;
import su.a0;
import su.n0;
import su.u0;
import vu.f0;

/* JADX INFO: compiled from: ReportQueue.java */
/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f93600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f93601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f93602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f93603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f93604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue<Runnable> f93605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ThreadPoolExecutor f93606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i<f0> f93607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n0 f93608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f93609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f93610k;

    /* JADX INFO: compiled from: ReportQueue.java */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f93611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k<a0> f93612b;

        @Override // java.lang.Runnable
        public void run() {
            e.this.n(this.f93611a, this.f93612b);
            e.this.f93608i.c();
            double dG = e.this.g();
            g.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dG / 1000.0d)) + " s for report: " + this.f93611a.d());
            e.o(dG);
        }

        private b(a0 a0Var, k<a0> kVar) {
            this.f93611a = a0Var;
            this.f93612b = kVar;
        }
    }

    e(i<f0> iVar, av.d dVar, n0 n0Var) {
        this(dVar.f9273f, dVar.f9274g, ((long) dVar.f9275h) * 1000, iVar, n0Var);
    }

    public static /* synthetic */ void a(e eVar, k kVar, boolean z11, a0 a0Var, Exception exc) {
        eVar.getClass();
        if (exc != null) {
            kVar.d(exc);
            return;
        }
        if (z11) {
            eVar.j();
        }
        kVar.e(a0Var);
    }

    public static /* synthetic */ void b(e eVar, CountDownLatch countDownLatch) {
        eVar.getClass();
        try {
            l.a(eVar.f93607h, f.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double g() {
        return Math.min(3600000.0d, (60000.0d / this.f93600a) * Math.pow(this.f93601b, h()));
    }

    private int h() {
        if (this.f93610k == 0) {
            this.f93610k = m();
        }
        int iM = (int) ((m() - this.f93610k) / this.f93602c);
        int iMin = l() ? Math.min(100, this.f93609j + iM) : Math.max(0, this.f93609j - iM);
        if (this.f93609j != iMin) {
            this.f93609j = iMin;
            this.f93610k = m();
        }
        return iMin;
    }

    private boolean k() {
        return this.f93605f.size() < this.f93604e;
    }

    private boolean l() {
        return this.f93605f.size() == this.f93604e;
    }

    private long m() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(final a0 a0Var, final k<a0> kVar) {
        g.f().b("Sending report through Google DataTransport: " + a0Var.d());
        final boolean z11 = SystemClock.elapsedRealtime() - this.f93603d < 2000;
        this.f93607h.b(np.d.i(a0Var.b()), new np.k() { // from class: zu.c
            @Override // np.k
            public final void a(Exception exc) {
                e.a(this.f93594a, kVar, z11, a0Var, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(double d11) {
        try {
            Thread.sleep((long) d11);
        } catch (InterruptedException unused) {
        }
    }

    k<a0> i(a0 a0Var, boolean z11) {
        synchronized (this.f93605f) {
            try {
                k<a0> kVar = new k<>();
                if (!z11) {
                    n(a0Var, kVar);
                    return kVar;
                }
                this.f93608i.b();
                if (!k()) {
                    h();
                    g.f().b("Dropping report due to queue being full: " + a0Var.d());
                    this.f93608i.a();
                    kVar.e(a0Var);
                    return kVar;
                }
                g.f().b("Enqueueing report: " + a0Var.d());
                g.f().b("Queue size: " + this.f93605f.size());
                this.f93606g.execute(new b(a0Var, kVar));
                g.f().b("Closing task for report: " + a0Var.d());
                kVar.e(a0Var);
                return kVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: zu.d
            @Override // java.lang.Runnable
            public final void run() {
                e.b(this.f93598a, countDownLatch);
            }
        }).start();
        u0.c(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    e(double d11, double d12, long j11, i<f0> iVar, n0 n0Var) {
        this.f93600a = d11;
        this.f93601b = d12;
        this.f93602c = j11;
        this.f93607h = iVar;
        this.f93608i = n0Var;
        this.f93603d = SystemClock.elapsedRealtime();
        int i11 = (int) d11;
        this.f93604e = i11;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i11);
        this.f93605f = arrayBlockingQueue;
        this.f93606g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f93609j = 0;
        this.f93610k = 0L;
    }
}
