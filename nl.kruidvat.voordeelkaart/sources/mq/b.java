package mq;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import kq.a0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends vq.a implements IInterface {
    b(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
    }

    public final void t3(a0 a0Var) throws RemoteException {
        Parcel parcelW = w();
        vq.c.b(parcelW, a0Var);
        C(1, parcelW);
    }
}
