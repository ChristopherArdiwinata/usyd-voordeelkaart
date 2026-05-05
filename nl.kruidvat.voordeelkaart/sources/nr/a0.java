package nr;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iW = 14343392;
        b0 b0Var = null;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        Bitmap bitmap = null;
        String strG4 = null;
        PendingIntent pendingIntent = null;
        String strG5 = null;
        Bitmap bitmap2 = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    b0Var = (b0) SafeParcelReader.f(parcel, iU, b0.CREATOR);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 5:
                    bitmap = (Bitmap) SafeParcelReader.f(parcel, iU, Bitmap.CREATOR);
                    break;
                case 6:
                    strG4 = SafeParcelReader.g(parcel, iU);
                    break;
                case 7:
                    pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, iU, PendingIntent.CREATOR);
                    break;
                case 8:
                    strG5 = SafeParcelReader.g(parcel, iU);
                    break;
                case 9:
                    bitmap2 = (Bitmap) SafeParcelReader.f(parcel, iU, Bitmap.CREATOR);
                    break;
                case 10:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new z(b0Var, strG, strG2, strG3, bitmap, strG4, pendingIntent, strG5, bitmap2, iW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new z[i11];
    }
}
