package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class n6 extends lq.a {
    public static final Parcelable.Creator<n6> CREATOR = new xj();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f11026h;

    public n6() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f11019a);
        lq.b.n(parcel, 3, this.f11020b);
        lq.b.n(parcel, 4, this.f11021c);
        lq.b.n(parcel, 5, this.f11022d);
        lq.b.n(parcel, 6, this.f11023e);
        lq.b.n(parcel, 7, this.f11024f);
        lq.b.c(parcel, 8, this.f11025g);
        lq.b.u(parcel, 9, this.f11026h, false);
        lq.b.b(parcel, iA);
    }

    public n6(int i11, int i12, int i13, int i14, int i15, int i16, boolean z11, String str) {
        this.f11019a = i11;
        this.f11020b = i12;
        this.f11021c = i13;
        this.f11022d = i14;
        this.f11023e = i15;
        this.f11024f = i16;
        this.f11025g = z11;
        this.f11026h = str;
    }
}
