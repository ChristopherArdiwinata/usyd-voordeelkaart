package hq;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iW = 0;
        boolean zN = false;
        long jY = -1;
        String strG = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 2) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 3) {
                jY = SafeParcelReader.y(parcel, iU);
            } else if (iM != 4) {
                SafeParcelReader.B(parcel, iU);
            } else {
                zN = SafeParcelReader.n(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new c(strG, iW, jY, zN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new c[i11];
    }
}
