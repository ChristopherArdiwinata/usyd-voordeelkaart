package nr;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        Bitmap bitmap = null;
        Bitmap bitmap2 = null;
        String strG2 = null;
        String strG3 = null;
        PendingIntent pendingIntent = null;
        r1 r1Var = null;
        int iW = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 3:
                    bitmap = (Bitmap) SafeParcelReader.f(parcel, iU, Bitmap.CREATOR);
                    break;
                case 4:
                    bitmap2 = (Bitmap) SafeParcelReader.f(parcel, iU, Bitmap.CREATOR);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 6:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 7:
                    pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, iU, PendingIntent.CREATOR);
                    break;
                case 8:
                    r1Var = (r1) SafeParcelReader.f(parcel, iU, r1.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new o1(iW, strG, bitmap, bitmap2, strG2, strG3, pendingIntent, r1Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new o1[i11];
    }
}
