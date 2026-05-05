package com.google.firebase;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import jq.c;
import kq.p;
import kq.q;
import mu.n;
import mu.t;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f19036k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Map<String, f> f19037l = new f2.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f19040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final mu.n f19041d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t<ew.a> f19044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final yv.b<wv.f> f19045h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f19042e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f19043f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<a> f19046i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<g> f19047j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: FirebaseApp.java */
    public interface a {
        void a(boolean z11);
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    private static class b implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference<b> f19048a = new AtomicReference<>();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (com.google.android.gms.common.util.l.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f19048a.get() == null) {
                    b bVar = new b();
                    if (androidx.camera.view.i.a(f19048a, null, bVar)) {
                        jq.c.c(application);
                        jq.c.b().a(bVar);
                    }
                }
            }
        }

        @Override // jq.c.a
        public void a(boolean z11) {
            synchronized (f.f19036k) {
                try {
                    for (f fVar : new ArrayList(f.f19037l.values())) {
                        if (fVar.f19042e.get()) {
                            fVar.w(z11);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    private static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference<c> f19049b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f19050a;

        public c(Context context) {
            this.f19050a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f19049b.get() == null) {
                c cVar = new c(context);
                if (androidx.camera.view.i.a(f19049b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f19050a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (f.f19036k) {
                try {
                    Iterator<f> it = f.f19037l.values().iterator();
                    while (it.hasNext()) {
                        it.next().p();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c();
        }
    }

    protected f(final Context context, String str, m mVar) {
        this.f19038a = (Context) q.l(context);
        this.f19039b = q.f(str);
        this.f19040c = (m) q.l(mVar);
        n nVarB = FirebaseInitProvider.b();
        ax.c.b("Firebase");
        ax.c.b("ComponentDiscovery");
        List<yv.b<ComponentRegistrar>> listB = mu.f.c(context, ComponentDiscoveryService.class).b();
        ax.c.a();
        ax.c.b("Runtime");
        n.b bVarF = mu.n.m(nu.k.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(mu.c.q(context, Context.class, new Class[0])).b(mu.c.q(this, f.class, new Class[0])).b(mu.c.q(mVar, m.class, new Class[0])).f(new ax.b());
        if (j7.k.a(context) && FirebaseInitProvider.c()) {
            bVarF.b(mu.c.q(nVarB, n.class, new Class[0]));
        }
        mu.n nVarE = bVarF.e();
        this.f19041d = nVarE;
        ax.c.a();
        this.f19044g = new t<>(new yv.b() { // from class: com.google.firebase.d
            @Override // yv.b
            public final Object get() {
                return f.b(this.f19033a, context);
            }
        });
        this.f19045h = nVarE.d(wv.f.class);
        g(new a() { // from class: com.google.firebase.e
            @Override // com.google.firebase.f.a
            public final void a(boolean z11) {
                f.a(this.f19035a, z11);
            }
        });
        ax.c.a();
    }

    public static /* synthetic */ void a(f fVar, boolean z11) {
        if (z11) {
            fVar.getClass();
        } else {
            fVar.f19045h.get().h();
        }
    }

    public static /* synthetic */ ew.a b(f fVar, Context context) {
        return new ew.a(context, fVar.o(), (kv.c) fVar.f19041d.a(kv.c.class));
    }

    private void i() {
        q.q(!this.f19043f.get(), "FirebaseApp was deleted");
    }

    @NonNull
    public static f l() {
        f fVar;
        synchronized (f19036k) {
            try {
                fVar = f19037l.get("[DEFAULT]");
                if (fVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + com.google.android.gms.common.util.m.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                fVar.f19045h.get().h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (!j7.k.a(this.f19038a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m());
            c.b(this.f19038a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m());
        this.f19041d.p(u());
        this.f19045h.get().h();
    }

    public static f q(@NonNull Context context) {
        synchronized (f19036k) {
            try {
                if (f19037l.containsKey("[DEFAULT]")) {
                    return l();
                }
                m mVarA = m.a(context);
                if (mVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return r(context, mVarA);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    public static f r(@NonNull Context context, @NonNull m mVar) {
        return s(context, mVar, "[DEFAULT]");
    }

    @NonNull
    public static f s(@NonNull Context context, @NonNull m mVar, @NonNull String str) {
        f fVar;
        b.c(context);
        String strV = v(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f19036k) {
            Map<String, f> map = f19037l;
            q.q(!map.containsKey(strV), "FirebaseApp name " + strV + " already exists!");
            q.m(context, "Application context cannot be null.");
            fVar = new f(context, strV, mVar);
            map.put(strV, fVar);
        }
        fVar.p();
        return fVar;
    }

    private static String v(@NonNull String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z11) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.f19046i.iterator();
        while (it.hasNext()) {
            it.next().a(z11);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f19039b.equals(((f) obj).m());
        }
        return false;
    }

    public void g(a aVar) {
        i();
        if (this.f19042e.get() && jq.c.b().d()) {
            aVar.a(true);
        }
        this.f19046i.add(aVar);
    }

    public void h(@NonNull g gVar) {
        i();
        q.l(gVar);
        this.f19047j.add(gVar);
    }

    public int hashCode() {
        return this.f19039b.hashCode();
    }

    public <T> T j(Class<T> cls) {
        i();
        return (T) this.f19041d.a(cls);
    }

    @NonNull
    public Context k() {
        i();
        return this.f19038a;
    }

    @NonNull
    public String m() {
        i();
        return this.f19039b;
    }

    @NonNull
    public m n() {
        i();
        return this.f19040c;
    }

    public String o() {
        return com.google.android.gms.common.util.c.a(m().getBytes(Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.a(n().c().getBytes(Charset.defaultCharset()));
    }

    public boolean t() {
        i();
        return this.f19044g.get().b();
    }

    public String toString() {
        return p.c(this).a("name", this.f19039b).a("options", this.f19040c).toString();
    }

    public boolean u() {
        return "[DEFAULT]".equals(m());
    }
}
