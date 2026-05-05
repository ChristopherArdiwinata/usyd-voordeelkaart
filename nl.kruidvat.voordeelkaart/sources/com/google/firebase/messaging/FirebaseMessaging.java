package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.s0;
import com.google.firebase.messaging.w0;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import xv.a;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static w0 f19647n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static ScheduledExecutorService f19649p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f19650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xv.a f19651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f19652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f19653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s0 f19654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f19655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f19656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f19657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final sr.j<b1> f19658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i0 f19659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f19661l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f19646m = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static yv.b<np.j> f19648o = new yv.b() { // from class: com.google.firebase.messaging.r
        @Override // yv.b
        public final Object get() {
            return FirebaseMessaging.d();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final kv.d f19662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private kv.b<com.google.firebase.b> f19664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f19665d;

        a(kv.d dVar) {
            this.f19662a = dVar;
        }

        public static /* synthetic */ void a(a aVar, kv.a aVar2) {
            if (aVar.c()) {
                FirebaseMessaging.this.B();
            }
        }

        private Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextK = FirebaseMessaging.this.f19650a.k();
            SharedPreferences sharedPreferences = contextK.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextK.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextK.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f19663b) {
                    return;
                }
                Boolean boolD = d();
                this.f19665d = boolD;
                if (boolD == null) {
                    kv.b<com.google.firebase.b> bVar = new kv.b() { // from class: com.google.firebase.messaging.a0
                        @Override // kv.b
                        public final void a(kv.a aVar) {
                            FirebaseMessaging.a.a(this.f19691a, aVar);
                        }
                    };
                    this.f19664c = bVar;
                    this.f19662a.b(com.google.firebase.b.class, bVar);
                }
                this.f19663b = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f19665d;
            } catch (Throwable th2) {
                throw th2;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f19650a.t();
        }
    }

    FirebaseMessaging(com.google.firebase.f fVar, xv.a aVar, yv.b<rw.i> bVar, yv.b<wv.j> bVar2, zv.e eVar, yv.b<np.j> bVar3, kv.d dVar) {
        this(fVar, aVar, bVar, bVar2, eVar, bVar3, dVar, new i0(fVar.k()));
    }

    private synchronized void A() {
        if (!this.f19660k) {
            C(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        xv.a aVar = this.f19651b;
        if (aVar != null) {
            aVar.a();
        } else if (D(r())) {
            A();
        }
    }

    public static /* synthetic */ sr.j a(FirebaseMessaging firebaseMessaging, String str, w0.a aVar, String str2) {
        o(firebaseMessaging.f19652c).f(firebaseMessaging.p(), str, str2, firebaseMessaging.f19659j.a());
        if (aVar == null || !str2.equals(aVar.f19815a)) {
            firebaseMessaging.v(str2);
        }
        return sr.m.f(str2);
    }

    public static /* synthetic */ void b(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.w()) {
            firebaseMessaging.B();
        }
    }

    public static /* synthetic */ void c(FirebaseMessaging firebaseMessaging, sr.k kVar) {
        firebaseMessaging.getClass();
        try {
            kVar.c(firebaseMessaging.k());
        } catch (Exception e11) {
            kVar.b(e11);
        }
    }

    public static /* synthetic */ np.j d() {
        return null;
    }

    public static /* synthetic */ void f(FirebaseMessaging firebaseMessaging, gq.a aVar) {
        firebaseMessaging.getClass();
        if (aVar != null) {
            h0.y(aVar.f());
            firebaseMessaging.t();
        }
    }

    @NonNull
    @Keep
    static synchronized FirebaseMessaging getInstance(@NonNull com.google.firebase.f fVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) fVar.j(FirebaseMessaging.class);
        kq.q.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static /* synthetic */ void h(FirebaseMessaging firebaseMessaging, b1 b1Var) {
        if (firebaseMessaging.w()) {
            b1Var.n();
        }
    }

    @NonNull
    public static synchronized FirebaseMessaging n() {
        return getInstance(com.google.firebase.f.l());
    }

    @NonNull
    private static synchronized w0 o(Context context) {
        try {
            if (f19647n == null) {
                f19647n = new w0(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19647n;
    }

    private String p() {
        return "[DEFAULT]".equals(this.f19650a.m()) ? "" : this.f19650a.o();
    }

    public static np.j s() {
        return f19648o.get();
    }

    private void t() {
        this.f19653d.e().g(this.f19656g, new sr.g() { // from class: com.google.firebase.messaging.w
            @Override // sr.g
            public final void a(Object obj) {
                FirebaseMessaging.f(this.f19812a, (gq.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        m0.c(this.f19652c);
        o0.f(this.f19652c, this.f19653d, z());
        if (z()) {
            t();
        }
    }

    private void v(String str) {
        if ("[DEFAULT]".equals(this.f19650a.m())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f19650a.m());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new n(this.f19652c).g(intent);
        }
    }

    private boolean z() {
        m0.c(this.f19652c);
        if (!m0.d(this.f19652c)) {
            return false;
        }
        if (this.f19650a.j(cu.a.class) != null) {
            return true;
        }
        return h0.a() && f19648o != null;
    }

    synchronized void C(long j11) {
        l(new x0(this, Math.min(Math.max(30L, 2 * j11), f19646m)), j11);
        this.f19660k = true;
    }

    boolean D(w0.a aVar) {
        return aVar == null || aVar.b(this.f19659j.a());
    }

    String k() throws IOException {
        xv.a aVar = this.f19651b;
        if (aVar != null) {
            try {
                return (String) sr.m.a(aVar.c());
            } catch (InterruptedException | ExecutionException e11) {
                throw new IOException(e11);
            }
        }
        final w0.a aVarR = r();
        if (!D(aVarR)) {
            return aVarR.f19815a;
        }
        final String strC = i0.c(this.f19650a);
        try {
            return (String) sr.m.a(this.f19654e.b(strC, new s0.a() { // from class: com.google.firebase.messaging.x
                @Override // com.google.firebase.messaging.s0.a
                public final sr.j start() {
                    FirebaseMessaging firebaseMessaging = this.f19818a;
                    return firebaseMessaging.f19653d.f().q(firebaseMessaging.f19657h, new sr.i() { // from class: com.google.firebase.messaging.y
                        @Override // sr.i
                        public final sr.j a(Object obj) {
                            return FirebaseMessaging.a(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e12) {
            throw new IOException(e12);
        }
    }

    void l(Runnable runnable, long j11) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f19649p == null) {
                    f19649p = new ScheduledThreadPoolExecutor(1, new qq.b("TAG"));
                }
                f19649p.schedule(runnable, j11, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    Context m() {
        return this.f19652c;
    }

    @NonNull
    public sr.j<String> q() {
        xv.a aVar = this.f19651b;
        if (aVar != null) {
            return aVar.c();
        }
        final sr.k kVar = new sr.k();
        this.f19656g.execute(new Runnable() { // from class: com.google.firebase.messaging.z
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.c(this.f19834a, kVar);
            }
        });
        return kVar.a();
    }

    w0.a r() {
        return o(this.f19652c).d(p(), i0.c(this.f19650a));
    }

    public boolean w() {
        return this.f19655f.c();
    }

    boolean x() {
        return this.f19659j.g();
    }

    synchronized void y(boolean z11) {
        this.f19660k = z11;
    }

    FirebaseMessaging(com.google.firebase.f fVar, xv.a aVar, yv.b<rw.i> bVar, yv.b<wv.j> bVar2, zv.e eVar, yv.b<np.j> bVar3, kv.d dVar, i0 i0Var) {
        this(fVar, aVar, bVar3, dVar, i0Var, new d0(fVar, i0Var, bVar, bVar2, eVar), o.f(), o.c(), o.b());
    }

    FirebaseMessaging(com.google.firebase.f fVar, xv.a aVar, yv.b<np.j> bVar, kv.d dVar, i0 i0Var, d0 d0Var, Executor executor, Executor executor2, Executor executor3) {
        this.f19660k = false;
        f19648o = bVar;
        this.f19650a = fVar;
        this.f19651b = aVar;
        this.f19655f = new a(dVar);
        Context contextK = fVar.k();
        this.f19652c = contextK;
        q qVar = new q();
        this.f19661l = qVar;
        this.f19659j = i0Var;
        this.f19653d = d0Var;
        this.f19654e = new s0(executor);
        this.f19656g = executor2;
        this.f19657h = executor3;
        Context contextK2 = fVar.k();
        if (contextK2 instanceof Application) {
            ((Application) contextK2).registerActivityLifecycleCallbacks(qVar);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextK2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.b(new a.InterfaceC1303a() { // from class: com.google.firebase.messaging.s
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.t
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.b(this.f19797a);
            }
        });
        sr.j<b1> jVarE = b1.e(this, i0Var, d0Var, contextK, o.g());
        this.f19658i = jVarE;
        jVarE.g(executor2, new sr.g() { // from class: com.google.firebase.messaging.u
            @Override // sr.g
            public final void a(Object obj) {
                FirebaseMessaging.h(this.f19803a, (b1) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f19805a.u();
            }
        });
    }
}
