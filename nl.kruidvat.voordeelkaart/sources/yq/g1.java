package yq;

import android.location.Location;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g1 extends d implements h1 {
    public g1() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // yq.d
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        Status status = (Status) m.a(parcel, Status.CREATOR);
        Location location = (Location) m.a(parcel, Location.CREATOR);
        m.d(parcel);
        T(status, location);
        return true;
    }
}
