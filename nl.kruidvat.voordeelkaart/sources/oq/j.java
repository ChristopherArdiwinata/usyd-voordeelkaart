package oq;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends vq.b implements k {
    public j() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // vq.b
    protected final boolean t3(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 != 1) {
            return false;
        }
        nq.h hVar = (nq.h) vq.c.a(parcel, nq.h.CREATOR);
        vq.c.d(parcel);
        K0(hVar);
        return true;
    }
}
