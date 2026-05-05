package zq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends a implements k {
    i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate");
    }

    @Override // zq.k
    public final boolean W1(k kVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, kVar);
        Parcel parcelW = w(15, parcelA);
        boolean zE = m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // zq.k
    public final int d() throws RemoteException {
        Parcel parcelW = w(16, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }
}
