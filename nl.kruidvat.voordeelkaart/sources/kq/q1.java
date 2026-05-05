package kq;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q1 extends xq.n implements r1 {
    public q1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static r1 A(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof r1 ? (r1) iInterfaceQueryLocalInterface : new p1(iBinder);
    }

    @Override // xq.n
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            sq.b bVarG = g();
            parcel2.writeNoException();
            xq.o.d(parcel2, bVarG);
        } else {
            if (i11 != 2) {
                return false;
            }
            int iF = f();
            parcel2.writeNoException();
            parcel2.writeInt(iF);
        }
        return true;
    }
}
