package zq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a implements e {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // zq.e
    public final void B1(String str) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        C(5, parcelA);
    }

    @Override // zq.e
    public final boolean B2(e eVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, eVar);
        Parcel parcelW = w(16, parcelA);
        boolean zE = m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // zq.e
    public final void C2(String str) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        C(7, parcelA);
    }

    @Override // zq.e
    public final void L(float f11, float f12) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        parcelA.writeFloat(f12);
        C(24, parcelA);
    }

    @Override // zq.e
    public final void M2(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(9, parcelA);
    }

    @Override // zq.e
    public final void O(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(14, parcelA);
    }

    @Override // zq.e
    public final void P(float f11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        C(27, parcelA);
    }

    @Override // zq.e
    public final void X(LatLng latLng) throws RemoteException {
        Parcel parcelA = A();
        m.c(parcelA, latLng);
        C(3, parcelA);
    }

    @Override // zq.e
    public final void c3(float f11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        C(25, parcelA);
    }

    @Override // zq.e
    public final void g1(float f11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        C(22, parcelA);
    }

    @Override // zq.e
    public final int i() throws RemoteException {
        Parcel parcelW = w(17, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }

    @Override // zq.e
    public final LatLng j() throws RemoteException {
        Parcel parcelW = w(4, A());
        LatLng latLng = (LatLng) m.a(parcelW, LatLng.CREATOR);
        parcelW.recycle();
        return latLng;
    }

    @Override // zq.e
    public final void k2(sq.b bVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, bVar);
        C(18, parcelA);
    }

    @Override // zq.e
    public final String m() throws RemoteException {
        Parcel parcelW = w(8, A());
        String string = parcelW.readString();
        parcelW.recycle();
        return string;
    }

    @Override // zq.e
    public final void n1(sq.b bVar) throws RemoteException {
        Parcel parcelA = A();
        m.d(parcelA, bVar);
        C(29, parcelA);
    }

    @Override // zq.e
    public final void o() throws RemoteException {
        C(11, A());
    }

    @Override // zq.e
    public final String r() throws RemoteException {
        Parcel parcelW = w(6, A());
        String string = parcelW.readString();
        parcelW.recycle();
        return string;
    }

    @Override // zq.e
    public final void s0(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(20, parcelA);
    }

    @Override // zq.e
    public final boolean u() throws RemoteException {
        Parcel parcelW = w(13, A());
        boolean zE = m.e(parcelW);
        parcelW.recycle();
        return zE;
    }

    @Override // zq.e
    public final void x2(float f11, float f12) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        parcelA.writeFloat(f12);
        C(19, parcelA);
    }

    @Override // zq.e
    public final void y() throws RemoteException {
        C(1, A());
    }
}
