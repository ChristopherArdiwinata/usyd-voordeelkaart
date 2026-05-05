package at;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f9085a;

    /* synthetic */ e(f fVar, d dVar) {
        this.f9085a = fVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f9085a.f9089b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f9085a.c().post(new b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f9085a.f9089b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f9085a.c().post(new c(this));
    }
}
