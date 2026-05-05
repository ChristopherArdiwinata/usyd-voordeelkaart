package hr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import yq.e0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        e0 e0Var = null;
        int iW = 0;
        boolean zN = false;
        long jY = Long.MAX_VALUE;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                jY = SafeParcelReader.y(parcel, iU);
            } else if (iM == 2) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 3) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                e0Var = (e0) SafeParcelReader.f(parcel, iU, e0.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new d(jY, iW, zN, e0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new d[i11];
    }
}
