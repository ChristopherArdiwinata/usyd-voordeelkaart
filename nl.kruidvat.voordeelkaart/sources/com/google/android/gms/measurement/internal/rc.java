package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class rc extends lq.a {
    public static final Parcelable.Creator<rc> CREATOR = new sc();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16606c;

    rc(String str, long j11, int i11) {
        this.f16604a = str;
        this.f16605b = j11;
        this.f16606c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f16604a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        lq.b.r(parcel, 2, this.f16605b);
        lq.b.n(parcel, 3, this.f16606c);
        lq.b.b(parcel, iA);
    }
}
