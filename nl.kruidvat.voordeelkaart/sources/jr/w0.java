package jr;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends zq.a implements b {
    w0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // jr.b
    public final void A0(a0 a0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, a0Var);
        C(30, parcelA);
    }

    @Override // jr.b
    public final void A1(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(41, parcelA);
    }

    @Override // jr.b
    public final void F1(e0 e0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, e0Var);
        C(37, parcelA);
    }

    @Override // jr.b
    public final f F2() throws RemoteException {
        f q0Var;
        Parcel parcelW = w(25, A());
        IBinder strongBinder = parcelW.readStrongBinder();
        if (strongBinder == null) {
            q0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
            q0Var = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new q0(strongBinder);
        }
        parcelW.recycle();
        return q0Var;
    }

    @Override // jr.b
    public final void G1(i iVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, iVar);
        C(45, parcelA);
    }

    @Override // jr.b
    public final boolean H1(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        Parcel parcelW = w(20, parcelA);
        boolean zE = zq.m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // jr.b
    public final void I1(h0 h0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, h0Var);
        C(107, parcelA);
    }

    @Override // jr.b
    public final void I2(u uVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, uVar);
        C(42, parcelA);
    }

    @Override // jr.b
    public final void J(e1 e1Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, e1Var);
        C(98, parcelA);
    }

    @Override // jr.b
    public final void J0(int i11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeInt(i11);
        C(16, parcelA);
    }

    @Override // jr.b
    public final void K2(w wVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, wVar);
        C(29, parcelA);
    }

    @Override // jr.b
    public final boolean O2(kr.g gVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.c(parcelA, gVar);
        Parcel parcelW = w(91, parcelA);
        boolean zE = zq.m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // jr.b
    public final void S(LatLngBounds latLngBounds) throws RemoteException {
        Parcel parcelA = A();
        zq.m.c(parcelA, latLngBounds);
        C(95, parcelA);
    }

    @Override // jr.b
    public final void S0(s sVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, sVar);
        C(28, parcelA);
    }

    @Override // jr.b
    public final void U0(k1 k1Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, k1Var);
        C(89, parcelA);
    }

    @Override // jr.b
    public final void U1(int i11, int i12, int i13, int i14) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeInt(i11);
        parcelA.writeInt(i12);
        parcelA.writeInt(i13);
        parcelA.writeInt(i14);
        C(39, parcelA);
    }

    @Override // jr.b
    public final void V(sq.b bVar, int i11, t0 t0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        parcelA.writeInt(i11);
        zq.m.d(parcelA, t0Var);
        C(7, parcelA);
    }

    @Override // jr.b
    public final void V1(k kVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, kVar);
        C(32, parcelA);
    }

    @Override // jr.b
    public final void Z1(l0 l0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, l0Var);
        C(85, parcelA);
    }

    @Override // jr.b
    public final void a3(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(22, parcelA);
    }

    @Override // jr.b
    public final void b2(c cVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, cVar);
        C(24, parcelA);
    }

    @Override // jr.b
    public final void c2(g1 g1Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, g1Var);
        C(97, parcelA);
    }

    @Override // jr.b
    public final void clear() throws RemoteException {
        C(14, A());
    }

    @Override // jr.b
    public final void d3(m1 m1Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, m1Var);
        C(83, parcelA);
    }

    @Override // jr.b
    public final void f2(y0 y0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, y0Var);
        C(33, parcelA);
    }

    @Override // jr.b
    public final zq.e i0(kr.i iVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.c(parcelA, iVar);
        Parcel parcelW = w(11, parcelA);
        zq.e eVarA = zq.d.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return eVarA;
    }

    @Override // jr.b
    public final void j0(c1 c1Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, c1Var);
        C(99, parcelA);
    }

    @Override // jr.b
    public final void j3(m mVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, mVar);
        C(86, parcelA);
    }

    @Override // jr.b
    public final void m0(sq.b bVar, t0 t0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        zq.m.d(parcelA, t0Var);
        C(6, parcelA);
    }

    @Override // jr.b
    public final CameraPosition o0() throws RemoteException {
        Parcel parcelW = w(1, A());
        CameraPosition cameraPosition = (CameraPosition) zq.m.a(parcelW, CameraPosition.CREATOR);
        parcelW.recycle();
        return cameraPosition;
    }

    @Override // jr.b
    public final void p2(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(18, parcelA);
    }

    @Override // jr.b
    public final void q2(float f11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        C(92, parcelA);
    }

    @Override // jr.b
    public final void r2(i1 i1Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, i1Var);
        C(96, parcelA);
    }

    @Override // jr.b
    public final void r3(sq.b bVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        C(4, parcelA);
    }

    @Override // jr.b
    public final e s() throws RemoteException {
        e o0Var;
        Parcel parcelW = w(26, A());
        IBinder strongBinder = parcelW.readStrongBinder();
        if (strongBinder == null) {
            o0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
            o0Var = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new o0(strongBinder);
        }
        parcelW.recycle();
        return o0Var;
    }

    @Override // jr.b
    public final void t() throws RemoteException {
        C(8, A());
    }

    @Override // jr.b
    public final void u1(String str) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        C(61, parcelA);
    }

    @Override // jr.b
    public final void u2(j0 j0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, j0Var);
        C(80, parcelA);
    }

    @Override // jr.b
    public final void w0(c0 c0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, c0Var);
        C(31, parcelA);
    }

    @Override // jr.b
    public final void x1(o oVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, oVar);
        C(84, parcelA);
    }

    @Override // jr.b
    public final void y2(n0 n0Var) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, n0Var);
        C(87, parcelA);
    }

    @Override // jr.b
    public final void z0(float f11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        C(93, parcelA);
    }
}
