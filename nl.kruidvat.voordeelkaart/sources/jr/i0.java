package jr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i0 extends zq.l implements j0 {
    public i0() {
        super("com.google.android.gms.maps.internal.IOnPoiClickListener");
    }

    @Override // zq.l
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        kr.j jVar = (kr.j) zq.m.a(parcel, kr.j.CREATOR);
        zq.m.b(parcel);
        B0(jVar);
        parcel2.writeNoException();
        return true;
    }
}
