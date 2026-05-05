package kr;

import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zq.h f45488a;

    public k(zq.h hVar) {
        this.f45488a = (zq.h) kq.q.l(hVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        try {
            return this.f45488a.Z2(((k) obj).f45488a);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public int hashCode() {
        try {
            return this.f45488a.c();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }
}
