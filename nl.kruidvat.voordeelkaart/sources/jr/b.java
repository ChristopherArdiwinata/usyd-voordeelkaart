package jr;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface b extends IInterface {
    void A0(a0 a0Var) throws RemoteException;

    void A1(boolean z11) throws RemoteException;

    void F1(e0 e0Var) throws RemoteException;

    @NonNull
    f F2() throws RemoteException;

    void G1(i iVar) throws RemoteException;

    boolean H1(boolean z11) throws RemoteException;

    void I1(h0 h0Var) throws RemoteException;

    void I2(u uVar) throws RemoteException;

    void J(e1 e1Var) throws RemoteException;

    void J0(int i11) throws RemoteException;

    void K2(w wVar) throws RemoteException;

    boolean O2(kr.g gVar) throws RemoteException;

    void S(LatLngBounds latLngBounds) throws RemoteException;

    void S0(s sVar) throws RemoteException;

    void U0(k1 k1Var) throws RemoteException;

    void U1(int i11, int i12, int i13, int i14) throws RemoteException;

    void V(sq.b bVar, int i11, t0 t0Var) throws RemoteException;

    void V1(k kVar) throws RemoteException;

    void Z1(l0 l0Var) throws RemoteException;

    void a3(boolean z11) throws RemoteException;

    void b2(c cVar) throws RemoteException;

    void c2(g1 g1Var) throws RemoteException;

    void clear() throws RemoteException;

    void d3(m1 m1Var) throws RemoteException;

    void f2(y0 y0Var) throws RemoteException;

    zq.e i0(kr.i iVar) throws RemoteException;

    void j0(c1 c1Var) throws RemoteException;

    void j3(m mVar) throws RemoteException;

    void m0(sq.b bVar, t0 t0Var) throws RemoteException;

    @NonNull
    CameraPosition o0() throws RemoteException;

    void p2(boolean z11) throws RemoteException;

    void q2(float f11) throws RemoteException;

    void r2(i1 i1Var) throws RemoteException;

    void r3(@NonNull sq.b bVar) throws RemoteException;

    @NonNull
    e s() throws RemoteException;

    void t() throws RemoteException;

    void u1(String str) throws RemoteException;

    void u2(j0 j0Var) throws RemoteException;

    void w0(c0 c0Var) throws RemoteException;

    void x1(o oVar) throws RemoteException;

    void y2(n0 n0Var) throws RemoteException;

    void z0(float f11) throws RemoteException;
}
