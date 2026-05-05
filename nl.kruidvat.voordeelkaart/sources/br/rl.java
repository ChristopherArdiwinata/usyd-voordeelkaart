package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class rl extends lq.a {
    public static final Parcelable.Creator<rl> CREATOR = new km();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11163c;

    public rl(String str, String str2, int i11) {
        this.f11161a = str;
        this.f11162b = str2;
        this.f11163c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f11161a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        lq.b.u(parcel, 2, this.f11162b, false);
        lq.b.n(parcel, 3, this.f11163c);
        lq.b.b(parcel, iA);
    }
}
