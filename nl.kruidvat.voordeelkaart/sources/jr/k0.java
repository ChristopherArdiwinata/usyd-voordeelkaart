package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k0 extends zq.l implements l0 {
    public k0() {
        super("com.google.android.gms.maps.internal.IOnPolygonClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        zq.h hVarA = zq.g.A(parcel.readStrongBinder());
        zq.m.b(parcel);
        A2(hVarA);
        parcel2.writeNoException();
        return true;
    }
}
