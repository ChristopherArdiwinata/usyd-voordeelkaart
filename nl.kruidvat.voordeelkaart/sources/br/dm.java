package br;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class dm extends a implements fm {
    dm(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // br.fm
    public final cm R1(sq.b bVar, ul ulVar) throws RemoteException {
        cm cmVar;
        Parcel parcelW = w();
        p0.b(parcelW, bVar);
        p0.a(parcelW, ulVar);
        Parcel parcelA = A(1, parcelW);
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            cmVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            cmVar = iInterfaceQueryLocalInterface instanceof cm ? (cm) iInterfaceQueryLocalInterface : new cm(strongBinder);
        }
        parcelA.recycle();
        return cmVar;
    }
}
