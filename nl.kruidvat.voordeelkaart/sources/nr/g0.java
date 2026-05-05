package nr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        boolean zN = false;
        int iW = 0;
        String strG = null;
        String strG2 = null;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 2) {
                strG2 = SafeParcelReader.g(parcel, iU);
            } else if (iM == 3) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM == 4) {
                bArrB = SafeParcelReader.b(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                iW = SafeParcelReader.w(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new f0(strG, strG2, zN, bArrB, iW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new f0[i11];
    }
}
