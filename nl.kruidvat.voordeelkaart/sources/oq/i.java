package oq;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends vq.a implements IInterface {
    i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void t3(h hVar, a aVar) throws RemoteException {
        Parcel parcelW = w();
        vq.c.c(parcelW, hVar);
        vq.c.b(parcelW, aVar);
        A(1, parcelW);
    }

    public final void u3(h hVar, a aVar, k kVar) throws RemoteException {
        Parcel parcelW = w();
        vq.c.c(parcelW, hVar);
        vq.c.b(parcelW, aVar);
        vq.c.c(parcelW, kVar);
        A(2, parcelW);
    }

    public final void v3(jq.f fVar, k kVar) throws RemoteException {
        Parcel parcelW = w();
        vq.c.c(parcelW, fVar);
        vq.c.c(parcelW, kVar);
        A(6, parcelW);
    }
}
