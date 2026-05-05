package br;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class xl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        gl glVar = null;
        gl glVar2 = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 2:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 3:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    strG4 = SafeParcelReader.g(parcel, iU);
                    break;
                case 5:
                    strG5 = SafeParcelReader.g(parcel, iU);
                    break;
                case 6:
                    glVar = (gl) SafeParcelReader.f(parcel, iU, gl.CREATOR);
                    break;
                case 7:
                    glVar2 = (gl) SafeParcelReader.f(parcel, iU, gl.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new hl(strG, strG2, strG3, strG4, strG5, glVar, glVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new hl[i11];
    }
}
