package hr;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y extends yq.d implements z {
    public y() {
        super("com.google.android.gms.location.ILocationListener");
    }

    public static z A(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return iInterfaceQueryLocalInterface instanceof z ? (z) iInterfaceQueryLocalInterface : new x(iBinder);
    }

    @Override // yq.d
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            Location location = (Location) yq.m.a(parcel, Location.CREATOR);
            yq.m.d(parcel);
            K(location);
        } else {
            if (i11 != 2) {
                return false;
            }
            f();
        }
        return true;
    }
}
