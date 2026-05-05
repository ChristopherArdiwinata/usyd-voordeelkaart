package kq;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s1 extends xq.n implements l {
    public s1() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // xq.n
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            int i13 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) xq.o.b(parcel, Bundle.CREATOR);
            xq.o.e(parcel);
            I0(i13, strongBinder, bundle);
        } else if (i11 == 2) {
            int i14 = parcel.readInt();
            Bundle bundle2 = (Bundle) xq.o.b(parcel, Bundle.CREATOR);
            xq.o.e(parcel);
            d2(i14, bundle2);
        } else {
            if (i11 != 3) {
                return false;
            }
            int i15 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            e1 e1Var = (e1) xq.o.b(parcel, e1.CREATOR);
            xq.o.e(parcel);
            p0(i15, strongBinder2, e1Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
