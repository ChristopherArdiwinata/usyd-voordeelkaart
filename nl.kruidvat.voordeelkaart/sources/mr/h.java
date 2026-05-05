package mr;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.n0;
import com.google.android.gms.internal.measurement.p0;
import com.google.android.gms.measurement.internal.yc;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends n0 implements j {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // mr.j
    public final void R2(yc ycVar) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, ycVar);
        t3(2, parcelA);
    }
}
