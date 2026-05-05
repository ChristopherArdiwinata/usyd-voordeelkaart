package kr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        float fS = 0.0f;
        float fS2 = 0.0f;
        LatLng latLng = null;
        float fS3 = 0.0f;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 2) {
                latLng = (LatLng) SafeParcelReader.f(parcel, iU, LatLng.CREATOR);
            } else if (iM == 3) {
                fS = SafeParcelReader.s(parcel, iU);
            } else if (iM == 4) {
                fS3 = SafeParcelReader.s(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                fS2 = SafeParcelReader.s(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new CameraPosition(latLng, fS, fS3, fS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new CameraPosition[i11];
    }
}
