package tr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        ArrayList arrayListC = com.google.android.gms.common.util.b.c();
        ArrayList arrayListC2 = com.google.android.gms.common.util.b.c();
        ArrayList arrayListC3 = com.google.android.gms.common.util.b.c();
        ArrayList arrayListK = arrayListC;
        ArrayList arrayListK2 = arrayListC2;
        ArrayList arrayListK3 = arrayListC3;
        ArrayList arrayListC4 = com.google.android.gms.common.util.b.c();
        ArrayList arrayListC5 = com.google.android.gms.common.util.b.c();
        ArrayList arrayListC6 = com.google.android.gms.common.util.b.c();
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = null;
        wr.f fVar = null;
        String strG11 = null;
        String strG12 = null;
        wr.c cVar = null;
        int iW = 0;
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
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 5:
                    strG4 = SafeParcelReader.g(parcel, iU);
                    break;
                case 6:
                    strG5 = SafeParcelReader.g(parcel, iU);
                    break;
                case 7:
                    strG6 = SafeParcelReader.g(parcel, iU);
                    break;
                case 8:
                    strG7 = SafeParcelReader.g(parcel, iU);
                    break;
                case 9:
                    strG8 = SafeParcelReader.g(parcel, iU);
                    break;
                case 10:
                    strG9 = SafeParcelReader.g(parcel, iU);
                    break;
                case 11:
                    strG10 = SafeParcelReader.g(parcel, iU);
                    break;
                case 12:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                case 13:
                    arrayListK = SafeParcelReader.k(parcel, iU, wr.h.CREATOR);
                    break;
                case 14:
                    fVar = (wr.f) SafeParcelReader.f(parcel, iU, wr.f.CREATOR);
                    break;
                case 15:
                    arrayListK2 = SafeParcelReader.k(parcel, iU, LatLng.CREATOR);
                    break;
                case 16:
                    strG11 = SafeParcelReader.g(parcel, iU);
                    break;
                case 17:
                    strG12 = SafeParcelReader.g(parcel, iU);
                    break;
                case 18:
                    arrayListK3 = SafeParcelReader.k(parcel, iU, wr.b.CREATOR);
                    break;
                case 19:
                    zN = SafeParcelReader.n(parcel, iU);
                    break;
                case 20:
                    arrayListC4 = SafeParcelReader.k(parcel, iU, wr.g.CREATOR);
                    break;
                case 21:
                    arrayListC5 = SafeParcelReader.k(parcel, iU, wr.e.CREATOR);
                    break;
                case 22:
                    arrayListC6 = SafeParcelReader.k(parcel, iU, wr.g.CREATOR);
                    break;
                case 23:
                    cVar = (wr.c) SafeParcelReader.f(parcel, iU, wr.c.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new f(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, strG10, iW, arrayListK, fVar, arrayListK2, strG11, strG12, arrayListK3, zN, arrayListC4, arrayListC5, arrayListC6, cVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new f[i11];
    }
}
