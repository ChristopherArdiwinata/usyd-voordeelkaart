package kq;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f45295b;

    public b1(c cVar, int i11) {
        Objects.requireNonNull(cVar);
        this.f45295b = cVar;
        this.f45294a = i11;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar = this.f45295b;
        if (iBinder == null) {
            cVar.Z(16);
            return;
        }
        synchronized (cVar.b0()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                cVar.c0((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof m)) ? new r0(iBinder) : (m) iInterfaceQueryLocalInterface);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f45295b.V(0, null, this.f45294a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        c cVar = this.f45295b;
        synchronized (cVar.b0()) {
            cVar.c0(null);
        }
        c cVar2 = this.f45295b;
        int i11 = this.f45294a;
        Handler handler = cVar2.f45307l;
        handler.sendMessage(handler.obtainMessage(6, i11, 1));
    }
}
