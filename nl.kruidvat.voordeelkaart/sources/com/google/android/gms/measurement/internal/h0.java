package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 implements Parcelable.Creator {
    static void a(g0 g0Var, Parcel parcel, int i11) {
        String str = g0Var.f16198a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, str, false);
        lq.b.t(parcel, 3, g0Var.f16199b, i11, false);
        lq.b.u(parcel, 4, g0Var.f16200c, false);
        lq.b.r(parcel, 5, g0Var.f16201d);
        lq.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        long jY = 0;
        String strG = null;
        e0 e0Var = null;
        String strG2 = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 2) {
                strG = SafeParcelReader.g(parcel, iU);
            } else if (iM == 3) {
                e0Var = (e0) SafeParcelReader.f(parcel, iU, e0.CREATOR);
            } else if (iM == 4) {
                strG2 = SafeParcelReader.g(parcel, iU);
            } else if (iM != 5) {
                SafeParcelReader.B(parcel, iU);
            } else {
                jY = SafeParcelReader.y(parcel, iU);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new g0(strG, e0Var, strG2, jY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new g0[i11];
    }
}
