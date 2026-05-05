package zq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends a implements s {
    q(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate");
    }

    @Override // zq.s
    public final boolean T2(s sVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, sVar);
        Parcel parcelW = w(17, parcelA);
        boolean zE = m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // zq.s
    public final int c() throws RemoteException {
        Parcel parcelW = w(18, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }
}
