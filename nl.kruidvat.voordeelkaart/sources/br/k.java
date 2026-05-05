package br;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends a implements IInterface {
    k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void t3() throws RemoteException {
        C(3, w());
    }

    public final zh[] u3(sq.b bVar, o oVar) throws RemoteException {
        Parcel parcelW = w();
        p0.b(parcelW, bVar);
        p0.a(parcelW, oVar);
        Parcel parcelA = A(1, parcelW);
        zh[] zhVarArr = (zh[]) parcelA.createTypedArray(zh.CREATOR);
        parcelA.recycle();
        return zhVarArr;
    }

    public final zh[] v3(sq.b bVar, o oVar) throws RemoteException {
        Parcel parcelW = w();
        p0.b(parcelW, bVar);
        p0.a(parcelW, oVar);
        Parcel parcelA = A(2, parcelW);
        zh[] zhVarArr = (zh[]) parcelA.createTypedArray(zh.CREATOR);
        parcelA.recycle();
        return zhVarArr;
    }
}
