package yq;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e1 extends a implements f1 {
    e1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // yq.f1
    public final Location D() throws RemoteException {
        Parcel parcelA = A(7, w());
        Location location = (Location) m.a(parcelA, Location.CREATOR);
        parcelA.recycle();
        return location;
    }

    @Override // yq.f1
    public final void E(f0 f0Var, jq.f fVar) throws RemoteException {
        Parcel parcelW = w();
        m.b(parcelW, f0Var);
        m.c(parcelW, fVar);
        C(89, parcelW);
    }

    @Override // yq.f1
    public final void X0(hr.d dVar, f0 f0Var) throws RemoteException {
        Parcel parcelW = w();
        m.b(parcelW, dVar);
        m.b(parcelW, f0Var);
        C(90, parcelW);
    }

    @Override // yq.f1
    public final void g0(j0 j0Var) throws RemoteException {
        Parcel parcelW = w();
        m.b(parcelW, j0Var);
        C(59, parcelW);
    }

    @Override // yq.f1
    public final void j1(f0 f0Var, LocationRequest locationRequest, jq.f fVar) throws RemoteException {
        Parcel parcelW = w();
        m.b(parcelW, f0Var);
        m.b(parcelW, locationRequest);
        m.c(parcelW, fVar);
        C(88, parcelW);
    }

    @Override // yq.f1
    public final void l3(hr.d dVar, h1 h1Var) throws RemoteException {
        Parcel parcelW = w();
        m.b(parcelW, dVar);
        m.c(parcelW, h1Var);
        C(82, parcelW);
    }

    @Override // yq.f1
    public final void z1(hr.g gVar, c cVar, String str) throws RemoteException {
        Parcel parcelW = w();
        m.b(parcelW, gVar);
        m.c(parcelW, cVar);
        parcelW.writeString(null);
        C(63, parcelW);
    }
}
