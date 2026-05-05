package qr;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends vq.b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // vq.b
    protected final boolean t3(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        switch (i11) {
            case 3:
                vq.c.d(parcel);
                break;
            case 4:
                vq.c.d(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                vq.c.d(parcel);
                break;
            case 7:
                vq.c.d(parcel);
                break;
            case 8:
                l lVar = (l) vq.c.a(parcel, l.CREATOR);
                vq.c.d(parcel);
                Z0(lVar);
                break;
            case 9:
                vq.c.d(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
