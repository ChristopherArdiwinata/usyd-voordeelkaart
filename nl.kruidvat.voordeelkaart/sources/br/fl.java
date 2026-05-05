package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class fl extends lq.a {
    public static final Parcelable.Creator<fl> CREATOR = new el();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f10759b;

    public fl(int i11, String[] strArr) {
        this.f10758a = i11;
        this.f10759b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f10758a);
        lq.b.v(parcel, 2, this.f10759b, false);
        lq.b.b(parcel, iA);
    }
}
