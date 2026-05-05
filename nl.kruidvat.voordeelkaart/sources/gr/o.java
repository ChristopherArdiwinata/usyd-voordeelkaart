package gr;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends a implements IInterface {
    o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.internal.IOwService");
    }

    public final void t3(tr.e eVar, Bundle bundle, q qVar) throws RemoteException {
        Parcel parcelW = w();
        d.c(parcelW, eVar);
        d.c(parcelW, bundle);
        d.d(parcelW, qVar);
        C(14, parcelW);
    }

    public final void u3(tr.j jVar, Bundle bundle, q qVar) throws RemoteException {
        Parcel parcelW = w();
        d.c(parcelW, jVar);
        d.c(parcelW, bundle);
        d.d(parcelW, qVar);
        C(19, parcelW);
    }
}
