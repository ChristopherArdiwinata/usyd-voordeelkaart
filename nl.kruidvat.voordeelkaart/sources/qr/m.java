package qr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import kq.o0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        ConnectionResult connectionResult = null;
        int iW = 0;
        o0 o0Var = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 2) {
                connectionResult = (ConnectionResult) SafeParcelReader.f(parcel, iU, ConnectionResult.CREATOR);
            } else if (iM != 3) {
                SafeParcelReader.B(parcel, iU);
            } else {
                o0Var = (o0) SafeParcelReader.f(parcel, iU, o0.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new l(iW, connectionResult, o0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new l[i11];
    }
}
