package nr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        y0 y0Var = null;
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                y0Var = (y0) SafeParcelReader.f(parcel, iU, y0.CREATOR);
            } else if (iM == 2) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM != 3) {
                SafeParcelReader.B(parcel, iU);
            } else {
                strG2 = SafeParcelReader.g(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new w0(y0Var, strG, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new w0[i11];
    }
}
