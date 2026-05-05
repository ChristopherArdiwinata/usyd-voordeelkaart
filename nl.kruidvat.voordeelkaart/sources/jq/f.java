package jq;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface f extends IInterface {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static abstract class a extends vq.b implements f {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // vq.b
        protected final boolean t3(int i11, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1) {
                return false;
            }
            Status status = (Status) vq.c.a(parcel, Status.CREATOR);
            vq.c.d(parcel);
            a2(status);
            return true;
        }
    }

    void a2(@NonNull Status status) throws RemoteException;
}
