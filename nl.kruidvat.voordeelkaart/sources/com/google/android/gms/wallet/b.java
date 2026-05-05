package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.model.UserAddress;
import tr.d;
import tr.f;
import tr.g;
import tr.w;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        String[] strArrH = null;
        String strG3 = null;
        w wVar = null;
        w wVar2 = null;
        f[] fVarArr = null;
        g[] gVarArr = null;
        UserAddress userAddress = null;
        UserAddress userAddress2 = null;
        d[] dVarArr = null;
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
                    strArrH = SafeParcelReader.h(parcel, iU);
                    break;
                case 5:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 6:
                    wVar = (w) SafeParcelReader.f(parcel, iU, w.CREATOR);
                    break;
                case 7:
                    wVar2 = (w) SafeParcelReader.f(parcel, iU, w.CREATOR);
                    break;
                case 8:
                    fVarArr = (f[]) SafeParcelReader.j(parcel, iU, f.CREATOR);
                    break;
                case 9:
                    gVarArr = (g[]) SafeParcelReader.j(parcel, iU, g.CREATOR);
                    break;
                case 10:
                    userAddress = (UserAddress) SafeParcelReader.f(parcel, iU, UserAddress.CREATOR);
                    break;
                case 11:
                    userAddress2 = (UserAddress) SafeParcelReader.f(parcel, iU, UserAddress.CREATOR);
                    break;
                case 12:
                    dVarArr = (d[]) SafeParcelReader.j(parcel, iU, d.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new MaskedWallet(strG, strG2, strArrH, strG3, wVar, wVar2, fVarArr, gVarArr, userAddress, userAddress2, dVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new MaskedWallet[i11];
    }
}
