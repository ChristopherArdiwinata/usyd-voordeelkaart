package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ol extends lq.a {
    public static final Parcelable.Creator<ol> CREATOR = new im();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11080b;

    public ol(String str, String str2) {
        this.f11079a = str;
        this.f11080b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f11079a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        lq.b.u(parcel, 2, this.f11080b, false);
        lq.b.b(parcel, iA);
    }
}
