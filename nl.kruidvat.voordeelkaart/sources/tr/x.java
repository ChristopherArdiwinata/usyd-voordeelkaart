package tr;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        b bVar = null;
        UserAddress userAddress = null;
        k kVar = null;
        String strG2 = null;
        Bundle bundleA = null;
        String strG3 = null;
        Bundle bundleA2 = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 2:
                    bVar = (b) SafeParcelReader.f(parcel, iU, b.CREATOR);
                    break;
                case 3:
                    userAddress = (UserAddress) SafeParcelReader.f(parcel, iU, UserAddress.CREATOR);
                    break;
                case 4:
                    kVar = (k) SafeParcelReader.f(parcel, iU, k.CREATOR);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 6:
                    bundleA = SafeParcelReader.a(parcel, iU);
                    break;
                case 7:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 8:
                    bundleA2 = SafeParcelReader.a(parcel, iU);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new i(strG, bVar, userAddress, kVar, strG2, bundleA, strG3, bundleA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new i[i11];
    }
}
