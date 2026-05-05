package zq;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends a implements p {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // zq.p
    public final sq.b e0(Bitmap bitmap) throws RemoteException {
        Parcel parcelA = A();
        m.c(parcelA, bitmap);
        Parcel parcelW = w(6, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }
}
