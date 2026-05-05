package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.model.UserAddress;
import tr.d;
import tr.e0;
import tr.k;
import tr.w;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        e0 e0Var = null;
        String strG3 = null;
        w wVar = null;
        w wVar2 = null;
        String[] strArrH = null;
        UserAddress userAddress = null;
        UserAddress userAddress2 = null;
        d[] dVarArr = null;
        k kVar = null;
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
                    e0Var = (e0) SafeParcelReader.f(parcel, iU, e0.CREATOR);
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
                    strArrH = SafeParcelReader.h(parcel, iU);
                    break;
                case 9:
                    userAddress = (UserAddress) SafeParcelReader.f(parcel, iU, UserAddress.CREATOR);
                    break;
                case 10:
                    userAddress2 = (UserAddress) SafeParcelReader.f(parcel, iU, UserAddress.CREATOR);
                    break;
                case 11:
                    dVarArr = (d[]) SafeParcelReader.j(parcel, iU, d.CREATOR);
                    break;
                case 12:
                    kVar = (k) SafeParcelReader.f(parcel, iU, k.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new FullWallet(strG, strG2, e0Var, strG3, wVar, wVar2, strArrH, userAddress, userAddress2, dVarArr, kVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new FullWallet[i11];
    }
}
