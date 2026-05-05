package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends zq.l implements i {
    public h() {
        super("com.google.android.gms.maps.internal.IOnIndoorStateChangeListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            zzb();
        } else {
            if (i11 != 2) {
                return false;
            }
            zq.b bVarA = zq.x.A(parcel.readStrongBinder());
            zq.m.b(parcel);
            J1(bVarA);
        }
        parcel2.writeNoException();
        return true;
    }
}
