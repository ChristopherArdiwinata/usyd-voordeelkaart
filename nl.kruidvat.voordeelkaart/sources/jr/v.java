package jr;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v extends zq.l implements w {
    public v() {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        LatLng latLng = (LatLng) zq.m.a(parcel, LatLng.CREATOR);
        zq.m.b(parcel);
        q(latLng);
        parcel2.writeNoException();
        return true;
    }
}
