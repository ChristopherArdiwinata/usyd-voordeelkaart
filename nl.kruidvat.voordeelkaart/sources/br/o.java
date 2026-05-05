package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends lq.a {
    public static final Parcelable.Creator<o> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11051e;

    public o(int i11, int i12, int i13, long j11, int i14) {
        this.f11047a = i11;
        this.f11048b = i12;
        this.f11049c = i13;
        this.f11050d = j11;
        this.f11051e = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f11047a);
        lq.b.n(parcel, 3, this.f11048b);
        lq.b.n(parcel, 4, this.f11049c);
        lq.b.r(parcel, 5, this.f11050d);
        lq.b.n(parcel, 6, this.f11051e);
        lq.b.b(parcel, iA);
    }
}
