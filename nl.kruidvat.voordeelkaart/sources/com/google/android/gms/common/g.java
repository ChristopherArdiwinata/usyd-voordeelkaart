package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        PendingIntent pendingIntent = null;
        String strG = null;
        Integer numX = null;
        int iW = 0;
        int iW2 = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 2) {
                iW2 = SafeParcelReader.w(parcel, iU);
            } else if (iM == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, iU, PendingIntent.CREATOR);
            } else if (iM == 4) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                numX = SafeParcelReader.x(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new ConnectionResult(iW, iW2, pendingIntent, strG, numX);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ConnectionResult[i11];
    }
}
