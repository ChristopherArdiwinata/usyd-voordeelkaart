package jq;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class e implements Handler.Callback {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static e f42541x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kq.u f42545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private kq.w f42546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f42547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.a f42548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final kq.k0 f42549g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Handler f42556n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f42557o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public static final Status f42538p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Status f42539q = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f42540r = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static volatile boolean f42542y = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f42543a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f42544b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f42550h = new AtomicInteger(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f42551i = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f42552j = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private v f42553k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f42554l = new f2.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f42555m = new f2.b();

    private e(Context context, Looper looper, com.google.android.gms.common.a aVar) {
        this.f42557o = true;
        this.f42547e = context;
        vq.f fVar = new vq.f(looper, this);
        this.f42556n = fVar;
        this.f42548f = aVar;
        this.f42549g = new kq.k0(aVar);
        if (com.google.android.gms.common.util.i.a(context)) {
            this.f42557o = false;
        }
        fVar.sendMessage(fVar.obtainMessage(6));
    }

    private final d0 h(com.google.android.gms.common.api.b bVar) {
        Map map = this.f42552j;
        b bVarQ = bVar.q();
        d0 d0Var = (d0) map.get(bVarQ);
        if (d0Var == null) {
            d0Var = new d0(this, bVar);
            map.put(bVarQ, d0Var);
        }
        if (d0Var.G()) {
            this.f42555m.add(bVarQ);
        }
        d0Var.D();
        return d0Var;
    }

    private final void i(sr.k kVar, int i11, com.google.android.gms.common.api.b bVar) {
        n0 n0VarB;
        if (i11 == 0 || (n0VarB = n0.b(this, i11, bVar.q())) == null) {
            return;
        }
        sr.j jVarA = kVar.a();
        final Handler handler = this.f42556n;
        Objects.requireNonNull(handler);
        jVarA.c(new Executor() { // from class: jq.i0
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, n0VarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status j(b bVar, ConnectionResult connectionResult) {
        String strB = bVar.b();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strB).length() + 63 + strValueOf.length());
        sb2.append("API: ");
        sb2.append(strB);
        sb2.append(" is not available on this device. Connection failed with: ");
        sb2.append(strValueOf);
        return new Status(connectionResult, sb2.toString());
    }

    private final void k() {
        kq.u uVar = this.f42545c;
        if (uVar != null) {
            if (uVar.f() > 0 || u()) {
                l().h(uVar);
            }
            this.f42545c = null;
        }
    }

    private final kq.w l() {
        if (this.f42546d == null) {
            this.f42546d = kq.v.a(this.f42547e);
        }
        return this.f42546d;
    }

    @NonNull
    public static e m(@NonNull Context context) {
        e eVar;
        synchronized (f42540r) {
            try {
                if (f42541x == null) {
                    f42541x = new e(context.getApplicationContext(), kq.i.b().getLooper(), com.google.android.gms.common.a.n());
                    if (f42542y) {
                        final Handler handler = f42541x.f42556n;
                        Objects.requireNonNull(handler);
                        kq.h.m0(new Executor() { // from class: jq.h0
                            @Override // java.util.concurrent.Executor
                            public final /* synthetic */ void execute(Runnable runnable) {
                                handler.post(runnable);
                            }
                        });
                    }
                }
                eVar = f42541x;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    final /* synthetic */ long C() {
        return this.f42543a;
    }

    final /* synthetic */ void D(boolean z11) {
        this.f42544b = true;
    }

    final /* synthetic */ Context F() {
        return this.f42547e;
    }

    final /* synthetic */ com.google.android.gms.common.a a() {
        return this.f42548f;
    }

    final /* synthetic */ kq.k0 b() {
        return this.f42549g;
    }

    final /* synthetic */ Map c() {
        return this.f42552j;
    }

    final /* synthetic */ v d() {
        return this.f42553k;
    }

    final /* synthetic */ Set e() {
        return this.f42554l;
    }

    final /* synthetic */ Handler f() {
        return this.f42556n;
    }

    final /* synthetic */ boolean g() {
        return this.f42557o;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        int i11 = message.what;
        d0 d0Var = null;
        switch (i11) {
            case 1:
                this.f42543a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                Handler handler = this.f42556n;
                handler.removeMessages(12);
                Iterator it = this.f42552j.keySet().iterator();
                while (it.hasNext()) {
                    handler.sendMessageDelayed(handler.obtainMessage(12, (b) it.next()), this.f42543a);
                }
                return true;
            case 2:
                f1 f1Var = (f1) message.obj;
                Iterator it2 = f1Var.a().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        b bVar = (b) it2.next();
                        d0 d0Var2 = (d0) this.f42552j.get(bVar);
                        if (d0Var2 == null) {
                            f1Var.b(bVar, new ConnectionResult(13), null);
                        } else if (d0Var2.F()) {
                            f1Var.b(bVar, ConnectionResult.f15024f, d0Var2.t().c());
                        } else {
                            ConnectionResult connectionResultX = d0Var2.x();
                            if (connectionResultX != null) {
                                f1Var.b(bVar, connectionResultX, null);
                            } else {
                                d0Var2.E(f1Var);
                                d0Var2.D();
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (d0 d0Var3 : this.f42552j.values()) {
                    d0Var3.v();
                    d0Var3.D();
                }
                return true;
            case 4:
            case 8:
            case 13:
                q0 q0Var = (q0) message.obj;
                Map map = this.f42552j;
                com.google.android.gms.common.api.b bVar2 = q0Var.f42634c;
                d0 d0VarH = (d0) map.get(bVar2.q());
                if (d0VarH == null) {
                    d0VarH = h(bVar2);
                }
                if (!d0VarH.G() || this.f42551i.get() == q0Var.f42633b) {
                    d0VarH.r(q0Var.f42632a);
                } else {
                    q0Var.f42632a.a(f42538p);
                    d0VarH.s();
                }
                return true;
            case 5:
                int i12 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it3 = this.f42552j.values().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        d0 d0Var4 = (d0) it3.next();
                        if (d0Var4.H() == i12) {
                            d0Var = d0Var4;
                        }
                    }
                }
                if (d0Var == null) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 65);
                    sb2.append("Could not find API instance ");
                    sb2.append(i12);
                    sb2.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                } else if (connectionResult.g() == 13) {
                    String strE = this.f42548f.e(connectionResult.g());
                    String strI = connectionResult.i();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strE).length() + 69 + String.valueOf(strI).length());
                    sb3.append("Error resolution was canceled by the user, original error message: ");
                    sb3.append(strE);
                    sb3.append(": ");
                    sb3.append(strI);
                    d0Var.M(new Status(17, sb3.toString()));
                } else {
                    d0Var.M(j(d0Var.a(), connectionResult));
                }
                return true;
            case 6:
                Context context = this.f42547e;
                if (context.getApplicationContext() instanceof Application) {
                    c.c((Application) context.getApplicationContext());
                    c.b().a(new y(this));
                    if (!c.b().e(true)) {
                        this.f42543a = 300000L;
                    }
                }
                return true;
            case 7:
                h((com.google.android.gms.common.api.b) message.obj);
                return true;
            case 9:
                Map map2 = this.f42552j;
                if (map2.containsKey(message.obj)) {
                    ((d0) map2.get(message.obj)).y();
                }
                return true;
            case 10:
                Set set = this.f42555m;
                Iterator it4 = set.iterator();
                while (it4.hasNext()) {
                    d0 d0Var5 = (d0) this.f42552j.remove((b) it4.next());
                    if (d0Var5 != null) {
                        d0Var5.s();
                    }
                }
                set.clear();
                return true;
            case 11:
                Map map3 = this.f42552j;
                if (map3.containsKey(message.obj)) {
                    ((d0) map3.get(message.obj)).z();
                }
                return true;
            case 12:
                Map map4 = this.f42552j;
                if (map4.containsKey(message.obj)) {
                    ((d0) map4.get(message.obj)).B();
                }
                return true;
            case 14:
                w wVar = (w) message.obj;
                b bVarA = wVar.a();
                Map map5 = this.f42552j;
                if (map5.containsKey(bVarA)) {
                    wVar.b().c(Boolean.valueOf(((d0) map5.get(bVarA)).N(false)));
                } else {
                    wVar.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                e0 e0Var = (e0) message.obj;
                Map map6 = this.f42552j;
                if (map6.containsKey(e0Var.a())) {
                    ((d0) map6.get(e0Var.a())).O(e0Var);
                }
                return true;
            case 16:
                e0 e0Var2 = (e0) message.obj;
                Map map7 = this.f42552j;
                if (map7.containsKey(e0Var2.a())) {
                    ((d0) map7.get(e0Var2.a())).P(e0Var2);
                }
                return true;
            case 17:
                k();
                return true;
            case 18:
                o0 o0Var = (o0) message.obj;
                long j11 = o0Var.f42628c;
                if (j11 == 0) {
                    l().h(new kq.u(o0Var.f42627b, Arrays.asList(o0Var.f42626a)));
                } else {
                    kq.u uVar = this.f42545c;
                    if (uVar != null) {
                        List listG = uVar.g();
                        if (uVar.f() != o0Var.f42627b || (listG != null && listG.size() >= o0Var.f42629d)) {
                            this.f42556n.removeMessages(17);
                            k();
                        } else {
                            this.f42545c.i(o0Var.f42626a);
                        }
                    }
                    if (this.f42545c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(o0Var.f42626a);
                        this.f42545c = new kq.u(o0Var.f42627b, arrayList);
                        Handler handler2 = this.f42556n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), j11);
                    }
                }
                return true;
            case 19:
                this.f42544b = false;
                return true;
            default:
                StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 20);
                sb4.append("Unknown message id: ");
                sb4.append(i11);
                Log.w("GoogleApiManager", sb4.toString());
                return false;
        }
    }

    public final int n() {
        return this.f42550h.getAndIncrement();
    }

    public final void o(@NonNull com.google.android.gms.common.api.b bVar) {
        Handler handler = this.f42556n;
        handler.sendMessage(handler.obtainMessage(7, bVar));
    }

    public final void p(@NonNull v vVar) {
        synchronized (f42540r) {
            try {
                if (this.f42553k != vVar) {
                    this.f42553k = vVar;
                    this.f42554l.clear();
                }
                this.f42554l.addAll(vVar.u());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final void q(@NonNull v vVar) {
        synchronized (f42540r) {
            try {
                if (this.f42553k == vVar) {
                    this.f42553k = null;
                    this.f42554l.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final d0 r(b bVar) {
        return (d0) this.f42552j.get(bVar);
    }

    public final void s() {
        Handler handler = this.f42556n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void t(@NonNull com.google.android.gms.common.api.b bVar, int i11, @NonNull r rVar, @NonNull sr.k kVar, @NonNull q qVar) {
        i(kVar, rVar.e(), bVar);
        q0 q0Var = new q0(new c1(i11, rVar, kVar, qVar), this.f42551i.get(), bVar);
        Handler handler = this.f42556n;
        handler.sendMessage(handler.obtainMessage(4, q0Var));
    }

    final boolean u() {
        if (this.f42544b) {
            return false;
        }
        kq.s sVarA = kq.r.b().a();
        if (sVarA != null && !sVarA.i()) {
            return false;
        }
        int iB = this.f42549g.b(this.f42547e, 203400000);
        return iB == -1 || iB == 0;
    }

    @NonNull
    public final sr.j v(@NonNull com.google.android.gms.common.api.b bVar, @NonNull n nVar, @NonNull t tVar, @NonNull Runnable runnable) {
        sr.k kVar = new sr.k();
        i(kVar, nVar.f(), bVar);
        q0 q0Var = new q0(new b1(new r0(nVar, tVar, runnable), kVar), this.f42551i.get(), bVar);
        Handler handler = this.f42556n;
        handler.sendMessage(handler.obtainMessage(8, q0Var));
        return kVar.a();
    }

    @NonNull
    public final sr.j w(@NonNull com.google.android.gms.common.api.b bVar, @NonNull j.a aVar, int i11) {
        sr.k kVar = new sr.k();
        i(kVar, i11, bVar);
        q0 q0Var = new q0(new d1(aVar, kVar), this.f42551i.get(), bVar);
        Handler handler = this.f42556n;
        handler.sendMessage(handler.obtainMessage(13, q0Var));
        return kVar.a();
    }

    final boolean x(ConnectionResult connectionResult, int i11) {
        return this.f42548f.t(this.f42547e, connectionResult, i11);
    }

    public final void y(@NonNull ConnectionResult connectionResult, int i11) {
        if (x(connectionResult, i11)) {
            return;
        }
        Handler handler = this.f42556n;
        handler.sendMessage(handler.obtainMessage(5, i11, 0, connectionResult));
    }

    final void z(kq.o oVar, int i11, long j11, int i12) {
        o0 o0Var = new o0(oVar, i11, j11, i12);
        Handler handler = this.f42556n;
        handler.sendMessage(handler.obtainMessage(18, o0Var));
    }
}
