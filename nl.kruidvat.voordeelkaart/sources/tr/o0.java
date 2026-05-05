package tr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        boolean zN = false;
        boolean zN2 = true;
        ArrayList<Integer> arrayListE = null;
        int iW = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                arrayListE = SafeParcelReader.e(parcel, iU);
            } else if (iM == 2) {
                zN2 = SafeParcelReader.n(parcel, iU);
            } else if (iM == 3) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM != 4) {
                SafeParcelReader.B(parcel, iU);
            } else {
                iW = SafeParcelReader.w(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new c(arrayListE, zN2, zN, iW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new c[i11];
    }
}
