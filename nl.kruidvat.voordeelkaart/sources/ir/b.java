package ir;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jr.a f39980a;

    @NonNull
    public static a a(@NonNull CameraPosition cameraPosition) {
        kq.q.m(cameraPosition, "cameraPosition must not be null");
        try {
            return new a(d().W0(cameraPosition));
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @NonNull
    public static a b(float f11, float f12) {
        try {
            return new a(d().k1(f11, f12));
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public static void c(@NonNull jr.a aVar) {
        f39980a = (jr.a) kq.q.l(aVar);
    }

    private static jr.a d() {
        return (jr.a) kq.q.m(f39980a, "CameraUpdateFactory is not initialized");
    }
}
