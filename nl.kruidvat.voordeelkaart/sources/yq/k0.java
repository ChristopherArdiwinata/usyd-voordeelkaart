package yq;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        h0 h0Var = null;
        IBinder iBinderV = null;
        IBinder iBinderV2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderV3 = null;
        String strG = null;
        int iW = 1;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                case 2:
                    h0Var = (h0) SafeParcelReader.f(parcel, iU, h0.CREATOR);
                    break;
                case 3:
                    iBinderV = SafeParcelReader.v(parcel, iU);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, iU, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderV2 = SafeParcelReader.v(parcel, iU);
                    break;
                case 6:
                    iBinderV3 = SafeParcelReader.v(parcel, iU);
                    break;
                case 7:
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
                case 8:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new j0(iW, h0Var, iBinderV, iBinderV2, pendingIntent, iBinderV3, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new j0[i11];
    }
}
