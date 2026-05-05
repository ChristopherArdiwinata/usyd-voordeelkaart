package tr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        ArrayList<Integer> arrayListE = null;
        String strG = null;
        String strG2 = null;
        ArrayList<Integer> arrayListE2 = null;
        String strG3 = null;
        boolean zN = false;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 2:
                    arrayListE = SafeParcelReader.e(parcel, iU);
                    break;
                case 3:
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
                case 4:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 6:
                    arrayListE2 = SafeParcelReader.e(parcel, iU);
                    break;
                case 7:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 8:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new e(arrayListE, strG, strG2, arrayListE2, zN, strG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new e[i11];
    }
}
