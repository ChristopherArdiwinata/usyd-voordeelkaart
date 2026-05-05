package nr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        s sVar = null;
        int iW = 0;
        w0 w0Var = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 2) {
                sVar = (s) SafeParcelReader.f(parcel, iU, s.CREATOR);
            } else if (iM != 3) {
                SafeParcelReader.B(parcel, iU);
            } else {
                w0Var = (w0) SafeParcelReader.f(parcel, iU, w0.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new u0(iW, sVar, w0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new u0[i11];
    }
}
