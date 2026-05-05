package br;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ql implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        tc tcVar = null;
        String strG = null;
        String strG2 = null;
        ud[] udVarArr = null;
        ra[] raVarArr = null;
        String[] strArrH = null;
        m5[] m5VarArr = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 2:
                    tcVar = (tc) SafeParcelReader.f(parcel, iU, tc.CREATOR);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 5:
                    udVarArr = (ud[]) SafeParcelReader.j(parcel, iU, ud.CREATOR);
                    break;
                case 6:
                    raVarArr = (ra[]) SafeParcelReader.j(parcel, iU, ra.CREATOR);
                    break;
                case 7:
                    strArrH = SafeParcelReader.h(parcel, iU);
                    break;
                case 8:
                    m5VarArr = (m5[]) SafeParcelReader.j(parcel, iU, m5.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new p8(tcVar, strG, strG2, udVarArr, raVarArr, strArrH, m5VarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new p8[i11];
    }
}
