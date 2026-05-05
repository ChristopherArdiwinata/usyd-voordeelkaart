package wr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        ArrayList arrayListC = com.google.android.gms.common.util.b.c();
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 2) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 3) {
                strG2 = SafeParcelReader.g(parcel, iU);
            } else if (iM != 4) {
                SafeParcelReader.B(parcel, iU);
            } else {
                arrayListC = SafeParcelReader.k(parcel, iU, a.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new b(strG, strG2, arrayListC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new b[i11];
    }
}
