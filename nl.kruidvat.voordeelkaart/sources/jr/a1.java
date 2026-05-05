package jr;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends zq.a implements d {
    a1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IMapViewDelegate");
    }

    @Override // jr.d
    public final void R0(y yVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, yVar);
        C(9, parcelA);
    }

    @Override // jr.d
    public final sq.b getView() throws RemoteException {
        Parcel parcelW = w(8, A());
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }

    @Override // jr.d
    public final void k() throws RemoteException {
        C(13, A());
    }

    @Override // jr.d
    public final void l() throws RemoteException {
        C(12, A());
    }

    @Override // jr.d
    public final void onDestroy() throws RemoteException {
        C(5, A());
    }

    @Override // jr.d
    public final void onLowMemory() throws RemoteException {
        C(6, A());
    }

    @Override // jr.d
    public final void onPause() throws RemoteException {
        C(4, A());
    }

    @Override // jr.d
    public final void onResume() throws RemoteException {
        C(3, A());
    }

    @Override // jr.d
    public final void v(Bundle bundle) throws RemoteException {
        Parcel parcelA = A();
        zq.m.c(parcelA, bundle);
        C(2, parcelA);
    }
}
