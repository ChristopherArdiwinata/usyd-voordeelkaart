package kq;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iW = -1;
        int iW2 = 0;
        int iW3 = 0;
        int iW4 = 0;
        int iW5 = 0;
        String strG = null;
        String strG2 = null;
        long jY = 0;
        long jY2 = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    iW2 = SafeParcelReader.w(parcel, iU);
                    break;
                case 2:
                    iW3 = SafeParcelReader.w(parcel, iU);
                    break;
                case 3:
                    iW4 = SafeParcelReader.w(parcel, iU);
                    break;
                case 4:
                    jY = SafeParcelReader.y(parcel, iU);
                    break;
                case 5:
                    jY2 = SafeParcelReader.y(parcel, iU);
                    break;
                case 6:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 7:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 8:
                    iW5 = SafeParcelReader.w(parcel, iU);
                    break;
                case 9:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new o(iW2, iW3, iW4, jY, jY2, strG, strG2, iW5, iW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new o[i11];
    }
}
