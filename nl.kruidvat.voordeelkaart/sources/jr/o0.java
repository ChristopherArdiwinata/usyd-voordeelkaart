package jr;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends zq.a implements e {
    o0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IProjectionDelegate");
    }

    @Override // jr.e
    public final kr.m v0() throws RemoteException {
        Parcel parcelW = w(3, A());
        kr.m mVar = (kr.m) zq.m.a(parcelW, kr.m.CREATOR);
        parcelW.recycle();
        return mVar;
    }
}
