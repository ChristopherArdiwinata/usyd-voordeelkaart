package qr;

import android.os.Parcel;
import android.os.Parcelable;
import kq.m0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends lq.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f63599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m0 f63600b;

    j(int i11, m0 m0Var) {
        this.f63599a = i11;
        this.f63600b = m0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f63599a);
        lq.b.t(parcel, 2, this.f63600b, i11, false);
        lq.b.b(parcel, iA);
    }
}
