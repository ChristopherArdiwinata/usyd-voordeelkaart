package at;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f9073a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9074f;

    protected a(IBinder iBinder, String str) {
        this.f9073a = iBinder;
        this.f9074f = str;
    }

    protected final void A(int i11, Parcel parcel) throws RemoteException {
        try {
            this.f9073a.transact(i11, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9073a;
    }

    protected final Parcel w() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f9074f);
        return parcelObtain;
    }
}
