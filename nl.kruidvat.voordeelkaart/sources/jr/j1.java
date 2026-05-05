package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j1 extends zq.l implements k1 {
    public j1() {
        super("com.google.android.gms.maps.internal.IOnCircleClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        zq.s sVarA = zq.r.A(parcel.readStrongBinder());
        zq.m.b(parcel);
        d0(sVarA);
        parcel2.writeNoException();
        return true;
    }
}
