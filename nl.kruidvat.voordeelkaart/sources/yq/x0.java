package yq;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        ArrayList arrayListK = null;
        e0 e0Var = null;
        int iW = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 3) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 4) {
                strG2 = SafeParcelReader.g(parcel, iU);
            } else if (iM == 6) {
                strG3 = SafeParcelReader.g(parcel, iU);
            } else if (iM == 7) {
                e0Var = (e0) SafeParcelReader.f(parcel, iU, e0.CREATOR);
            } else if (iM != 8) {
                SafeParcelReader.B(parcel, iU);
            } else {
                arrayListK = SafeParcelReader.k(parcel, iU, hq.c.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new e0(iW, strG, strG2, strG3, arrayListK, e0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new e0[i11];
    }
}
