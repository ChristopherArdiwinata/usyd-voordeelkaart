package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ll extends lq.a {
    public static final Parcelable.Creator<ll> CREATOR = new bm();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f10989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f10990b;

    public ll(double d11, double d12) {
        this.f10989a = d11;
        this.f10990b = d12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.i(parcel, 1, this.f10989a);
        lq.b.i(parcel, 2, this.f10990b);
        lq.b.b(parcel, iA);
    }
}
