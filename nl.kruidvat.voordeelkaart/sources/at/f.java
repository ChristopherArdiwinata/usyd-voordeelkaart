package at;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.play.integrity.internal.af;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f9087o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f9089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9090c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f9095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g0 f9096i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ServiceConnection f9100m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IInterface f9101n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f9091d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f9092e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f9093f = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final IBinder.DeathRecipient f9098k = new IBinder.DeathRecipient() { // from class: at.b0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            f.k(this.f9078a);
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicInteger f9099l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final WeakReference f9097j = new WeakReference(null);

    public f(Context context, z zVar, String str, Intent intent, g0 g0Var, f0 f0Var) {
        this.f9088a = context;
        this.f9089b = zVar;
        this.f9090c = str;
        this.f9095h = intent;
        this.f9096i = g0Var;
    }

    public static /* synthetic */ void k(f fVar) {
        fVar.f9089b.c("reportBinderDeath", new Object[0]);
        f0 f0Var = (f0) fVar.f9097j.get();
        if (f0Var != null) {
            fVar.f9089b.c("calling onBinderDied", new Object[0]);
            f0Var.a();
        } else {
            fVar.f9089b.c("%s : Binder has died.", fVar.f9090c);
            Iterator it = fVar.f9091d.iterator();
            while (it.hasNext()) {
                ((a0) it.next()).a(fVar.w());
            }
            fVar.f9091d.clear();
        }
        synchronized (fVar.f9093f) {
            fVar.x();
        }
    }

    static /* bridge */ /* synthetic */ void o(final f fVar, final sr.k kVar) {
        fVar.f9092e.add(kVar);
        kVar.a().d(new sr.e() { // from class: at.c0
            @Override // sr.e
            public final void a(sr.j jVar) {
                this.f9080a.u(kVar, jVar);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(f fVar, a0 a0Var) {
        if (fVar.f9101n != null || fVar.f9094g) {
            if (!fVar.f9094g) {
                a0Var.run();
                return;
            } else {
                fVar.f9089b.c("Waiting to bind to the service.", new Object[0]);
                fVar.f9091d.add(a0Var);
                return;
            }
        }
        fVar.f9089b.c("Initiate binding to the service.", new Object[0]);
        fVar.f9091d.add(a0Var);
        e eVar = new e(fVar, null);
        fVar.f9100m = eVar;
        fVar.f9094g = true;
        if (fVar.f9088a.bindService(fVar.f9095h, eVar, 1)) {
            return;
        }
        fVar.f9089b.c("Failed to bind to the service.", new Object[0]);
        fVar.f9094g = false;
        Iterator it = fVar.f9091d.iterator();
        while (it.hasNext()) {
            ((a0) it.next()).a(new af());
        }
        fVar.f9091d.clear();
    }

    static /* bridge */ /* synthetic */ void r(f fVar) {
        fVar.f9089b.c("linkToDeath", new Object[0]);
        try {
            fVar.f9101n.asBinder().linkToDeath(fVar.f9098k, 0);
        } catch (RemoteException e11) {
            fVar.f9089b.b(e11, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(f fVar) {
        fVar.f9089b.c("unlinkToDeath", new Object[0]);
        fVar.f9101n.asBinder().unlinkToDeath(fVar.f9098k, 0);
    }

    private final RemoteException w() {
        return new RemoteException(String.valueOf(this.f9090c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Iterator it = this.f9092e.iterator();
        while (it.hasNext()) {
            ((sr.k) it.next()).d(w());
        }
        this.f9092e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f9087o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f9090c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f9090c, 10);
                    handlerThread.start();
                    map.put(this.f9090c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f9090c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f9101n;
    }

    public final void t(a0 a0Var, sr.k kVar) {
        c().post(new d0(this, a0Var.c(), kVar, a0Var));
    }

    final /* synthetic */ void u(sr.k kVar, sr.j jVar) {
        synchronized (this.f9093f) {
            this.f9092e.remove(kVar);
        }
    }

    public final void v(sr.k kVar) {
        synchronized (this.f9093f) {
            this.f9092e.remove(kVar);
        }
        c().post(new e0(this));
    }
}
