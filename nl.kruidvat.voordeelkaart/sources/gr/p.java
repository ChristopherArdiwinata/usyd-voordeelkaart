package gr;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.FullWallet;
import com.google.android.gms.wallet.MaskedWallet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends c implements q {
    public p() {
        super("com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
    }

    @Override // gr.c
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        switch (i11) {
            case 1:
                int i13 = parcel.readInt();
                MaskedWallet maskedWallet = (MaskedWallet) d.a(parcel, MaskedWallet.CREATOR);
                Bundle bundle = (Bundle) d.a(parcel, Bundle.CREATOR);
                d.b(parcel);
                x0(i13, maskedWallet, bundle);
                return true;
            case 2:
                int i14 = parcel.readInt();
                FullWallet fullWallet = (FullWallet) d.a(parcel, FullWallet.CREATOR);
                Bundle bundle2 = (Bundle) d.a(parcel, Bundle.CREATOR);
                d.b(parcel);
                h3(i14, fullWallet, bundle2);
                return true;
            case 3:
                int i15 = parcel.readInt();
                boolean zE = d.e(parcel);
                Bundle bundle3 = (Bundle) d.a(parcel, Bundle.CREATOR);
                d.b(parcel);
                Y(i15, zE, bundle3);
                return true;
            case 4:
                int i16 = parcel.readInt();
                Bundle bundle4 = (Bundle) d.a(parcel, Bundle.CREATOR);
                d.b(parcel);
                a1(i16, bundle4);
                return true;
            case 5:
            default:
                return false;
            case 6:
                parcel.readInt();
                d.e(parcel);
                d.b(parcel);
                return true;
            case 7:
                d.b(parcel);
                return true;
            case 8:
                d.b(parcel);
                return true;
            case 9:
                Status status = (Status) d.a(parcel, Status.CREATOR);
                boolean zE2 = d.e(parcel);
                Bundle bundle5 = (Bundle) d.a(parcel, Bundle.CREATOR);
                d.b(parcel);
                O1(status, zE2, bundle5);
                return true;
            case 10:
                d.b(parcel);
                return true;
            case 11:
                d.b(parcel);
                return true;
            case 12:
                d.b(parcel);
                return true;
            case 13:
                d.b(parcel);
                return true;
            case 14:
                Status status2 = (Status) d.a(parcel, Status.CREATOR);
                tr.i iVar = (tr.i) d.a(parcel, tr.i.CREATOR);
                Bundle bundle6 = (Bundle) d.a(parcel, Bundle.CREATOR);
                d.b(parcel);
                W2(status2, iVar, bundle6);
                return true;
            case 15:
                d.b(parcel);
                return true;
            case 16:
                d.b(parcel);
                return true;
            case 17:
                d.b(parcel);
                return true;
            case 18:
                parcel.readInt();
                d.b(parcel);
                return true;
            case 19:
                Status status3 = (Status) d.a(parcel, Status.CREATOR);
                tr.h hVar = (tr.h) d.a(parcel, tr.h.CREATOR);
                Bundle bundle7 = (Bundle) d.a(parcel, Bundle.CREATOR);
                d.b(parcel);
                h2(status3, hVar, bundle7);
                return true;
            case 20:
                d.b(parcel);
                return true;
        }
    }
}
