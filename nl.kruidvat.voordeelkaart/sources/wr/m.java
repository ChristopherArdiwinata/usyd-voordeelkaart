package wr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iW = -1;
        long jY = 0;
        String strG = null;
        String strG2 = null;
        double dQ = 0.0d;
        int iW2 = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 2:
                    iW2 = SafeParcelReader.w(parcel, iU);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    dQ = SafeParcelReader.q(parcel, iU);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 6:
                    jY = SafeParcelReader.y(parcel, iU);
                    break;
                case 7:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new d(iW2, strG, dQ, strG2, jY, iW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new d[i11];
    }
}
