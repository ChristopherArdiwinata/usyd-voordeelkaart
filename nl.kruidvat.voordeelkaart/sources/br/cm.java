package br;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class cm extends a implements IInterface {
    cm(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final void f() throws RemoteException {
        C(1, w());
    }

    public final List t3(sq.b bVar, lm lmVar) throws RemoteException {
        Parcel parcelW = w();
        p0.b(parcelW, bVar);
        p0.a(parcelW, lmVar);
        Parcel parcelA = A(3, parcelW);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(sl.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void u3() throws RemoteException {
        C(2, w());
    }
}
