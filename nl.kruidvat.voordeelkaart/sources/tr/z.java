package tr;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        c cVar = null;
        t tVar = null;
        ArrayList<Integer> arrayListE = null;
        l lVar = null;
        u uVar = null;
        String strG = null;
        byte[] bArrB = null;
        Bundle bundleA = null;
        boolean zN = true;
        boolean zN2 = false;
        boolean zN3 = false;
        boolean zN4 = false;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    zN2 = SafeParcelReader.n(parcel, iU);
                    break;
                case 2:
                    zN3 = SafeParcelReader.n(parcel, iU);
                    break;
                case 3:
                    cVar = (c) SafeParcelReader.f(parcel, iU, c.CREATOR);
                    break;
                case 4:
                    zN4 = SafeParcelReader.n(parcel, iU);
                    break;
                case 5:
                    tVar = (t) SafeParcelReader.f(parcel, iU, t.CREATOR);
                    break;
                case 6:
                    arrayListE = SafeParcelReader.e(parcel, iU);
                    break;
                case 7:
                    lVar = (l) SafeParcelReader.f(parcel, iU, l.CREATOR);
                    break;
                case 8:
                    uVar = (u) SafeParcelReader.f(parcel, iU, u.CREATOR);
                    break;
                case 9:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 10:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 11:
                    bundleA = SafeParcelReader.a(parcel, iU);
                    break;
                case 12:
                    bArrB = SafeParcelReader.b(parcel, iU);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new j(zN2, zN3, cVar, zN4, tVar, arrayListE, lVar, uVar, zN, strG, bArrB, bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new j[i11];
    }
}
