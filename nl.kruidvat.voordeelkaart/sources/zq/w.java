package zq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends a implements b {
    w(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IIndoorBuildingDelegate");
    }

    @Override // zq.b
    public final boolean L0(b bVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, bVar);
        Parcel parcelW = w(5, parcelA);
        boolean zE = m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // zq.b
    public final int h() throws RemoteException {
        Parcel parcelW = w(6, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }
}
