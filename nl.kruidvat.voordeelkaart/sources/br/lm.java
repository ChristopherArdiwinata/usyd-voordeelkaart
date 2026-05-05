package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class lm extends lq.a {
    public static final Parcelable.Creator<lm> CREATOR = new mm();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f10995e;

    public lm(int i11, int i12, int i13, int i14, long j11) {
        this.f10991a = i11;
        this.f10992b = i12;
        this.f10993c = i13;
        this.f10994d = i14;
        this.f10995e = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f10991a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.n(parcel, 2, this.f10992b);
        lq.b.n(parcel, 3, this.f10993c);
        lq.b.n(parcel, 4, this.f10994d);
        lq.b.r(parcel, 5, this.f10995e);
        lq.b.b(parcel, iA);
    }
}
