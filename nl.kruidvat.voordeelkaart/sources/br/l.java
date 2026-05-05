package br;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends a implements n {
    l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // br.n
    public final k s1(sq.b bVar, i iVar) throws RemoteException {
        k kVar;
        Parcel parcelW = w();
        p0.b(parcelW, bVar);
        p0.a(parcelW, iVar);
        Parcel parcelA = A(1, parcelW);
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            kVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            kVar = iInterfaceQueryLocalInterface instanceof k ? (k) iInterfaceQueryLocalInterface : new k(strongBinder);
        }
        parcelA.recycle();
        return kVar;
    }
}
