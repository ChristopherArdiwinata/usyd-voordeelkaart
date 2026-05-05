package kq;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Bundle bundleA = null;
        f fVar = null;
        int iW = 0;
        hq.c[] cVarArr = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                bundleA = SafeParcelReader.a(parcel, iU);
            } else if (iM == 2) {
                cVarArr = (hq.c[]) SafeParcelReader.j(parcel, iU, hq.c.CREATOR);
            } else if (iM == 3) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM != 4) {
                SafeParcelReader.B(parcel, iU);
            } else {
                fVar = (f) SafeParcelReader.f(parcel, iU, f.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new e1(bundleA, cVarArr, iW, fVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new e1[i11];
    }
}
