package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Bundle bundleA = null;
        String strG = null;
        boolean zN = false;
        long jY = 0;
        long jY2 = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                jY = SafeParcelReader.y(parcel, iU);
            } else if (iM == 2) {
                jY2 = SafeParcelReader.y(parcel, iU);
            } else if (iM == 3) {
                zN = SafeParcelReader.n(parcel, iU);
            } else if (iM == 7) {
                bundleA = SafeParcelReader.a(parcel, iU);
            } else if (iM != 8) {
                SafeParcelReader.B(parcel, iU);
            } else {
                strG = SafeParcelReader.g(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new f2(jY, jY2, zN, bundleA, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new f2[i11];
    }
}
