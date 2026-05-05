package kq;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzaf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j1 implements ServiceConnection, m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f45388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f45390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f45391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i1 f45392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f45393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ l1 f45394g;

    public j1(l1 l1Var, i1 i1Var) {
        Objects.requireNonNull(l1Var);
        this.f45394g = l1Var;
        this.f45392e = i1Var;
        this.f45388a = new HashMap();
        this.f45389b = 2;
    }

    public final void a(String str) {
        i1 i1Var = this.f45392e;
        l1 l1Var = this.f45394g;
        l1Var.h().removeMessages(1, i1Var);
        l1Var.i().c(l1Var.g(), this);
        this.f45390c = false;
        this.f45389b = 2;
    }

    public final void b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f45388a.put(serviceConnection, serviceConnection2);
    }

    public final void c(ServiceConnection serviceConnection, String str) {
        this.f45388a.remove(serviceConnection);
    }

    public final boolean d() {
        return this.f45390c;
    }

    public final int e() {
        return this.f45389b;
    }

    public final boolean f(ServiceConnection serviceConnection) {
        return this.f45388a.containsKey(serviceConnection);
    }

    public final boolean g() {
        return this.f45388a.isEmpty();
    }

    public final IBinder h() {
        return this.f45391d;
    }

    public final ComponentName i() {
        return this.f45393f;
    }

    final /* synthetic */ ConnectionResult j(String str, Executor executor) throws Throwable {
        l1 l1Var;
        pq.a aVarI;
        Context contextG;
        i1 i1Var;
        try {
            Intent intentA = x0.a(this.f45394g.g(), this.f45392e);
            this.f45389b = 3;
            StrictMode.VmPolicy vmPolicyA = com.google.android.gms.common.util.s.a();
            try {
                l1Var = this.f45394g;
                aVarI = l1Var.i();
                contextG = l1Var.g();
                i1Var = this.f45392e;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                boolean zD = aVarI.d(contextG, str, intentA, this, 4225, executor);
                this.f45390c = zD;
                if (zD) {
                    l1Var.h().sendMessageDelayed(l1Var.h().obtainMessage(1, i1Var), l1Var.j());
                    ConnectionResult connectionResult = ConnectionResult.f15024f;
                    StrictMode.setVmPolicy(vmPolicyA);
                    return connectionResult;
                }
                this.f45389b = 2;
                try {
                    l1Var.i().c(l1Var.g(), this);
                } catch (IllegalArgumentException unused) {
                }
                ConnectionResult connectionResult2 = new ConnectionResult(16);
                StrictMode.setVmPolicy(vmPolicyA);
                return connectionResult2;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                StrictMode.setVmPolicy(vmPolicyA);
                throw th4;
            }
        } catch (zzaf e11) {
            return e11.f15111a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        l1 l1Var = this.f45394g;
        synchronized (l1Var.f()) {
            try {
                l1Var.h().removeMessages(1, this.f45392e);
                this.f45391d = iBinder;
                this.f45393f = componentName;
                Iterator it = this.f45388a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f45389b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        l1 l1Var = this.f45394g;
        synchronized (l1Var.f()) {
            try {
                l1Var.h().removeMessages(1, this.f45392e);
                this.f45391d = null;
                this.f45393f = componentName;
                Iterator it = this.f45388a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f45389b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
