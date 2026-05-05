package com.google.firebase.perf.application;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.u;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.g;
import com.google.firebase.perf.util.j;
import com.google.firebase.perf.util.l;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import lw.f;
import pw.k;
import qw.m;

/* JADX INFO: compiled from: AppStateMonitor.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final kw.a f19845r = kw.a.e();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static volatile a f19846x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakHashMap<Activity, Boolean> f19847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakHashMap<Activity, d> f19848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<Activity, c> f19849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Activity, Trace> f19850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Long> f19851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<WeakReference<b>> f19852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<InterfaceC0268a> f19853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f19854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final k f19855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.firebase.perf.config.a f19856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.firebase.perf.util.a f19857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f19858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private l f19859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l f19860n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private qw.d f19861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f19862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f19863q;

    /* JADX INFO: renamed from: com.google.firebase.perf.application.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppStateMonitor.java */
    public interface InterfaceC0268a {
        void a();
    }

    /* JADX INFO: compiled from: AppStateMonitor.java */
    public interface b {
        void onUpdateAppState(qw.d dVar);
    }

    a(k kVar, com.google.firebase.perf.util.a aVar) {
        this(kVar, aVar, com.google.firebase.perf.config.a.g(), g());
    }

    public static a b() {
        if (f19846x == null) {
            synchronized (a.class) {
                try {
                    if (f19846x == null) {
                        f19846x = new a(k.k(), new com.google.firebase.perf.util.a());
                    }
                } finally {
                }
            }
        }
        return f19846x;
    }

    public static String c(Activity activity) {
        return "_st_" + activity.getClass().getSimpleName();
    }

    private static boolean g() {
        return d.a();
    }

    private void l() {
        synchronized (this.f19853g) {
            try {
                for (InterfaceC0268a interfaceC0268a : this.f19853g) {
                    if (interfaceC0268a != null) {
                        interfaceC0268a.a();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void m(Activity activity) {
        Trace trace = this.f19850d.get(activity);
        if (trace == null) {
            return;
        }
        this.f19850d.remove(activity);
        g<f.a> gVarE = this.f19848b.get(activity).e();
        if (!gVarE.d()) {
            f19845r.k("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        } else {
            j.a(trace, gVarE.c());
            trace.stop();
        }
    }

    private void n(String str, l lVar, l lVar2) {
        if (this.f19856j.K()) {
            m.b bVarD = m.F0().M(str).K(lVar.i()).L(lVar.g(lVar2)).D(SessionManager.getInstance().perfSession().a());
            int andSet = this.f19854h.getAndSet(0);
            synchronized (this.f19851e) {
                try {
                    bVarD.F(this.f19851e);
                    if (andSet != 0) {
                        bVarD.H(com.google.firebase.perf.util.b.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                    }
                    this.f19851e.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f19855i.x(bVarD.build(), qw.d.FOREGROUND_BACKGROUND);
        }
    }

    private void o(Activity activity) {
        if (h() && this.f19856j.K()) {
            d dVar = new d(activity);
            this.f19848b.put(activity, dVar);
            if (activity instanceof u) {
                c cVar = new c(this.f19857k, this.f19855i, this, dVar);
                this.f19849c.put(activity, cVar);
                ((u) activity).getSupportFragmentManager().k1(cVar, true);
            }
        }
    }

    private void q(qw.d dVar) {
        this.f19861o = dVar;
        synchronized (this.f19852f) {
            try {
                Iterator<WeakReference<b>> it = this.f19852f.iterator();
                while (it.hasNext()) {
                    b bVar = it.next().get();
                    if (bVar != null) {
                        bVar.onUpdateAppState(this.f19861o);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public qw.d a() {
        return this.f19861o;
    }

    public void d(@NonNull String str, long j11) {
        synchronized (this.f19851e) {
            try {
                Long l11 = this.f19851e.get(str);
                if (l11 == null) {
                    this.f19851e.put(str, Long.valueOf(j11));
                } else {
                    this.f19851e.put(str, Long.valueOf(l11.longValue() + j11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void e(int i11) {
        this.f19854h.addAndGet(i11);
    }

    public boolean f() {
        return this.f19863q;
    }

    protected boolean h() {
        return this.f19858l;
    }

    public synchronized void i(Context context) {
        if (this.f19862p) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.f19862p = true;
        }
    }

    public void j(InterfaceC0268a interfaceC0268a) {
        synchronized (this.f19853g) {
            this.f19853g.add(interfaceC0268a);
        }
    }

    public void k(WeakReference<b> weakReference) {
        synchronized (this.f19852f) {
            this.f19852f.add(weakReference);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f19848b.remove(activity);
        if (this.f19849c.containsKey(activity)) {
            ((u) activity).getSupportFragmentManager().E1(this.f19849c.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f19847a.isEmpty()) {
                this.f19859m = this.f19857k.a();
                this.f19847a.put(activity, Boolean.TRUE);
                if (this.f19863q) {
                    q(qw.d.FOREGROUND);
                    l();
                    this.f19863q = false;
                } else {
                    n(com.google.firebase.perf.util.c.BACKGROUND_TRACE_NAME.toString(), this.f19860n, this.f19859m);
                    q(qw.d.FOREGROUND);
                }
            } else {
                this.f19847a.put(activity, Boolean.TRUE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
            if (h() && this.f19856j.K()) {
                if (!this.f19848b.containsKey(activity)) {
                    o(activity);
                }
                this.f19848b.get(activity).c();
                Trace trace = new Trace(c(activity), this.f19855i, this.f19857k, this);
                trace.start();
                this.f19850d.put(activity, trace);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        try {
            if (h()) {
                m(activity);
            }
            if (this.f19847a.containsKey(activity)) {
                this.f19847a.remove(activity);
                if (this.f19847a.isEmpty()) {
                    this.f19860n = this.f19857k.a();
                    n(com.google.firebase.perf.util.c.FOREGROUND_TRACE_NAME.toString(), this.f19859m, this.f19860n);
                    q(qw.d.BACKGROUND);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void p(WeakReference<b> weakReference) {
        synchronized (this.f19852f) {
            this.f19852f.remove(weakReference);
        }
    }

    a(k kVar, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.config.a aVar2, boolean z11) {
        this.f19847a = new WeakHashMap<>();
        this.f19848b = new WeakHashMap<>();
        this.f19849c = new WeakHashMap<>();
        this.f19850d = new WeakHashMap<>();
        this.f19851e = new HashMap();
        this.f19852f = new HashSet();
        this.f19853g = new HashSet();
        this.f19854h = new AtomicInteger(0);
        this.f19861o = qw.d.BACKGROUND;
        this.f19862p = false;
        this.f19863q = true;
        this.f19855i = kVar;
        this.f19857k = aVar;
        this.f19856j = aVar2;
        this.f19858l = z11;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
