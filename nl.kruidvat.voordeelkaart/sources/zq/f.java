package zq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends a implements h {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate");
    }

    @Override // zq.h
    public final boolean Z2(h hVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, hVar);
        Parcel parcelW = w(19, parcelA);
        boolean zE = m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // zq.h
    public final int c() throws RemoteException {
        Parcel parcelW = w(20, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }
}
