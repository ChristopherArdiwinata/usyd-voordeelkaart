package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z extends zq.l implements a0 {
    public z() {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        zq.e eVarA = zq.d.A(parcel.readStrongBinder());
        zq.m.b(parcel);
        boolean zA = a(eVarA);
        parcel2.writeNoException();
        parcel2.writeInt(zA ? 1 : 0);
        return true;
    }
}
