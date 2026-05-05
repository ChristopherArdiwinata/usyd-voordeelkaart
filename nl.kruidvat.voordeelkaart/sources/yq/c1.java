package yq;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c1 extends d implements d1 {
    public c1() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // yq.d
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            z0 z0Var = (z0) m.a(parcel, z0.CREATOR);
            m.d(parcel);
            R(z0Var);
        } else {
            if (i11 != 2) {
                return false;
            }
            f();
        }
        return true;
    }
}
