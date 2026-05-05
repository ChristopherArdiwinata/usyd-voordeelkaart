package br;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class yl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        ml mlVar = null;
        String strG = null;
        String strG2 = null;
        nl[] nlVarArr = null;
        kl[] klVarArr = null;
        String[] strArrH = null;
        fl[] flVarArr = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    mlVar = (ml) SafeParcelReader.f(parcel, iU, ml.CREATOR);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    nlVarArr = (nl[]) SafeParcelReader.j(parcel, iU, nl.CREATOR);
                    break;
                case 5:
                    klVarArr = (kl[]) SafeParcelReader.j(parcel, iU, kl.CREATOR);
                    break;
                case 6:
                    strArrH = SafeParcelReader.h(parcel, iU);
                    break;
                case 7:
                    flVarArr = (fl[]) SafeParcelReader.j(parcel, iU, fl.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new il(mlVar, strG, strG2, nlVarArr, klVarArr, strArrH, flVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new il[i11];
    }
}
