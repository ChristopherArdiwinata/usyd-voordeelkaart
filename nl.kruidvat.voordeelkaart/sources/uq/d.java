package uq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // uq.f
    public final boolean N(boolean z11) throws RemoteException {
        Parcel parcelW = w();
        int i11 = c.f76466a;
        parcelW.writeInt(1);
        Parcel parcelA = A(2, parcelW);
        boolean zA = c.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // uq.f
    public final String e() throws RemoteException {
        Parcel parcelA = A(1, w());
        String string = parcelA.readString();
        parcelA.recycle();
        return string;
    }
}
