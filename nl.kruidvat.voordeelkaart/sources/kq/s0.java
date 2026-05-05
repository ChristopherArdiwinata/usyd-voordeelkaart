package kq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends xq.a implements u0 {
    s0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // kq.u0
    public final hq.i L2(com.google.android.gms.common.t tVar) throws RemoteException {
        Parcel parcelA = A();
        xq.o.c(parcelA, tVar);
        Parcel parcelW = w(6, parcelA);
        hq.i iVar = (hq.i) xq.o.b(parcelW, hq.i.CREATOR);
        parcelW.recycle();
        return iVar;
    }

    @Override // kq.u0
    public final hq.i e3(com.google.android.gms.common.t tVar) throws RemoteException {
        Parcel parcelA = A();
        xq.o.c(parcelA, tVar);
        Parcel parcelW = w(8, parcelA);
        hq.i iVar = (hq.i) xq.o.b(parcelW, hq.i.CREATOR);
        parcelW.recycle();
        return iVar;
    }

    @Override // kq.u0
    public final boolean i() throws RemoteException {
        Parcel parcelW = w(7, A());
        boolean zA = xq.o.a(parcelW);
        parcelW.recycle();
        return zA;
    }

    @Override // kq.u0
    public final boolean t0(com.google.android.gms.common.v vVar, sq.b bVar) throws RemoteException {
        Parcel parcelA = A();
        xq.o.c(parcelA, vVar);
        xq.o.d(parcelA, bVar);
        Parcel parcelW = w(5, parcelA);
        boolean zA = xq.o.a(parcelW);
        parcelW.recycle();
        return zA;
    }
}
