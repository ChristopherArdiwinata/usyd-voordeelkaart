package kq;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iW = 0;
        boolean zN = false;
        boolean zN2 = false;
        int iW2 = 0;
        int iW3 = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 2) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM == 3) {
                zN2 = SafeParcelReader.n(parcel, iU);
            } else if (iM == 4) {
                iW2 = SafeParcelReader.w(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                iW3 = SafeParcelReader.w(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new s(iW, zN, zN2, iW2, iW3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new s[i11];
    }
}
