package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends xq.a implements IInterface {
    o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final sq.b C(sq.b bVar, String str, int i11, sq.b bVar2) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(i11);
        xq.o.d(parcelA, bVar2);
        Parcel parcelW = w(2, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }

    public final sq.b t3(sq.b bVar, String str, int i11, sq.b bVar2) throws RemoteException {
        Parcel parcelA = A();
        xq.o.d(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(i11);
        xq.o.d(parcelA, bVar2);
        Parcel parcelW = w(3, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }
}
