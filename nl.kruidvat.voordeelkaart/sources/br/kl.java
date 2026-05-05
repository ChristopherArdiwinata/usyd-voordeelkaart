package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class kl extends lq.a {
    public static final Parcelable.Creator<kl> CREATOR = new am();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10967d;

    public kl(int i11, String str, String str2, String str3) {
        this.f10964a = i11;
        this.f10965b = str;
        this.f10966c = str2;
        this.f10967d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f10964a);
        lq.b.u(parcel, 2, this.f10965b, false);
        lq.b.u(parcel, 3, this.f10966c, false);
        lq.b.u(parcel, 4, this.f10967d, false);
        lq.b.b(parcel, iA);
    }
}
