package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n extends zq.l implements o {
    public n() {
        super("com.google.android.gms.maps.internal.IOnInfoWindowLongClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        zq.e eVarA = zq.d.A(parcel.readStrongBinder());
        zq.m.b(parcel);
        a(eVarA);
        parcel2.writeNoException();
        return true;
    }
}
