package zq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends a implements v {
    t(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
    }

    @Override // zq.v
    public final boolean b0(v vVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, vVar);
        Parcel parcelW = w(19, parcelA);
        boolean zE = m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // zq.v
    public final int c() throws RemoteException {
        Parcel parcelW = w(20, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }
}
