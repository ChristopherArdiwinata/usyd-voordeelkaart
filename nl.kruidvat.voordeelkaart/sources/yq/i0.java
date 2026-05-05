package yq;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        long jY = Long.MAX_VALUE;
        LocationRequest locationRequest = null;
        ArrayList arrayListK = null;
        String strG = null;
        boolean zN = false;
        boolean zN2 = false;
        boolean zN3 = false;
        boolean zN4 = false;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                locationRequest = (LocationRequest) SafeParcelReader.f(parcel, iU, LocationRequest.CREATOR);
            } else if (iM == 5) {
                arrayListK = SafeParcelReader.k(parcel, iU, kq.d.CREATOR);
            } else if (iM == 8) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM != 9) {
                switch (iM) {
                    case 11:
                        zN3 = SafeParcelReader.n(parcel, iU);
                        break;
                    case 12:
                        zN4 = SafeParcelReader.n(parcel, iU);
                        break;
                    case 13:
                        strG = SafeParcelReader.g(parcel, iU);
                        break;
                    case 14:
                        jY = SafeParcelReader.y(parcel, iU);
                        break;
                    default:
                        SafeParcelReader.B(parcel, iU);
                        break;
                }
            } else {
                zN2 = SafeParcelReader.n(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new h0(locationRequest, arrayListK, zN, zN2, zN3, zN4, strG, jY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new h0[i11];
    }
}
