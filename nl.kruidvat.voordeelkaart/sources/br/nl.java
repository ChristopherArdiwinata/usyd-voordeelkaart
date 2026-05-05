package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class nl extends lq.a {
    public static final Parcelable.Creator<nl> CREATOR = new hm();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11046b;

    public nl(int i11, String str) {
        this.f11045a = i11;
        this.f11046b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f11045a);
        lq.b.u(parcel, 2, this.f11046b, false);
        lq.b.b(parcel, iA);
    }
}
