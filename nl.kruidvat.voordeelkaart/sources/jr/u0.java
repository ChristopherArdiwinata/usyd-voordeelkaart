package jr;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends zq.a implements v0 {
    u0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // jr.v0
    public final void M(sq.b bVar) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        C(11, parcelA);
    }

    @Override // jr.v0
    public final void Q0(sq.b bVar, int i11) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        parcelA.writeInt(i11);
        C(10, parcelA);
    }

    @Override // jr.v0
    public final void Y0(sq.b bVar, int i11) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        parcelA.writeInt(20000000);
        C(6, parcelA);
    }

    @Override // jr.v0
    public final d Y2(sq.b bVar, GoogleMapOptions googleMapOptions) throws RemoteException {
        d a1Var;
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        zq.m.c(parcelA, googleMapOptions);
        Parcel parcelW = w(3, parcelA);
        IBinder strongBinder = parcelW.readStrongBinder();
        if (strongBinder == null) {
            a1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            a1Var = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new a1(strongBinder);
        }
        parcelW.recycle();
        return a1Var;
    }

    @Override // jr.v0
    public final a f() throws RemoteException {
        a f0Var;
        Parcel parcelW = w(4, A());
        IBinder strongBinder = parcelW.readStrongBinder();
        if (strongBinder == null) {
            f0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            f0Var = iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new f0(strongBinder);
        }
        parcelW.recycle();
        return f0Var;
    }

    @Override // jr.v0
    public final int g() throws RemoteException {
        Parcel parcelW = w(9, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }

    @Override // jr.v0
    public final zq.p j() throws RemoteException {
        Parcel parcelW = w(5, A());
        zq.p pVarA = zq.o.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return pVarA;
    }

    @Override // jr.v0
    public final void q3(sq.b bVar, String str) throws RemoteException {
        Parcel parcelA = A();
        zq.m.d(parcelA, bVar);
        parcelA.writeString(str);
        C(12, parcelA);
    }
}
