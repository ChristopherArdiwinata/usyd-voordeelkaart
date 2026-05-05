package hq;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f35632a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f35633b = new LinkedBlockingQueue();

    @NonNull
    public IBinder a(long j11, @NonNull TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        q.k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f35632a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f35632a = true;
        IBinder iBinder = (IBinder) this.f35633b.poll(j11, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        this.f35633b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
    }
}
