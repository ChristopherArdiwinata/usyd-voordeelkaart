package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f2 extends lq.a {
    public static final Parcelable.Creator<f2> CREATOR = new g2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f15361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15362e;

    public f2(long j11, long j12, boolean z11, Bundle bundle, String str) {
        this.f15358a = j11;
        this.f15359b = j12;
        this.f15360c = z11;
        this.f15361d = bundle;
        this.f15362e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        long j11 = this.f15358a;
        int iA = lq.b.a(parcel);
        lq.b.r(parcel, 1, j11);
        lq.b.r(parcel, 2, this.f15359b);
        lq.b.c(parcel, 3, this.f15360c);
        lq.b.e(parcel, 7, this.f15361d, false);
        lq.b.u(parcel, 8, this.f15362e, false);
        lq.b.b(parcel, iA);
    }
}
