package qr;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends vq.a implements IInterface {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void t3(j jVar, f fVar) throws RemoteException {
        Parcel parcelW = w();
        vq.c.b(parcelW, jVar);
        vq.c.c(parcelW, fVar);
        A(12, parcelW);
    }
}
