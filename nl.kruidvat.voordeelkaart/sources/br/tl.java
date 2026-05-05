package br;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class tl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        String strG2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        kl klVar = null;
        nl nlVar = null;
        ol olVar = null;
        rl rlVar = null;
        pl plVar = null;
        ll llVar = null;
        hl hlVar = null;
        il ilVar = null;
        jl jlVar = null;
        int iW = 0;
        int iW2 = 0;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            switch (SafeParcelReader.m(iU)) {
                case 1:
                    iW = SafeParcelReader.w(parcel, iU);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, iU);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 4:
                    bArrB = SafeParcelReader.b(parcel, iU);
                    break;
                case 5:
                    pointArr = (Point[]) SafeParcelReader.j(parcel, iU, Point.CREATOR);
                    break;
                case 6:
                    iW2 = SafeParcelReader.w(parcel, iU);
                    break;
                case 7:
                    klVar = (kl) SafeParcelReader.f(parcel, iU, kl.CREATOR);
                    break;
                case 8:
                    nlVar = (nl) SafeParcelReader.f(parcel, iU, nl.CREATOR);
                    break;
                case 9:
                    olVar = (ol) SafeParcelReader.f(parcel, iU, ol.CREATOR);
                    break;
                case 10:
                    rlVar = (rl) SafeParcelReader.f(parcel, iU, rl.CREATOR);
                    break;
                case 11:
                    plVar = (pl) SafeParcelReader.f(parcel, iU, pl.CREATOR);
                    break;
                case 12:
                    llVar = (ll) SafeParcelReader.f(parcel, iU, ll.CREATOR);
                    break;
                case 13:
                    hlVar = (hl) SafeParcelReader.f(parcel, iU, hl.CREATOR);
                    break;
                case 14:
                    ilVar = (il) SafeParcelReader.f(parcel, iU, il.CREATOR);
                    break;
                case 15:
                    jlVar = (jl) SafeParcelReader.f(parcel, iU, jl.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new sl(iW, strG, strG2, bArrB, pointArr, iW2, klVar, nlVar, olVar, rlVar, plVar, llVar, hlVar, ilVar, jlVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new sl[i11];
    }
}
