package jr;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x extends zq.l implements y {
    public x() {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        b w0Var;
        if (i11 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            w0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
            w0Var = iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new w0(strongBinder);
        }
        zq.m.b(parcel);
        P2(w0Var);
        parcel2.writeNoException();
        return true;
    }
}
