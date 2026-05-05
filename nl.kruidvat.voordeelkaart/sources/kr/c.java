package kr;

import android.graphics.Bitmap;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static zq.p f45461a;

    @NonNull
    public static b a(@NonNull Bitmap bitmap) {
        kq.q.m(bitmap, "image must not be null");
        try {
            return new b(c().e0(bitmap));
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public static void b(zq.p pVar) {
        if (f45461a != null) {
            return;
        }
        f45461a = (zq.p) kq.q.m(pVar, "delegate must not be null");
    }

    private static zq.p c() {
        return (zq.p) kq.q.m(f45461a, "IBitmapDescriptorFactory is not initialized");
    }
}
