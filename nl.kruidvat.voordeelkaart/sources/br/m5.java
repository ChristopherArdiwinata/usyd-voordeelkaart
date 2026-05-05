package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class m5 extends lq.a {
    public static final Parcelable.Creator<m5> CREATOR = new l4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f10998b;

    public m5() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f10997a);
        lq.b.v(parcel, 3, this.f10998b, false);
        lq.b.b(parcel, iA);
    }

    public m5(int i11, String[] strArr) {
        this.f10997a = i11;
        this.f10998b = strArr;
    }
}
