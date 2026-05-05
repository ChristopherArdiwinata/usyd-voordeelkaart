package nr;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        j0 j0Var = null;
        Bitmap bitmap = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                j0Var = (j0) SafeParcelReader.f(parcel, iU, j0.CREATOR);
            } else if (iM != 2) {
                SafeParcelReader.B(parcel, iU);
            } else {
                bitmap = (Bitmap) SafeParcelReader.f(parcel, iU, Bitmap.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new h0(j0Var, bitmap);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new h0[i11];
    }
}
