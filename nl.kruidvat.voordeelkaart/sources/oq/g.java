package oq;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends vq.b implements h {
    public g() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // vq.b
    protected final boolean t3(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            Status status = (Status) vq.c.a(parcel, Status.CREATOR);
            nq.b bVar = (nq.b) vq.c.a(parcel, nq.b.CREATOR);
            vq.c.d(parcel);
            t1(status, bVar);
        } else if (i11 == 2) {
            Status status2 = (Status) vq.c.a(parcel, Status.CREATOR);
            nq.g gVar = (nq.g) vq.c.a(parcel, nq.g.CREATOR);
            vq.c.d(parcel);
            E2(status2, gVar);
        } else if (i11 == 3) {
            Status status3 = (Status) vq.c.a(parcel, Status.CREATOR);
            nq.e eVar = (nq.e) vq.c.a(parcel, nq.e.CREATOR);
            vq.c.d(parcel);
            q1(status3, eVar);
        } else {
            if (i11 != 4) {
                return false;
            }
            Status status4 = (Status) vq.c.a(parcel, Status.CREATOR);
            vq.c.d(parcel);
            f0(status4);
        }
        return true;
    }
}
