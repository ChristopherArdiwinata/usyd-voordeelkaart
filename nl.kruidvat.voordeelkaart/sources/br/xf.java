package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class xf extends lq.a {
    public static final Parcelable.Creator<xf> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11310b;

    public xf() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f11309a, false);
        lq.b.u(parcel, 3, this.f11310b, false);
        lq.b.b(parcel, iA);
    }

    public xf(String str, String str2) {
        this.f11309a = str;
        this.f11310b = str2;
    }
}
