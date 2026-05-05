package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import yq.e0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        WorkSource workSource = new WorkSource();
        e0 e0Var = null;
        boolean zN = false;
        int iW = 0;
        int iW2 = 0;
        boolean zN2 = false;
        long jY = -1;
        float fS = 0.0f;
        int iW3 = Integer.MAX_VALUE;
        long jY2 = Long.MAX_VALUE;
        long jY3 = Long.MAX_VALUE;
        long jY4 = 0;
        long jY5 = 600000;
        long jY6 = 3600000;
        int iW4 = 102;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    iW4 = SafeParcelReader.w(parcel, iU);
                    break;
                case 2:
                    jY6 = SafeParcelReader.y(parcel, iU);
                    break;
                case 3:
                    jY5 = SafeParcelReader.y(parcel, iU);
                    break;
                case 4:
                case 14:
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
                case 5:
                    jY2 = SafeParcelReader.y(parcel, iU);
                    break;
                case 6:
                    iW3 = SafeParcelReader.w(parcel, iU);
                    break;
                case 7:
                    fS = SafeParcelReader.s(parcel, iU);
                    break;
                case 8:
                    jY4 = SafeParcelReader.y(parcel, iU);
                    break;
                case 9:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 10:
                    jY3 = SafeParcelReader.y(parcel, iU);
                    break;
                case 11:
                    jY = SafeParcelReader.y(parcel, iU);
                    break;
                case 12:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                case 13:
                    iW2 = SafeParcelReader.w(parcel, iU);
                    break;
                case 15:
                    zN2 = SafeParcelReader.n(parcel, iU);
                    break;
                case 16:
                    workSource = (WorkSource) SafeParcelReader.f(parcel, iU, WorkSource.CREATOR);
                    break;
                case 17:
                    e0Var = (e0) SafeParcelReader.f(parcel, iU, e0.CREATOR);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new LocationRequest(iW4, jY6, jY5, jY4, jY2, jY3, iW3, fS, zN, jY, iW, iW2, zN2, workSource, e0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new LocationRequest[i11];
    }
}
