package ur;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.wallet.button.ButtonOptions;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends gr.a implements IInterface {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.button.IPayButtonCreator");
    }

    public final sq.b t3(sq.b bVar, ButtonOptions buttonOptions) throws RemoteException {
        Parcel parcelW = w();
        gr.d.d(parcelW, bVar);
        gr.d.c(parcelW, buttonOptions);
        Parcel parcelA = A(1, parcelW);
        sq.b bVarA = b.a.A(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }
}
