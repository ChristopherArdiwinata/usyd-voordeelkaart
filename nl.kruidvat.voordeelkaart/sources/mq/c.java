package mq;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import kq.u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends vq.a implements IInterface {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void t3(u uVar) throws RemoteException {
        Parcel parcelW = w();
        vq.c.b(parcelW, uVar);
        C(1, parcelW);
    }
}
