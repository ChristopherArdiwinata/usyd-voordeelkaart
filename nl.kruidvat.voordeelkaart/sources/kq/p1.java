package kq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p1 extends xq.a implements r1 {
    p1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // kq.r1
    public final int f() throws RemoteException {
        Parcel parcelW = w(2, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }

    @Override // kq.r1
    public final sq.b g() throws RemoteException {
        Parcel parcelW = w(1, A());
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }
}
