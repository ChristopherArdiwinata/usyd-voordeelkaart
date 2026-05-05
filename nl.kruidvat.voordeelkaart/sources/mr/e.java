package mr;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.n0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends n0 implements g {
    e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // mr.g
    public final void i1(List list) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeTypedList(list);
        t3(2, parcelA);
    }
}
