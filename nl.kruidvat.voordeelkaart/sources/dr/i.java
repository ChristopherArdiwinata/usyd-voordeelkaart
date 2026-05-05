package dr;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import nr.s0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends a implements IInterface {
    i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.pay.internal.IThirdPartyPayService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C(s0 s0Var, h hVar) throws RemoteException {
        Parcel parcelW = w();
        e.c(parcelW, s0Var);
        parcelW.writeStrongBinder(hVar);
        A(3, parcelW);
    }
}
