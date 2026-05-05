package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l1 extends zq.l implements m1 {
    public l1() {
        super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        zq.v vVarA = zq.u.A(parcel.readStrongBinder());
        zq.m.b(parcel);
        X1(vVarA);
        parcel2.writeNoException();
        return true;
    }
}
