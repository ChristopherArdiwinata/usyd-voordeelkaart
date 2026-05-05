package jq;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements c.a, c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f42524a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a.f f42525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f42526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u f42527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f42528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f42529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f42530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y0 f42531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f42532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f42533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ConnectionResult f42534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ e f42536q;

    public d0(e eVar, com.google.android.gms.common.api.b bVar) {
        Objects.requireNonNull(eVar);
        this.f42536q = eVar;
        this.f42524a = new LinkedList();
        this.f42528i = new HashSet();
        this.f42529j = new HashMap();
        this.f42533n = new ArrayList();
        this.f42534o = null;
        this.f42535p = 0;
        a.f fVarW = bVar.w(eVar.f().getLooper(), this);
        this.f42525f = fVarW;
        this.f42526g = bVar.q();
        this.f42527h = new u();
        this.f42530k = bVar.t();
        if (fVarW.g()) {
            this.f42531l = bVar.u(eVar.F(), eVar.f());
        } else {
            this.f42531l = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void K() {
        v();
        n(ConnectionResult.f15024f);
        k();
        Iterator it = this.f42529j.values().iterator();
        while (it.hasNext()) {
            n nVar = ((r0) it.next()).f42642a;
            if (o(nVar.c()) != null) {
                it.remove();
            } else {
                try {
                    nVar.d(this.f42525f, new sr.k<>());
                } catch (DeadObjectException unused) {
                    A(3);
                    this.f42525f.a("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e11) {
                    e = e11;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e12) {
                    e = e12;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        f();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void L(int i11) {
        v();
        this.f42532m = true;
        this.f42527h.d(i11, this.f42525f.o());
        b bVar = this.f42526g;
        e eVar = this.f42536q;
        eVar.f().sendMessageDelayed(Message.obtain(eVar.f(), 9, bVar), 5000L);
        eVar.f().sendMessageDelayed(Message.obtain(eVar.f(), 11, bVar), 120000L);
        eVar.b().c();
        Iterator it = this.f42529j.values().iterator();
        while (it.hasNext()) {
            ((r0) it.next()).f42644c.run();
        }
    }

    private final boolean e(@NonNull ConnectionResult connectionResult) {
        synchronized (e.f42540r) {
            try {
                e eVar = this.f42536q;
                if (eVar.d() == null || !eVar.e().contains(this.f42526g)) {
                    return false;
                }
                eVar.d().q(connectionResult, this.f42530k);
                eVar.a().u(eVar.F(), connectionResult, true);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void f() {
        Queue queue = this.f42524a;
        ArrayList arrayList = new ArrayList(queue);
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            e1 e1Var = (e1) arrayList.get(i11);
            if (!this.f42525f.l()) {
                return;
            }
            if (g(e1Var)) {
                queue.remove(e1Var);
            }
        }
    }

    private final boolean g(e1 e1Var) {
        if (!(e1Var instanceof p0)) {
            h(e1Var);
            return true;
        }
        p0 p0Var = (p0) e1Var;
        hq.c cVarO = o(p0Var.f(this));
        if (cVarO == null) {
            h(e1Var);
            return true;
        }
        String name = this.f42525f.getClass().getName();
        String strG = cVarO.g();
        long jI = cVarO.i();
        int length = name.length();
        StringBuilder sb2 = new StringBuilder(length + 53 + String.valueOf(strG).length() + 2 + String.valueOf(jI).length() + 2);
        sb2.append(name);
        sb2.append(" could not execute call because it requires feature (");
        sb2.append(strG);
        sb2.append(", ");
        sb2.append(jI);
        sb2.append(").");
        Log.w("GoogleApiManager", sb2.toString());
        e eVar = this.f42536q;
        if (!eVar.g() || !p0Var.g(this)) {
            p0Var.b(new UnsupportedApiCallException(cVarO));
            return true;
        }
        int iH = p0Var.h(this);
        e0 e0Var = new e0(this.f42526g, cVarO, null);
        List list = this.f42533n;
        int iIndexOf = list.indexOf(e0Var);
        if (iIndexOf >= 0) {
            e0 e0Var2 = (e0) list.get(iIndexOf);
            eVar.f().removeMessages(15, e0Var2);
            eVar.f().sendMessageDelayed(Message.obtain(eVar.f(), 15, e0Var2), 5000L);
            return false;
        }
        list.add(e0Var);
        eVar.f().sendMessageDelayed(Message.obtain(eVar.f(), 15, e0Var), 5000L);
        eVar.f().sendMessageDelayed(Message.obtain(eVar.f(), 16, e0Var), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null, null, Integer.valueOf(iH));
        if (e(connectionResult)) {
            String strG2 = cVarO.g();
            long jI2 = cVarO.i();
            StringBuilder sb3 = new StringBuilder(String.valueOf(strG2).length() + 61 + String.valueOf(jI2).length());
            sb3.append("A dialog should be displayed for missing feature: ");
            sb3.append(strG2);
            sb3.append(", version: ");
            sb3.append(jI2);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        if (!eVar.x(connectionResult, this.f42530k)) {
            return false;
        }
        String strG3 = cVarO.g();
        long jI3 = cVarO.i();
        StringBuilder sb4 = new StringBuilder(String.valueOf(strG3).length() + 55 + String.valueOf(jI3).length());
        sb4.append("Notification displayed for missing feature: ");
        sb4.append(strG3);
        sb4.append(", version: ");
        sb4.append(jI3);
        Log.w("GoogleApiManager", sb4.toString());
        return false;
    }

    private final void h(e1 e1Var) {
        e1Var.c(this.f42527h, G());
        try {
            e1Var.d(this);
        } catch (DeadObjectException unused) {
            A(1);
            this.f42525f.a("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void i(Status status, Exception exc, boolean z11) {
        kq.q.d(this.f42536q.f());
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f42524a.iterator();
        while (it.hasNext()) {
            e1 e1Var = (e1) it.next();
            if (!z11 || e1Var.f42560a == 2) {
                if (status != null) {
                    e1Var.a(status);
                } else {
                    e1Var.b(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void M(Status status) {
        kq.q.d(this.f42536q.f());
        i(status, null, false);
    }

    private final void k() {
        if (this.f42532m) {
            e eVar = this.f42536q;
            b bVar = this.f42526g;
            eVar.f().removeMessages(11, bVar);
            eVar.f().removeMessages(9, bVar);
            this.f42532m = false;
        }
    }

    private final void l() {
        b bVar = this.f42526g;
        e eVar = this.f42536q;
        eVar.f().removeMessages(12, bVar);
        eVar.f().sendMessageDelayed(eVar.f().obtainMessage(12, bVar), eVar.C());
    }

    private final boolean m(boolean z11) {
        kq.q.d(this.f42536q.f());
        a.f fVar = this.f42525f;
        if (!fVar.l() || !this.f42529j.isEmpty()) {
            return false;
        }
        if (!this.f42527h.b()) {
            fVar.a("Timing out service connection.");
            return true;
        }
        if (!z11) {
            return false;
        }
        l();
        return false;
    }

    private final void n(ConnectionResult connectionResult) {
        Set set = this.f42528i;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((f1) it.next()).b(this.f42526g, connectionResult, kq.p.a(connectionResult, ConnectionResult.f15024f) ? this.f42525f.c() : null);
        }
        set.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final hq.c o(hq.c[] cVarArr) {
        if (cVarArr != null && cVarArr.length != 0) {
            hq.c[] cVarArrN = this.f42525f.n();
            if (cVarArrN == null) {
                cVarArrN = new hq.c[0];
            }
            f2.a aVar = new f2.a(cVarArrN.length);
            for (hq.c cVar : cVarArrN) {
                aVar.put(cVar.g(), Long.valueOf(cVar.i()));
            }
            for (hq.c cVar2 : cVarArr) {
                Long l11 = (Long) aVar.get(cVar2.g());
                if (l11 == null || l11.longValue() < cVar2.i()) {
                    return cVar2;
                }
            }
        }
        return null;
    }

    @Override // jq.d
    public final void A(int i11) {
        e eVar = this.f42536q;
        if (Looper.myLooper() == eVar.f().getLooper()) {
            L(i11);
        } else {
            eVar.f().post(new a0(this, i11));
        }
    }

    public final boolean B() {
        return m(true);
    }

    @Override // jq.m
    public final void C(@NonNull ConnectionResult connectionResult) {
        q(connectionResult, null);
    }

    public final void D() {
        e eVar = this.f42536q;
        kq.q.d(eVar.f());
        a.f fVar = this.f42525f;
        if (fVar.l() || fVar.b()) {
            return;
        }
        try {
            int iA = eVar.b().a(eVar.F(), fVar);
            if (iA == 0) {
                g0 g0Var = new g0(eVar, fVar, this.f42526g);
                if (fVar.g()) {
                    ((y0) kq.q.l(this.f42531l)).u3(g0Var);
                }
                try {
                    fVar.i(g0Var);
                    return;
                } catch (SecurityException e11) {
                    q(new ConnectionResult(10), e11);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(iA, null);
            String name = this.f42525f.getClass().getName();
            String string = connectionResult.toString();
            StringBuilder sb2 = new StringBuilder(name.length() + 35 + string.length());
            sb2.append("The service for ");
            sb2.append(name);
            sb2.append(" is not available: ");
            sb2.append(string);
            Log.w("GoogleApiManager", sb2.toString());
            q(connectionResult, null);
        } catch (IllegalStateException e12) {
            q(new ConnectionResult(10), e12);
        }
    }

    public final void E(f1 f1Var) {
        kq.q.d(this.f42536q.f());
        this.f42528i.add(f1Var);
    }

    final boolean F() {
        return this.f42525f.l();
    }

    public final boolean G() {
        return this.f42525f.g();
    }

    public final int H() {
        return this.f42530k;
    }

    final int I() {
        return this.f42535p;
    }

    final void J() {
        this.f42535p++;
    }

    final /* synthetic */ boolean N(boolean z11) {
        return m(false);
    }

    final /* synthetic */ void O(e0 e0Var) {
        if (this.f42533n.contains(e0Var) && !this.f42532m) {
            if (this.f42525f.l()) {
                f();
            } else {
                D();
            }
        }
    }

    final /* synthetic */ void P(e0 e0Var) {
        hq.c[] cVarArrF;
        if (this.f42533n.remove(e0Var)) {
            e eVar = this.f42536q;
            eVar.f().removeMessages(15, e0Var);
            eVar.f().removeMessages(16, e0Var);
            hq.c cVarB = e0Var.b();
            Queue<e1> queue = this.f42524a;
            ArrayList arrayList = new ArrayList(queue.size());
            for (e1 e1Var : queue) {
                if ((e1Var instanceof p0) && (cVarArrF = ((p0) e1Var).f(this)) != null && com.google.android.gms.common.util.b.b(cVarArrF, cVarB)) {
                    arrayList.add(e1Var);
                }
            }
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                e1 e1Var2 = (e1) arrayList.get(i11);
                queue.remove(e1Var2);
                e1Var2.b(new UnsupportedApiCallException(cVarB));
            }
        }
    }

    final /* synthetic */ a.f Q() {
        return this.f42525f;
    }

    final /* synthetic */ b a() {
        return this.f42526g;
    }

    final /* synthetic */ boolean b() {
        return this.f42532m;
    }

    public final void p(@NonNull ConnectionResult connectionResult) {
        kq.q.d(this.f42536q.f());
        a.f fVar = this.f42525f;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb2 = new StringBuilder(name.length() + 25 + strValueOf.length());
        sb2.append("onSignInFailed for ");
        sb2.append(name);
        sb2.append(" with ");
        sb2.append(strValueOf);
        fVar.a(sb2.toString());
        q(connectionResult, null);
    }

    public final void q(@NonNull ConnectionResult connectionResult, Exception exc) {
        e eVar = this.f42536q;
        kq.q.d(eVar.f());
        y0 y0Var = this.f42531l;
        if (y0Var != null) {
            y0Var.v3();
        }
        v();
        eVar.b().c();
        n(connectionResult);
        if ((this.f42525f instanceof mq.j) && connectionResult.g() != 24) {
            eVar.D(true);
            eVar.f().sendMessageDelayed(eVar.f().obtainMessage(19), 300000L);
        }
        if (connectionResult.g() == 4) {
            M(e.f42539q);
            return;
        }
        if (connectionResult.g() == 25) {
            M(e.j(this.f42526g, connectionResult));
            return;
        }
        Queue queue = this.f42524a;
        if (queue.isEmpty()) {
            this.f42534o = connectionResult;
            return;
        }
        if (exc != null) {
            kq.q.d(eVar.f());
            i(null, exc, false);
            return;
        }
        if (!eVar.g()) {
            M(e.j(this.f42526g, connectionResult));
            return;
        }
        b bVar = this.f42526g;
        i(e.j(bVar, connectionResult), null, true);
        if (queue.isEmpty() || e(connectionResult) || eVar.x(connectionResult, this.f42530k)) {
            return;
        }
        if (connectionResult.g() == 18) {
            this.f42532m = true;
        }
        if (this.f42532m) {
            eVar.f().sendMessageDelayed(Message.obtain(eVar.f(), 9, bVar), 5000L);
        } else {
            M(e.j(bVar, connectionResult));
        }
    }

    public final void r(e1 e1Var) {
        kq.q.d(this.f42536q.f());
        if (this.f42525f.l()) {
            if (g(e1Var)) {
                l();
                return;
            } else {
                this.f42524a.add(e1Var);
                return;
            }
        }
        this.f42524a.add(e1Var);
        ConnectionResult connectionResult = this.f42534o;
        if (connectionResult == null || !connectionResult.y()) {
            D();
        } else {
            q(this.f42534o, null);
        }
    }

    public final void s() {
        kq.q.d(this.f42536q.f());
        M(e.f42538p);
        this.f42527h.c();
        for (j.a aVar : (j.a[]) this.f42529j.keySet().toArray(new j.a[0])) {
            r(new d1(aVar, new sr.k()));
        }
        n(new ConnectionResult(4));
        a.f fVar = this.f42525f;
        if (fVar.l()) {
            fVar.h(new c0(this));
        }
    }

    public final a.f t() {
        return this.f42525f;
    }

    public final Map u() {
        return this.f42529j;
    }

    public final void v() {
        kq.q.d(this.f42536q.f());
        this.f42534o = null;
    }

    @Override // jq.d
    public final void w(Bundle bundle) {
        e eVar = this.f42536q;
        if (Looper.myLooper() == eVar.f().getLooper()) {
            K();
        } else {
            eVar.f().post(new z(this));
        }
    }

    public final ConnectionResult x() {
        kq.q.d(this.f42536q.f());
        return this.f42534o;
    }

    public final void y() {
        kq.q.d(this.f42536q.f());
        if (this.f42532m) {
            D();
        }
    }

    public final void z() {
        e eVar = this.f42536q;
        kq.q.d(eVar.f());
        if (this.f42532m) {
            k();
            M(eVar.a().g(eVar.F()) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f42525f.a("Timing out connection while resuming.");
        }
    }
}
