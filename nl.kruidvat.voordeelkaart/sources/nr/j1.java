package nr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        byte[] bArrB = null;
        boolean zN = false;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM != 2) {
                SafeParcelReader.B(parcel, iU);
            } else {
                bArrB = SafeParcelReader.b(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new i1(zN, bArrB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new i1[i11];
    }
}
