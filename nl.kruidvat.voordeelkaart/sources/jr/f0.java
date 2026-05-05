package jr;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends zq.a implements a {
    f0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // jr.a
    public final sq.b W0(CameraPosition cameraPosition) throws RemoteException {
        Parcel parcelA = A();
        zq.m.c(parcelA, cameraPosition);
        Parcel parcelW = w(7, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }

    @Override // jr.a
    public final sq.b k1(float f11, float f12) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeFloat(f11);
        parcelA.writeFloat(f12);
        Parcel parcelW = w(3, parcelA);
        sq.b bVarA = b.a.A(parcelW.readStrongBinder());
        parcelW.recycle();
        return bVarA;
    }
}
