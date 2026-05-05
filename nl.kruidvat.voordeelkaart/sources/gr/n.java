package gr;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String[] strArrH = null;
        int[] iArrD = null;
        RemoteViews remoteViews = null;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                strArrH = SafeParcelReader.h(parcel, iU);
            } else if (iM == 2) {
                iArrD = SafeParcelReader.d(parcel, iU);
            } else if (iM == 3) {
                remoteViews = (RemoteViews) SafeParcelReader.f(parcel, iU, RemoteViews.CREATOR);
            } else if (iM != 4) {
                SafeParcelReader.B(parcel, iU);
            } else {
                bArrB = SafeParcelReader.b(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new m(strArrH, iArrD, remoteViews, bArrB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new m[i11];
    }
}
