package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b0 extends zq.l implements c0 {
    public b0() {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            zq.e eVarA = zq.d.A(parcel.readStrongBinder());
            zq.m.b(parcel);
            a0(eVarA);
        } else if (i11 == 2) {
            zq.e eVarA2 = zq.d.A(parcel.readStrongBinder());
            zq.m.b(parcel);
            a(eVarA2);
        } else {
            if (i11 != 3) {
                return false;
            }
            zq.e eVarA3 = zq.d.A(parcel.readStrongBinder());
            zq.m.b(parcel);
            b(eVarA3);
        }
        parcel2.writeNoException();
        return true;
    }
}
