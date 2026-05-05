package br;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class wi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        double dQ = 0.0d;
        int iW = 0;
        int iW2 = 0;
        boolean zN = false;
        String strG = null;
        String strG2 = null;
        Point[] pointArr = null;
        ra raVar = null;
        ud udVar = null;
        ve veVar = null;
        yg ygVar = null;
        xf xfVar = null;
        sb sbVar = null;
        o7 o7Var = null;
        p8 p8Var = null;
        q9 q9Var = null;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 2:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 5:
                    iW2 = SafeParcelReader.w(parcel, iU);
                    break;
                case 6:
                    pointArr = (Point[]) SafeParcelReader.j(parcel, iU, Point.CREATOR);
                    break;
                case 7:
                    raVar = (ra) SafeParcelReader.f(parcel, iU, ra.CREATOR);
                    break;
                case 8:
                    udVar = (ud) SafeParcelReader.f(parcel, iU, ud.CREATOR);
                    break;
                case 9:
                    veVar = (ve) SafeParcelReader.f(parcel, iU, ve.CREATOR);
                    break;
                case 10:
                    ygVar = (yg) SafeParcelReader.f(parcel, iU, yg.CREATOR);
                    break;
                case 11:
                    xfVar = (xf) SafeParcelReader.f(parcel, iU, xf.CREATOR);
                    break;
                case 12:
                    sbVar = (sb) SafeParcelReader.f(parcel, iU, sb.CREATOR);
                    break;
                case 13:
                    o7Var = (o7) SafeParcelReader.f(parcel, iU, o7.CREATOR);
                    break;
                case 14:
                    p8Var = (p8) SafeParcelReader.f(parcel, iU, p8.CREATOR);
                    break;
                case 15:
                    q9Var = (q9) SafeParcelReader.f(parcel, iU, q9.CREATOR);
                    break;
                case 16:
                    bArrB = SafeParcelReader.b(parcel, iU);
                    break;
                case 17:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 18:
                    dQ = SafeParcelReader.q(parcel, iU);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new zh(iW, strG, strG2, iW2, pointArr, raVar, udVar, veVar, ygVar, xfVar, sbVar, o7Var, p8Var, q9Var, bArrB, zN, dQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zh[i11];
    }
}
