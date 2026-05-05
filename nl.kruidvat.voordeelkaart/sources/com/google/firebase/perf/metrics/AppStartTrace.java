package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.m0;
import androidx.view.o0;
import com.google.firebase.f;
import com.google.firebase.n;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.e;
import com.google.firebase.perf.util.h;
import com.google.firebase.perf.util.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import pw.k;
import qw.d;
import qw.m;

/* JADX INFO: loaded from: classes4.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, InterfaceC1417x {

    @NonNull
    private static final l F = new com.google.firebase.perf.util.a().a();
    private static final long H = TimeUnit.MINUTES.toMicros(1);
    private static final long L = TimeUnit.MILLISECONDS.toMicros(50);
    private static volatile AppStartTrace M;
    private static ExecutorService N;
    private ow.a A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f19910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.util.a f19911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.perf.config.a f19912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m.b f19913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f19914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference<Activity> f19915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference<Activity> f19916h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l f19918j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l f19919k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19909a = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19917i = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f19920l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private l f19921m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l f19922n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private l f19923o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private l f19924p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private l f19925q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private l f19926r = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l f19927x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private l f19928y = null;
    private boolean B = false;
    private int C = 0;
    private final b D = new b();
    private boolean E = false;

    private final class b implements ViewTreeObserver.OnDrawListener {
        private b() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            AppStartTrace.j(AppStartTrace.this);
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AppStartTrace f19930a;

        public c(AppStartTrace appStartTrace) {
            this.f19930a = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f19930a.f19920l == null) {
                this.f19930a.f19921m = new l();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    AppStartTrace(@NonNull k kVar, @NonNull com.google.firebase.perf.util.a aVar, @NonNull com.google.firebase.perf.config.a aVar2, @NonNull ExecutorService executorService) {
        this.f19910b = kVar;
        this.f19911c = aVar;
        this.f19912d = aVar2;
        N = executorService;
        this.f19913e = m.F0().M("_experiment_app_start_ttid");
        this.f19918j = l.k(Process.getStartElapsedRealtime());
        n nVar = (n) f.l().j(n.class);
        this.f19919k = nVar != null ? l.k(nVar.b()) : null;
    }

    static /* synthetic */ int j(AppStartTrace appStartTrace) {
        int i11 = appStartTrace.C;
        appStartTrace.C = i11 + 1;
        return i11;
    }

    @NonNull
    private l k() {
        l lVar = this.f19919k;
        return lVar != null ? lVar : F;
    }

    public static AppStartTrace l() {
        return M != null ? M : m(k.k(), new com.google.firebase.perf.util.a());
    }

    static AppStartTrace m(k kVar, com.google.firebase.perf.util.a aVar) {
        if (M == null) {
            synchronized (AppStartTrace.class) {
                try {
                    if (M == null) {
                        M = new AppStartTrace(kVar, aVar, com.google.firebase.perf.config.a.g(), new ThreadPoolExecutor(0, 1, 10 + H, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                    }
                } finally {
                }
            }
        }
        return M;
    }

    @NonNull
    private l n() {
        l lVar = this.f19918j;
        return lVar != null ? lVar : k();
    }

    public static boolean o(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        String str = packageName + ":";
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        m.b bVarL = m.F0().M(com.google.firebase.perf.util.c.APP_START_TRACE_NAME.toString()).K(k().i()).L(k().g(this.f19923o));
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(m.F0().M(com.google.firebase.perf.util.c.ON_CREATE_TRACE_NAME.toString()).K(k().i()).L(k().g(this.f19920l)).build());
        if (this.f19922n != null) {
            m.b bVarF0 = m.F0();
            bVarF0.M(com.google.firebase.perf.util.c.ON_START_TRACE_NAME.toString()).K(this.f19920l.i()).L(this.f19920l.g(this.f19922n));
            arrayList.add(bVarF0.build());
            m.b bVarF02 = m.F0();
            bVarF02.M(com.google.firebase.perf.util.c.ON_RESUME_TRACE_NAME.toString()).K(this.f19922n.i()).L(this.f19922n.g(this.f19923o));
            arrayList.add(bVarF02.build());
        }
        bVarL.C(arrayList).D(this.A.a());
        this.f19910b.x((m) bVarL.build(), d.FOREGROUND_BACKGROUND);
    }

    private void q(final m.b bVar) {
        if (this.f19926r == null || this.f19927x == null || this.f19928y == null) {
            return;
        }
        N.execute(new Runnable() { // from class: lw.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f48865a.f19910b.x(bVar.build(), qw.d.FOREGROUND_BACKGROUND);
            }
        });
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.f19928y != null) {
            return;
        }
        this.f19928y = this.f19911c.a();
        this.f19913e.E(m.F0().M("_experiment_onDrawFoQ").K(n().i()).L(n().g(this.f19928y)).build());
        if (this.f19918j != null) {
            this.f19913e.E(m.F0().M("_experiment_procStart_to_classLoad").K(n().i()).L(n().g(k())).build());
        }
        this.f19913e.J("systemDeterminedForeground", this.E ? "true" : "false");
        this.f19913e.H("onDrawCount", this.C);
        this.f19913e.D(this.A.a());
        q(this.f19913e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (this.f19926r != null) {
            return;
        }
        this.f19926r = this.f19911c.a();
        this.f19913e.K(n().i()).L(n().g(this.f19926r));
        q(this.f19913e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (this.f19927x != null) {
            return;
        }
        this.f19927x = this.f19911c.a();
        this.f19913e.E(m.F0().M("_experiment_preDrawFoQ").K(n().i()).L(n().g(this.f19927x)).build());
        q(this.f19913e);
    }

    private void v() {
        l lVar = this.f19921m;
        if (lVar == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || lVar.f() > L) {
            this.B = true;
        }
        this.f19921m = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            v();
            if (!this.B && this.f19920l == null) {
                this.E = this.E || o(this.f19914f);
                this.f19915g = new WeakReference<>(activity);
                this.f19920l = this.f19911c.a();
                if (n().g(this.f19920l) > H) {
                    this.f19917i = true;
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        View viewFindViewById;
        if (this.B || this.f19917i || !this.f19912d.h() || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        viewFindViewById.getViewTreeObserver().removeOnDrawListener(this.D);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        View viewFindViewById;
        try {
            if (!this.B && !this.f19917i) {
                boolean zH = this.f19912d.h();
                if (zH && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.D);
                    e.c(viewFindViewById, new Runnable() { // from class: lw.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f48861a.r();
                        }
                    });
                    h.a(viewFindViewById, new Runnable() { // from class: lw.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f48862a.s();
                        }
                    }, new Runnable() { // from class: lw.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f48863a.t();
                        }
                    });
                }
                if (this.f19923o != null) {
                    return;
                }
                this.f19916h = new WeakReference<>(activity);
                this.f19923o = this.f19911c.a();
                this.A = SessionManager.getInstance().perfSession();
                kw.a.e().a("onResume(): " + activity.getClass().getName() + ": " + k().g(this.f19923o) + " microseconds");
                N.execute(new Runnable() { // from class: lw.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48864a.p();
                    }
                });
                if (!zH) {
                    w();
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.B && this.f19922n == null && !this.f19917i) {
            this.f19922n = this.f19911c.a();
        }
    }

    @Keep
    @m0(Lifecycle.a.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.B || this.f19917i || this.f19925q != null) {
            return;
        }
        this.f19925q = this.f19911c.a();
        this.f19913e.E(m.F0().M("_experiment_firstBackgrounding").K(n().i()).L(n().g(this.f19925q)).build());
    }

    @Keep
    @m0(Lifecycle.a.ON_START)
    public void onAppEnteredForeground() {
        if (this.B || this.f19917i || this.f19924p != null) {
            return;
        }
        this.f19924p = this.f19911c.a();
        this.f19913e.E(m.F0().M("_experiment_firstForegrounding").K(n().i()).L(n().g(this.f19924p)).build());
    }

    public synchronized void u(@NonNull Context context) {
        try {
            if (this.f19909a) {
                return;
            }
            o0.l().getLifecycle().a(this);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
                this.E = this.E || o(applicationContext);
                this.f19909a = true;
                this.f19914f = applicationContext;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void w() {
        if (this.f19909a) {
            o0.l().getLifecycle().d(this);
            ((Application) this.f19914f).unregisterActivityLifecycleCallbacks(this);
            this.f19909a = false;
        }
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
