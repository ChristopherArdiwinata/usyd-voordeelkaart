package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class sb extends lq.a {
    public static final Parcelable.Creator<sb> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f11174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f11175b;

    public sb() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.i(parcel, 2, this.f11174a);
        lq.b.i(parcel, 3, this.f11175b);
        lq.b.b(parcel, iA);
    }

    public sb(double d11, double d12) {
        this.f11174a = d11;
        this.f11175b = d12;
    }
}
