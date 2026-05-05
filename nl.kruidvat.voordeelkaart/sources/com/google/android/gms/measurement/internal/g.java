package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends lq.a {
    public static final Parcelable.Creator<g> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16197c;

    g(long j11, int i11, long j12) {
        this.f16195a = j11;
        this.f16196b = i11;
        this.f16197c = j12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        long j11 = this.f16195a;
        int iA = lq.b.a(parcel);
        lq.b.r(parcel, 1, j11);
        lq.b.n(parcel, 2, this.f16196b);
        lq.b.r(parcel, 3, this.f16197c);
        lq.b.b(parcel, iA);
    }
}
