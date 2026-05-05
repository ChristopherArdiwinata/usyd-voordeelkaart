package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        ud udVar = null;
        String strG3 = null;
        g0 g0Var = null;
        g0 g0Var2 = null;
        g0 g0Var3 = null;
        long jY = 0;
        long jY2 = 0;
        long jY3 = 0;
        boolean zN = false;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 2:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    udVar = (ud) SafeParcelReader.f(parcel, iU, ud.CREATOR);
                    break;
                case 5:
                    jY = SafeParcelReader.y(parcel, iU);
                    break;
                case 6:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 7:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 8:
                    g0Var = (g0) SafeParcelReader.f(parcel, iU, g0.CREATOR);
                    break;
                case 9:
                    jY2 = SafeParcelReader.y(parcel, iU);
                    break;
                case 10:
                    g0Var2 = (g0) SafeParcelReader.f(parcel, iU, g0.CREATOR);
                    break;
                case 11:
                    jY3 = SafeParcelReader.y(parcel, iU);
                    break;
                case 12:
                    g0Var3 = (g0) SafeParcelReader.f(parcel, iU, g0.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new i(strG, strG2, udVar, jY, zN, strG3, g0Var, jY2, g0Var2, jY3, g0Var3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new i[i11];
    }
}
