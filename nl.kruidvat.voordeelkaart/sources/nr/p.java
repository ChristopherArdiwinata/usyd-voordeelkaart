package nr;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        o1[] o1VarArr = null;
        Bitmap bitmap = null;
        Bitmap bitmap2 = null;
        t1[] t1VarArr = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                o1VarArr = (o1[]) SafeParcelReader.j(parcel, iU, o1.CREATOR);
            } else if (iM == 2) {
                bitmap = (Bitmap) SafeParcelReader.f(parcel, iU, Bitmap.CREATOR);
            } else if (iM == 3) {
                bitmap2 = (Bitmap) SafeParcelReader.f(parcel, iU, Bitmap.CREATOR);
            } else if (iM != 4) {
                SafeParcelReader.B(parcel, iU);
            } else {
                t1VarArr = (t1[]) SafeParcelReader.j(parcel, iU, t1.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new o(o1VarArr, bitmap, bitmap2, t1VarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new o[i11];
    }
}
