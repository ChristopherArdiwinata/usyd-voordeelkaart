package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ul extends lq.a {
    public static final Parcelable.Creator<ul> CREATOR = new vl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11232b;

    public ul(int i11, boolean z11) {
        this.f11231a = i11;
        this.f11232b = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f11231a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.c(parcel, 2, this.f11232b);
        lq.b.b(parcel, iA);
    }
}
