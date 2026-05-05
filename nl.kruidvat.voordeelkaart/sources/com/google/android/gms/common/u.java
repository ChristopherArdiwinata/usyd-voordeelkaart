package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        boolean zN = false;
        boolean zN2 = false;
        boolean zN3 = false;
        boolean zN4 = false;
        boolean zN5 = false;
        String strG = null;
        IBinder iBinderV = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 2:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 3:
                    zN2 = SafeParcelReader.n(parcel, iU);
                    break;
                case 4:
                    iBinderV = SafeParcelReader.v(parcel, iU);
                    break;
                case 5:
                    zN3 = SafeParcelReader.n(parcel, iU);
                    break;
                case 6:
                    zN4 = SafeParcelReader.n(parcel, iU);
                    break;
                case 7:
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
                case 8:
                    zN5 = SafeParcelReader.n(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new t(strG, zN, zN2, iBinderV, zN3, zN4, zN5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new t[i11];
    }
}
