package at;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends a implements w {
    u(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // at.w
    public final void b3(Bundle bundle, y yVar) throws RemoteException {
        Parcel parcelW = w();
        q.c(parcelW, bundle);
        parcelW.writeStrongBinder(yVar);
        A(2, parcelW);
    }
}
