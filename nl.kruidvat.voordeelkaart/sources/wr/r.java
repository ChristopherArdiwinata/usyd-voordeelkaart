package wr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        f fVar = null;
        g gVar = null;
        g gVar2 = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 2) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 3) {
                strG2 = SafeParcelReader.g(parcel, iU);
            } else if (iM == 4) {
                fVar = (f) SafeParcelReader.f(parcel, iU, f.CREATOR);
            } else if (iM == 5) {
                gVar = (g) SafeParcelReader.f(parcel, iU, g.CREATOR);
            } else if (iM != 6) {
                SafeParcelReader.B(parcel, iU);
            } else {
                gVar2 = (g) SafeParcelReader.f(parcel, iU, g.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new h(strG, strG2, fVar, gVar, gVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new h[i11];
    }
}
