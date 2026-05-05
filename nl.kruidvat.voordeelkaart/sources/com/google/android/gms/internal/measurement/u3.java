package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile u3 f15693j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15694a = "FA";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.util.e f15695b = com.google.android.gms.common.util.h.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ExecutorService f15696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lr.a f15697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f15698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f15700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f15701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile t1 f15702i;

    protected u3(Context context, Bundle bundle) {
        o1.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new e3(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f15696c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f15697d = new lr.a(this);
        this.f15698e = new ArrayList();
        try {
            if (mr.c0.a(context, "google_app_id", mr.o.a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, u3.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f15701h = null;
                    this.f15700g = true;
                    Log.w(this.f15694a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f15701h = "fa";
        g(new r2(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f15694a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new t3(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void g(j3 j3Var) {
        this.f15696c.execute(j3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void h(Exception exc, boolean z11, boolean z12) {
        u3 u3Var;
        Exception exc2;
        this.f15700g |= z11;
        if (z11) {
            Log.w(this.f15694a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z12) {
            u3Var = this;
            exc2 = exc;
            u3Var.d(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            u3Var = this;
            exc2 = exc;
        }
        Log.w(u3Var.f15694a, "Error with data collection. Data lost.", exc2);
    }

    private final void o(String str, String str2, Bundle bundle, boolean z11, boolean z12, Long l11) {
        g(new i3(this, l11, str, str2, bundle, z11, z12));
    }

    public static u3 p(Context context, Bundle bundle) {
        kq.q.l(context);
        if (f15693j == null) {
            synchronized (u3.class) {
                try {
                    if (f15693j == null) {
                        f15693j = new u3(context, bundle);
                    }
                } finally {
                }
            }
        }
        return f15693j;
    }

    public final void A(h2 h2Var, String str, String str2) {
        g(new o2(this, h2Var, str, str2));
    }

    public final void B(Boolean bool) {
        g(new p2(this, bool));
    }

    public final void C(Bundle bundle) {
        g(new q2(this, bundle));
    }

    public final void D(String str) {
        g(new s2(this, str));
    }

    public final void E(String str) {
        g(new t2(this, str));
    }

    public final void F(Runnable runnable) {
        g(new v2(this, runnable));
    }

    public final String G() {
        q1 q1Var = new q1();
        g(new w2(this, q1Var));
        return q1Var.A(500L);
    }

    public final String H() {
        q1 q1Var = new q1();
        g(new x2(this, q1Var));
        return q1Var.A(50L);
    }

    public final long I() {
        q1 q1Var = new q1();
        g(new y2(this, q1Var));
        Long lC = q1Var.C(500L);
        if (lC != null) {
            return lC.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f15695b.a()).nextLong();
        int i11 = this.f15699f + 1;
        this.f15699f = i11;
        return jNextLong + ((long) i11);
    }

    public final String a() {
        q1 q1Var = new q1();
        g(new z2(this, q1Var));
        return q1Var.A(500L);
    }

    public final String b() {
        q1 q1Var = new q1();
        g(new b3(this, q1Var));
        return q1Var.A(500L);
    }

    public final Map c(String str, String str2, boolean z11) {
        q1 q1Var = new q1();
        g(new c3(this, str, str2, z11, q1Var));
        Bundle bundleT3 = q1Var.t3(5000L);
        if (bundleT3 == null || bundleT3.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleT3.size());
        for (String str3 : bundleT3.keySet()) {
            Object obj = bundleT3.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void d(int i11, String str, Object obj, Object obj2, Object obj3) {
        g(new d3(this, false, 5, str, obj, null, null));
    }

    public final int e(String str) {
        q1 q1Var = new q1();
        g(new f3(this, str, q1Var));
        Integer num = (Integer) q1.u3(q1Var.t3(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void f(boolean z11) {
        g(new g3(this, z11));
    }

    final /* synthetic */ String i() {
        return this.f15694a;
    }

    final /* synthetic */ boolean j() {
        return this.f15700g;
    }

    final /* synthetic */ t1 k() {
        return this.f15702i;
    }

    final /* synthetic */ void l(t1 t1Var) {
        this.f15702i = t1Var;
    }

    public final lr.a q() {
        return this.f15697d;
    }

    protected final t1 r(Context context, boolean z11) {
        try {
            return s1.asInterface(DynamiteModule.e(context, z11 ? DynamiteModule.f15176e : DynamiteModule.f15174c, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e11) {
            h(e11, true, false);
            return null;
        }
    }

    public final void s(mr.w wVar) {
        kq.q.l(wVar);
        List list = this.f15698e;
        synchronized (list) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                try {
                    if (wVar.equals(((Pair) list.get(i11)).first)) {
                        Log.w(this.f15694a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            k3 k3Var = new k3(wVar);
            list.add(new Pair(wVar, k3Var));
            if (this.f15702i != null) {
                try {
                    this.f15702i.registerOnMeasurementEventListener(k3Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f15694a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            g(new h3(this, k3Var));
        }
    }

    public final void t(@NonNull String str, Bundle bundle) {
        o(null, str, bundle, false, true, null);
    }

    public final void u(String str, String str2, Bundle bundle) {
        o(str, str2, bundle, true, true, null);
    }

    public final void v(String str, String str2, Object obj, boolean z11) {
        g(new j2(this, str, str2, obj, z11));
    }

    public final void w(Bundle bundle) {
        g(new k2(this, bundle));
    }

    public final void x(String str, String str2, Bundle bundle) {
        g(new l2(this, str, str2, bundle));
    }

    public final List y(String str, String str2) {
        q1 q1Var = new q1();
        g(new m2(this, str, str2, q1Var));
        List list = (List) q1.u3(q1Var.t3(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final void z(String str) {
        g(new n2(this, str));
    }
}
