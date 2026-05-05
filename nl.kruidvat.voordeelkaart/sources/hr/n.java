package hr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        boolean zN = false;
        ArrayList arrayListK = null;
        boolean zN2 = false;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                arrayListK = SafeParcelReader.k(parcel, iU, LocationRequest.CREATOR);
            } else if (iM == 2) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM != 3) {
                SafeParcelReader.B(parcel, iU);
            } else {
                zN2 = SafeParcelReader.n(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new g(arrayListK, zN, zN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new g[i11];
    }
}
