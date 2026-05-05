package kq;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l1 extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f45398g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f45399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Handler f45400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k1 f45401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final pq.a f45402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f45403l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f45404m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile Executor f45405n;

    l1(Context context, Looper looper, Executor executor) {
        k1 k1Var = new k1(this, null);
        this.f45401j = k1Var;
        this.f45399h = context.getApplicationContext();
        this.f45400i = new xq.p(looper, k1Var);
        this.f45402k = pq.a.b();
        this.f45403l = 5000L;
        this.f45404m = 300000L;
        this.f45405n = executor;
    }

    @Override // kq.i
    protected final ConnectionResult c(i1 i1Var, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResultJ;
        q.m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f45398g;
        synchronized (map) {
            try {
                j1 j1Var = (j1) map.get(i1Var);
                if (executor == null) {
                    executor = this.f45405n;
                }
                if (j1Var == null) {
                    j1Var = new j1(this, i1Var);
                    j1Var.b(serviceConnection, serviceConnection, str);
                    connectionResultJ = j1Var.j(str, executor);
                    map.put(i1Var, j1Var);
                } else {
                    this.f45400i.removeMessages(0, i1Var);
                    if (j1Var.f(serviceConnection)) {
                        String string = i1Var.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    j1Var.b(serviceConnection, serviceConnection, str);
                    int iE = j1Var.e();
                    if (iE == 1) {
                        serviceConnection.onServiceConnected(j1Var.i(), j1Var.h());
                    } else if (iE == 2) {
                        connectionResultJ = j1Var.j(str, executor);
                    }
                    connectionResultJ = null;
                }
                if (j1Var.d()) {
                    return ConnectionResult.f15024f;
                }
                if (connectionResultJ == null) {
                    connectionResultJ = new ConnectionResult(-1);
                }
                return connectionResultJ;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kq.i
    protected final void e(i1 i1Var, ServiceConnection serviceConnection, String str) {
        q.m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f45398g;
        synchronized (map) {
            try {
                j1 j1Var = (j1) map.get(i1Var);
                if (j1Var == null) {
                    String string = i1Var.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!j1Var.f(serviceConnection)) {
                    String string2 = i1Var.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                j1Var.c(serviceConnection, str);
                if (j1Var.g()) {
                    this.f45400i.sendMessageDelayed(this.f45400i.obtainMessage(0, i1Var), this.f45403l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ HashMap f() {
        return this.f45398g;
    }

    final /* synthetic */ Context g() {
        return this.f45399h;
    }

    final /* synthetic */ Handler h() {
        return this.f45400i;
    }

    final /* synthetic */ pq.a i() {
        return this.f45402k;
    }

    final /* synthetic */ long j() {
        return this.f45404m;
    }
}
