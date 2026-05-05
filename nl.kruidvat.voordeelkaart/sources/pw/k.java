package pw;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.firebase.perf.application.a;
import com.google.firebase.perf.session.SessionManager;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import qw.c;
import qw.i;
import sr.m;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class k implements a.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final kw.a f62041r = kw.a.e();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final k f62042x = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Integer> f62043a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.firebase.f f62046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private hw.e f62047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private zv.e f62048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private yv.b<np.j> f62049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f62050h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f62052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.firebase.perf.config.a f62053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f62054l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.firebase.perf.application.a f62055m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c.b f62056n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f62057o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f62058p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentLinkedQueue<c> f62044b = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f62045c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f62059q = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ExecutorService f62051i = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    private k() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f62043a = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    private void A(i.b bVar, qw.d dVar) {
        if (!u()) {
            if (s(bVar)) {
                f62041r.b("Transport is not initialized yet, %s will be queued for to be dispatched later", n(bVar));
                this.f62044b.add(new c(bVar, dVar));
                return;
            }
            return;
        }
        qw.i iVarY = y(bVar, dVar);
        if (t(iVarY)) {
            g(iVarY);
            SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
        }
    }

    private void B() {
        String str;
        if (this.f62053k.K()) {
            if (!this.f62056n.B() || this.f62059q) {
                try {
                    str = (String) m.b(this.f62048f.getId(), 60000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e11) {
                    f62041r.d("Task to retrieve Installation Id is interrupted: %s", e11.getMessage());
                    str = null;
                } catch (ExecutionException e12) {
                    f62041r.d("Unable to retrieve Installation Id: %s", e12.getMessage());
                    str = null;
                } catch (TimeoutException e13) {
                    f62041r.d("Task to retrieve Installation Id is timed out: %s", e13.getMessage());
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    f62041r.j("Firebase Installation Id is empty, contact Firebase Support for debugging.");
                } else {
                    this.f62056n.E(str);
                }
            }
        }
    }

    private void C() {
        if (this.f62047e == null && u()) {
            this.f62047e = hw.e.c();
        }
    }

    public static /* synthetic */ void b(k kVar, c cVar) {
        kVar.getClass();
        kVar.A(cVar.f62008a, cVar.f62009b);
    }

    public static /* synthetic */ void c(k kVar, qw.m mVar, qw.d dVar) {
        kVar.getClass();
        kVar.A(qw.i.g0().E(mVar), dVar);
    }

    public static /* synthetic */ void d(k kVar, qw.h hVar, qw.d dVar) {
        kVar.getClass();
        kVar.A(qw.i.g0().D(hVar), dVar);
    }

    public static /* synthetic */ void f(k kVar, qw.g gVar, qw.d dVar) {
        kVar.getClass();
        kVar.A(qw.i.g0().C(gVar), dVar);
    }

    private void g(qw.i iVar) {
        if (iVar.e()) {
            f62041r.g("Logging %s. In a minute, visit the Firebase console to view your data: %s", n(iVar), i(iVar.i()));
        } else {
            f62041r.g("Logging %s", n(iVar));
        }
        this.f62050h.b(iVar);
    }

    private void h() {
        this.f62055m.k(new WeakReference<>(f62042x));
        c.b bVarN0 = qw.c.n0();
        this.f62056n = bVarN0;
        bVarN0.G(this.f62046d.n().c()).D(qw.a.g0().B(this.f62057o).C(hw.a.f35702b).D(p(this.f62052j)));
        this.f62045c.set(true);
        while (!this.f62044b.isEmpty()) {
            final c cVarPoll = this.f62044b.poll();
            if (cVarPoll != null) {
                this.f62051i.execute(new Runnable() { // from class: pw.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.b(this.f62039a, cVarPoll);
                    }
                });
            }
        }
    }

    private String i(qw.m mVar) {
        String strX0 = mVar.x0();
        return strX0.startsWith("_st_") ? kw.b.c(this.f62058p, this.f62057o, strX0) : kw.b.a(this.f62058p, this.f62057o, strX0);
    }

    private Map<String, String> j() {
        C();
        hw.e eVar = this.f62047e;
        return eVar != null ? eVar.b() : Collections.EMPTY_MAP;
    }

    public static k k() {
        return f62042x;
    }

    private static String l(qw.g gVar) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(gVar.m0()), Integer.valueOf(gVar.j0()), Integer.valueOf(gVar.i0()));
    }

    private static String m(qw.h hVar) {
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", hVar.B0(), hVar.E0() ? String.valueOf(hVar.t0()) : "UNKNOWN", new DecimalFormat("#.####").format((hVar.I0() ? hVar.z0() : 0L) / 1000.0d));
    }

    private static String n(qw.j jVar) {
        return jVar.e() ? o(jVar.i()) : jVar.b() ? m(jVar.c()) : jVar.a() ? l(jVar.j()) : "log";
    }

    private static String o(qw.m mVar) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", mVar.x0(), new DecimalFormat("#.####").format(mVar.u0() / 1000.0d));
    }

    private static String p(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    private void q(qw.i iVar) {
        if (iVar.e()) {
            this.f62055m.d(com.google.firebase.perf.util.b.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (iVar.b()) {
            this.f62055m.d(com.google.firebase.perf.util.b.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    private boolean s(qw.j jVar) {
        Integer num = this.f62043a.get("KEY_AVAILABLE_TRACES_FOR_CACHING");
        int iIntValue = num.intValue();
        Integer num2 = this.f62043a.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING");
        int iIntValue2 = num2.intValue();
        Integer num3 = this.f62043a.get("KEY_AVAILABLE_GAUGES_FOR_CACHING");
        int iIntValue3 = num3.intValue();
        if (jVar.e() && iIntValue > 0) {
            this.f62043a.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (jVar.b() && iIntValue2 > 0) {
            this.f62043a.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (!jVar.a() || iIntValue3 <= 0) {
            f62041r.b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", n(jVar), num, num2, num3);
            return false;
        }
        this.f62043a.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
        return true;
    }

    private boolean t(qw.i iVar) {
        if (!this.f62053k.K()) {
            f62041r.g("Performance collection is not enabled, dropping %s", n(iVar));
            return false;
        }
        if (!iVar.e0().j0()) {
            f62041r.k("App Instance ID is null or empty, dropping %s", n(iVar));
            return false;
        }
        if (!mw.e.b(iVar, this.f62052j)) {
            f62041r.k("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", n(iVar));
            return false;
        }
        if (!this.f62054l.h(iVar)) {
            q(iVar);
            f62041r.g("Event dropped due to device sampling - %s", n(iVar));
            return false;
        }
        if (!this.f62054l.g(iVar)) {
            return true;
        }
        q(iVar);
        f62041r.g("Rate limited (per device) - %s", n(iVar));
        return false;
    }

    private qw.i y(i.b bVar, qw.d dVar) {
        B();
        c.b bVarF = this.f62056n.F(dVar);
        if (bVar.e() || bVar.b()) {
            bVarF = bVarF.clone().C(j());
        }
        return bVar.B(bVarF).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        Context contextK = this.f62046d.k();
        this.f62052j = contextK;
        this.f62057o = contextK.getPackageName();
        this.f62053k = com.google.firebase.perf.config.a.g();
        this.f62054l = new d(this.f62052j, new com.google.firebase.perf.util.i(100L, 1L, TimeUnit.MINUTES), 500L);
        this.f62055m = com.google.firebase.perf.application.a.b();
        this.f62050h = new b(this.f62049g, this.f62053k.a());
        h();
    }

    @Override // com.google.firebase.perf.application.a.b
    public void onUpdateAppState(qw.d dVar) {
        this.f62059q = dVar == qw.d.FOREGROUND;
        if (u()) {
            this.f62051i.execute(new Runnable() { // from class: pw.e
                @Override // java.lang.Runnable
                public final void run() {
                    k kVar = this.f62028a;
                    kVar.f62054l.a(kVar.f62059q);
                }
            });
        }
    }

    public void r(@NonNull com.google.firebase.f fVar, @NonNull zv.e eVar, @NonNull yv.b<np.j> bVar) {
        this.f62046d = fVar;
        this.f62058p = fVar.n().e();
        this.f62048f = eVar;
        this.f62049g = bVar;
        this.f62051i.execute(new Runnable() { // from class: pw.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f62038a.z();
            }
        });
    }

    public boolean u() {
        return this.f62045c.get();
    }

    public void v(final qw.g gVar, final qw.d dVar) {
        this.f62051i.execute(new Runnable() { // from class: pw.f
            @Override // java.lang.Runnable
            public final void run() {
                k.f(this.f62029a, gVar, dVar);
            }
        });
    }

    public void w(final qw.h hVar, final qw.d dVar) {
        this.f62051i.execute(new Runnable() { // from class: pw.h
            @Override // java.lang.Runnable
            public final void run() {
                k.d(this.f62035a, hVar, dVar);
            }
        });
    }

    public void x(final qw.m mVar, final qw.d dVar) {
        this.f62051i.execute(new Runnable() { // from class: pw.g
            @Override // java.lang.Runnable
            public final void run() {
                k.c(this.f62032a, mVar, dVar);
            }
        });
    }
}
