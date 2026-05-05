package com.google.firebase.remoteconfig;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.camera.view.i;
import com.google.android.gms.common.util.d;
import com.google.android.gms.common.util.e;
import com.google.android.gms.common.util.h;
import com.google.firebase.f;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.o;
import com.google.firebase.remoteconfig.internal.p;
import com.google.firebase.remoteconfig.internal.t;
import com.google.firebase.remoteconfig.internal.u;
import com.google.firebase.remoteconfig.internal.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import jq.c;

/* JADX INFO: compiled from: RemoteConfigComponent.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements uw.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final e f20039j = h.d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Random f20040k = new Random();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map<String, com.google.firebase.remoteconfig.a> f20041l = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.google.firebase.remoteconfig.a> f20042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f20043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f20044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f20045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final zv.e f20046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zt.b f20047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final yv.b<cu.a> f20048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, String> f20050i;

    /* JADX INFO: compiled from: RemoteConfigComponent.java */
    private static class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AtomicReference<a> f20051a = new AtomicReference<>();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<a> atomicReference = f20051a;
            if (atomicReference.get() == null) {
                a aVar = new a();
                if (i.a(atomicReference, null, aVar)) {
                    jq.c.c(application);
                    jq.c.b().a(aVar);
                }
            }
        }

        @Override // jq.c.a
        public void a(boolean z11) {
            c.q(z11);
        }
    }

    c(Context context, @du.b ScheduledExecutorService scheduledExecutorService, f fVar, zv.e eVar, zt.b bVar, yv.b<cu.a> bVar2) {
        this(context, scheduledExecutorService, fVar, eVar, bVar, bVar2, true);
    }

    public static /* synthetic */ cu.a b() {
        return null;
    }

    private com.google.firebase.remoteconfig.internal.f f(String str, String str2) {
        return com.google.firebase.remoteconfig.internal.f.h(this.f20044c, u.c(this.f20043b, String.format("%s_%s_%s_%s.json", "frc", this.f20049h, str, str2)));
    }

    private o j(com.google.firebase.remoteconfig.internal.f fVar, com.google.firebase.remoteconfig.internal.f fVar2) {
        return new o(this.f20044c, fVar, fVar2);
    }

    private static x k(f fVar, String str, yv.b<cu.a> bVar) {
        if (p(fVar) && str.equals("firebase")) {
            return new x(bVar);
        }
        return null;
    }

    private tw.e m(com.google.firebase.remoteconfig.internal.f fVar, com.google.firebase.remoteconfig.internal.f fVar2) {
        return new tw.e(fVar, tw.a.a(fVar, fVar2), this.f20044c);
    }

    static t n(Context context, String str, String str2) {
        return new t(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    private static boolean o(f fVar, String str) {
        return str.equals("firebase") && p(fVar);
    }

    private static boolean p(f fVar) {
        return fVar.m().equals("[DEFAULT]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void q(boolean z11) {
        Iterator<com.google.firebase.remoteconfig.a> it = f20041l.values().iterator();
        while (it.hasNext()) {
            it.next().m(z11);
        }
    }

    @Override // uw.a
    public void a(@NonNull String str, @NonNull vw.f fVar) {
        e(str).j().e(fVar);
    }

    synchronized com.google.firebase.remoteconfig.a d(f fVar, String str, zv.e eVar, zt.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.f fVar2, com.google.firebase.remoteconfig.internal.f fVar3, com.google.firebase.remoteconfig.internal.f fVar4, m mVar, o oVar, t tVar, tw.e eVar2) throws Throwable {
        c cVar;
        String str2;
        try {
            try {
                if (this.f20042a.containsKey(str)) {
                    cVar = this;
                    str2 = str;
                } else {
                    cVar = this;
                    str2 = str;
                    com.google.firebase.remoteconfig.a aVar = new com.google.firebase.remoteconfig.a(this.f20043b, fVar, eVar, o(fVar, str) ? bVar : null, executor, fVar2, fVar3, fVar4, mVar, oVar, tVar, l(fVar, eVar, mVar, fVar3, this.f20043b, str, tVar), eVar2);
                    aVar.n();
                    cVar.f20042a.put(str2, aVar);
                    f20041l.put(str2, aVar);
                }
                return cVar.f20042a.get(str2);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public synchronized com.google.firebase.remoteconfig.a e(String str) throws Throwable {
        Throwable th2;
        try {
            try {
                com.google.firebase.remoteconfig.internal.f fVarF = f(str, "fetch");
                com.google.firebase.remoteconfig.internal.f fVarF2 = f(str, "activate");
                com.google.firebase.remoteconfig.internal.f fVarF3 = f(str, "defaults");
                t tVarN = n(this.f20043b, this.f20049h, str);
                o oVarJ = j(fVarF2, fVarF3);
                final x xVarK = k(this.f20045d, str, this.f20048g);
                if (xVarK != null) {
                    try {
                        oVarJ.b(new d() { // from class: sw.k
                            @Override // com.google.android.gms.common.util.d
                            public final void accept(Object obj, Object obj2) {
                                xVarK.a((String) obj, (com.google.firebase.remoteconfig.internal.g) obj2);
                            }
                        });
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                return d(this.f20045d, str, this.f20046e, this.f20047f, this.f20044c, fVarF, fVarF2, fVarF3, h(str, fVarF, tVarN), oVarJ, tVarN, m(fVarF2, fVarF3));
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    com.google.firebase.remoteconfig.a g() {
        return e("firebase");
    }

    synchronized m h(String str, com.google.firebase.remoteconfig.internal.f fVar, t tVar) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return new m(this.f20046e, p(this.f20045d) ? this.f20048g : new yv.b() { // from class: sw.l
            @Override // yv.b
            public final Object get() {
                return com.google.firebase.remoteconfig.c.b();
            }
        }, this.f20044c, f20039j, f20040k, fVar, i(this.f20045d.n().b(), str, tVar), tVar, this.f20050i);
    }

    ConfigFetchHttpClient i(String str, String str2, t tVar) {
        return new ConfigFetchHttpClient(this.f20043b, this.f20045d.n().c(), str, str2, tVar.c(), tVar.c());
    }

    synchronized p l(f fVar, zv.e eVar, m mVar, com.google.firebase.remoteconfig.internal.f fVar2, Context context, String str, t tVar) {
        return new p(fVar, eVar, mVar, fVar2, context, str, tVar, this.f20044c);
    }

    protected c(Context context, ScheduledExecutorService scheduledExecutorService, f fVar, zv.e eVar, zt.b bVar, yv.b<cu.a> bVar2, boolean z11) {
        this.f20042a = new HashMap();
        this.f20050i = new HashMap();
        this.f20043b = context;
        this.f20044c = scheduledExecutorService;
        this.f20045d = fVar;
        this.f20046e = eVar;
        this.f20047f = bVar;
        this.f20048g = bVar2;
        this.f20049h = fVar.n().c();
        a.c(context);
        if (z11) {
            sr.m.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.remoteconfig.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f20038a.g();
                }
            });
        }
    }
}
