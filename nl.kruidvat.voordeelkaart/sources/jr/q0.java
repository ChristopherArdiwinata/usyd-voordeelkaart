package jr;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends zq.a implements f {
    q0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // jr.f
    public final void K1(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(2, parcelA);
    }

    @Override // jr.f
    public final void L1(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(20, parcelA);
    }

    @Override // jr.f
    public final void N2(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(4, parcelA);
    }

    @Override // jr.f
    public final void Q(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(3, parcelA);
    }

    @Override // jr.f
    public final void V0(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(18, parcelA);
    }

    @Override // jr.f
    public final void i2(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(6, parcelA);
    }

    @Override // jr.f
    public final void j2(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(5, parcelA);
    }

    @Override // jr.f
    public final void o2(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(1, parcelA);
    }

    @Override // jr.f
    public final void s2(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(7, parcelA);
    }

    @Override // jr.f
    public final void w1(boolean z11) throws RemoteException {
        Parcel parcelA = A();
        int i11 = zq.m.f93570b;
        parcelA.writeInt(z11 ? 1 : 0);
        C(16, parcelA);
    }
}
