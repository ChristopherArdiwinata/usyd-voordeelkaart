package jr;

import android.location.Location;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g0 extends zq.l implements h0 {
    public g0() {
        super("com.google.android.gms.maps.internal.IOnMyLocationClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        Location location = (Location) zq.m.a(parcel, Location.CREATOR);
        zq.m.b(parcel);
        q0(location);
        parcel2.writeNoException();
        return true;
    }
}
