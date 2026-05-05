package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends xq.a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final sq.b C(sq.b bVar, String str, int i11) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(i11);
        Parcel parcelW = w(2, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }

    public final int c() throws RemoteException {
        Parcel parcelW = w(6, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }

    public final int t3(sq.b bVar, String str, boolean z11) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(z11 ? 1 : 0);
        Parcel parcelW = w(3, parcelA);
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }

    public final sq.b u3(sq.b bVar, String str, int i11) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(i11);
        Parcel parcelW = w(4, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }

    public final int v3(sq.b bVar, String str, boolean z11) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(z11 ? 1 : 0);
        Parcel parcelW = w(5, parcelA);
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }

    public final sq.b w3(sq.b bVar, String str, boolean z11, long j11) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(z11 ? 1 : 0);
        parcelA.writeLong(j11);
        Parcel parcelW = w(7, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }

    public final sq.b x3(sq.b bVar, String str, int i11, sq.b bVar2) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(i11);
        xq.o.d(parcelA, bVar2);
        Parcel parcelW = w(8, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }
}
