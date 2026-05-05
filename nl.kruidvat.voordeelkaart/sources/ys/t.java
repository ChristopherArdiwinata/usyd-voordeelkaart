package ys;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.play.core.review.internal.zzu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f91191n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f91192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f91193b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f91198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f91199h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f91203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f91204m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f91195d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f91196e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f91197f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f91201j = new IBinder.DeathRecipient() { // from class: ys.k
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t.j(this.f91180a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f91202k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f91194c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f91200i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, xs.h hVar, o oVar) {
        this.f91192a = context;
        this.f91193b = iVar;
        this.f91199h = intent;
    }

    public static /* synthetic */ void j(t tVar) {
        tVar.f91193b.c("reportBinderDeath", new Object[0]);
        o oVar = (o) tVar.f91200i.get();
        if (oVar != null) {
            tVar.f91193b.c("calling onBinderDied", new Object[0]);
            oVar.zza();
        } else {
            tVar.f91193b.c("%s : Binder has died.", tVar.f91194c);
            Iterator it = tVar.f91195d.iterator();
            while (it.hasNext()) {
                ((j) it.next()).c(tVar.v());
            }
            tVar.f91195d.clear();
        }
        synchronized (tVar.f91197f) {
            tVar.w();
        }
    }

    static /* bridge */ /* synthetic */ void n(final t tVar, final sr.k kVar) {
        tVar.f91196e.add(kVar);
        kVar.a().d(new sr.e() { // from class: ys.l
            @Override // sr.e
            public final void a(sr.j jVar) {
                this.f91181a.t(kVar, jVar);
            }
        });
    }

    static /* bridge */ /* synthetic */ void p(t tVar, j jVar) {
        if (tVar.f91204m != null || tVar.f91198g) {
            if (!tVar.f91198g) {
                jVar.run();
                return;
            } else {
                tVar.f91193b.c("Waiting to bind to the service.", new Object[0]);
                tVar.f91195d.add(jVar);
                return;
            }
        }
        tVar.f91193b.c("Initiate binding to the service.", new Object[0]);
        tVar.f91195d.add(jVar);
        r rVar = new r(tVar, null);
        tVar.f91203l = rVar;
        tVar.f91198g = true;
        if (tVar.f91192a.bindService(tVar.f91199h, rVar, 1)) {
            return;
        }
        tVar.f91193b.c("Failed to bind to the service.", new Object[0]);
        tVar.f91198g = false;
        Iterator it = tVar.f91195d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(new zzu());
        }
        tVar.f91195d.clear();
    }

    static /* bridge */ /* synthetic */ void q(t tVar) {
        tVar.f91193b.c("linkToDeath", new Object[0]);
        try {
            tVar.f91204m.asBinder().linkToDeath(tVar.f91201j, 0);
        } catch (RemoteException e11) {
            tVar.f91193b.b(e11, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void r(t tVar) {
        tVar.f91193b.c("unlinkToDeath", new Object[0]);
        tVar.f91204m.asBinder().unlinkToDeath(tVar.f91201j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f91194c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Iterator it = this.f91196e.iterator();
        while (it.hasNext()) {
            ((sr.k) it.next()).d(v());
        }
        this.f91196e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f91191n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f91194c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f91194c, 10);
                    handlerThread.start();
                    map.put(this.f91194c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f91194c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f91204m;
    }

    public final void s(j jVar, sr.k kVar) {
        c().post(new m(this, jVar.b(), kVar, jVar));
    }

    final /* synthetic */ void t(sr.k kVar, sr.j jVar) {
        synchronized (this.f91197f) {
            this.f91196e.remove(kVar);
        }
    }

    public final void u(sr.k kVar) {
        synchronized (this.f91197f) {
            this.f91196e.remove(kVar);
        }
        c().post(new n(this));
    }
}
