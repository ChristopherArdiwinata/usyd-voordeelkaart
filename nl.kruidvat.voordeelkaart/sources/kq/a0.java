package kq;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends lq.a {
    public static final Parcelable.Creator<a0> CREATOR = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f45289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f45291e;

    public a0(int i11, String str, long j11, int i12, boolean z11) {
        this.f45287a = i11;
        this.f45288b = str;
        this.f45289c = j11;
        this.f45290d = i12;
        this.f45291e = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f45287a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.u(parcel, 2, this.f45288b, false);
        lq.b.r(parcel, 3, this.f45289c);
        lq.b.n(parcel, 4, this.f45290d);
        lq.b.c(parcel, 5, this.f45291e);
        lq.b.b(parcel, iA);
    }
}
