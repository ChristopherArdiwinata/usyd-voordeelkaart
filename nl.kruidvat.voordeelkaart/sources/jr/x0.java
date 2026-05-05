package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x0 extends zq.l implements y0 {
    public x0() {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            zq.e eVarA = zq.d.A(parcel.readStrongBinder());
            zq.m.b(parcel);
            sq.b bVarB = b(eVarA);
            parcel2.writeNoException();
            zq.m.d(parcel2, bVarB);
        } else {
            if (i11 != 2) {
                return false;
            }
            zq.e eVarA2 = zq.d.A(parcel.readStrongBinder());
            zq.m.b(parcel);
            sq.b bVarA = a(eVarA2);
            parcel2.writeNoException();
            zq.m.d(parcel2, bVarA);
        }
        return true;
    }
}
