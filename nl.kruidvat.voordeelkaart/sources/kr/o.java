package kr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        LatLng latLng3 = null;
        LatLng latLng4 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 2) {
                latLng = (LatLng) SafeParcelReader.f(parcel, iU, LatLng.CREATOR);
            } else if (iM == 3) {
                latLng2 = (LatLng) SafeParcelReader.f(parcel, iU, LatLng.CREATOR);
            } else if (iM == 4) {
                latLng3 = (LatLng) SafeParcelReader.f(parcel, iU, LatLng.CREATOR);
            } else if (iM == 5) {
                latLng4 = (LatLng) SafeParcelReader.f(parcel, iU, LatLng.CREATOR);
            } else if (iM != 6) {
                SafeParcelReader.B(parcel, iU);
            } else {
                latLngBounds = (LatLngBounds) SafeParcelReader.f(parcel, iU, LatLngBounds.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new m(latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new m[i11];
    }
}
