package kq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iW = 0;
        boolean zN = false;
        boolean zN2 = false;
        IBinder iBinderV = null;
        ConnectionResult connectionResult = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 2) {
                iBinderV = SafeParcelReader.v(parcel, iU);
            } else if (iM == 3) {
                connectionResult = (ConnectionResult) SafeParcelReader.f(parcel, iU, ConnectionResult.CREATOR);
            } else if (iM == 4) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                zN2 = SafeParcelReader.n(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new o0(iW, iBinderV, connectionResult, zN, zN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new o0[i11];
    }
}
