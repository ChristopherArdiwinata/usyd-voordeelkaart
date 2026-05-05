package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class vd implements Parcelable.Creator {
    static void a(ud udVar, Parcel parcel, int i11) {
        int i12 = udVar.f16724a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.u(parcel, 2, udVar.f16725b, false);
        lq.b.r(parcel, 3, udVar.f16726c);
        lq.b.s(parcel, 4, udVar.f16727d, false);
        lq.b.l(parcel, 5, null, false);
        lq.b.u(parcel, 6, udVar.f16728e, false);
        lq.b.u(parcel, 7, udVar.f16729f, false);
        lq.b.j(parcel, 8, udVar.f16730g, false);
        lq.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strG = null;
        Long lZ = null;
        Float fT = null;
        String strG2 = null;
        String strG3 = null;
        Double dR = null;
        long jY = 0;
        int iW = 0;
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
                    jY = SafeParcelReader.y(parcel, iU);
                    break;
                case 4:
                    lZ = SafeParcelReader.z(parcel, iU);
                    break;
                case 5:
                    fT = SafeParcelReader.t(parcel, iU);
                    break;
                case 6:
                    strG2 = SafeParcelReader.g(parcel, iU);
                    break;
                case 7:
                    strG3 = SafeParcelReader.g(parcel, iU);
                    break;
                case 8:
                    dR = SafeParcelReader.r(parcel, iU);
                    break;
                default:
                    SafeParcelReader.B(parcel, iU);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new ud(iW, strG, jY, lZ, fT, strG2, strG3, dR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ud[i11];
    }
}
