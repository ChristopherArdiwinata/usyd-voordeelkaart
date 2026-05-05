package yq;

import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface f1 extends IInterface {
    @Deprecated
    Location D() throws RemoteException;

    void E(f0 f0Var, jq.f fVar) throws RemoteException;

    void X0(hr.d dVar, f0 f0Var) throws RemoteException;

    @Deprecated
    void g0(j0 j0Var) throws RemoteException;

    void j1(f0 f0Var, LocationRequest locationRequest, jq.f fVar) throws RemoteException;

    @Deprecated
    void l3(hr.d dVar, h1 h1Var) throws RemoteException;

    void z1(hr.g gVar, c cVar, String str) throws RemoteException;
}
