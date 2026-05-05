package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class yg extends lq.a {
    public static final Parcelable.Creator<yg> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11344c;

    public yg() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f11342a, false);
        lq.b.u(parcel, 3, this.f11343b, false);
        lq.b.n(parcel, 4, this.f11344c);
        lq.b.b(parcel, iA);
    }

    public yg(String str, String str2, int i11) {
        this.f11342a = str;
        this.f11343b = str2;
        this.f11344c = i11;
    }
}
