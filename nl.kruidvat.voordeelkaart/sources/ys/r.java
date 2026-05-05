package ys;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class r implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f91190a;

    /* synthetic */ r(t tVar, s sVar) {
        this.f91190a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f91190a.f91193b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f91190a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f91190a.f91193b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f91190a.c().post(new q(this));
    }
}
