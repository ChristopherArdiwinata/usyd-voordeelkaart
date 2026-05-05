package nr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        x1 x1Var = null;
        a1 a1Var = null;
        u0 u0Var = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                x1Var = (x1) SafeParcelReader.f(parcel, iU, x1.CREATOR);
            } else if (iM == 2) {
                a1Var = (a1) SafeParcelReader.f(parcel, iU, a1.CREATOR);
            } else if (iM != 3) {
                SafeParcelReader.B(parcel, iU);
            } else {
                u0Var = (u0) SafeParcelReader.f(parcel, iU, u0.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new v1(x1Var, a1Var, u0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new v1[i11];
    }
}
