package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class gl extends lq.a {
    public static final Parcelable.Creator<gl> CREATOR = new wl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f10794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f10795h;

    public gl(int i11, int i12, int i13, int i14, int i15, int i16, boolean z11, String str) {
        this.f10788a = i11;
        this.f10789b = i12;
        this.f10790c = i13;
        this.f10791d = i14;
        this.f10792e = i15;
        this.f10793f = i16;
        this.f10794g = z11;
        this.f10795h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f10788a);
        lq.b.n(parcel, 2, this.f10789b);
        lq.b.n(parcel, 3, this.f10790c);
        lq.b.n(parcel, 4, this.f10791d);
        lq.b.n(parcel, 5, this.f10792e);
        lq.b.n(parcel, 6, this.f10793f);
        lq.b.c(parcel, 7, this.f10794g);
        lq.b.u(parcel, 8, this.f10795h, false);
        lq.b.b(parcel, iA);
    }
}
