package nr;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        d dVar = null;
        String strG = null;
        String strG2 = null;
        d dVar2 = null;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                dVar = (d) SafeParcelReader.f(parcel, iU, d.CREATOR);
            } else if (iM == 2) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 3) {
                strG2 = SafeParcelReader.g(parcel, iU);
            } else if (iM == 4) {
                dVar2 = (d) SafeParcelReader.f(parcel, iU, d.CREATOR);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, iU, PendingIntent.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new k1(dVar, strG, strG2, dVar2, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new k1[i11];
    }
}
