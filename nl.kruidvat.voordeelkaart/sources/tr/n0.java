package tr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        UserAddress userAddress = null;
        int iW = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 2) {
                strG2 = SafeParcelReader.g(parcel, iU);
            } else if (iM == 3) {
                strG3 = SafeParcelReader.g(parcel, iU);
            } else if (iM == 4) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                userAddress = (UserAddress) SafeParcelReader.f(parcel, iU, UserAddress.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new b(strG, strG2, strG3, iW, userAddress);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new b[i11];
    }
}
