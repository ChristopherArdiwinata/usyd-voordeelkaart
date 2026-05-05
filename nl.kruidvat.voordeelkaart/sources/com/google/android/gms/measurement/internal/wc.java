package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class wc extends lq.a {
    public static final Parcelable.Creator<wc> CREATOR = new xc();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f16848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f16850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16853g;

    wc(long j11, byte[] bArr, String str, Bundle bundle, int i11, long j12, String str2) {
        this.f16847a = j11;
        this.f16848b = bArr;
        this.f16849c = str;
        this.f16850d = bundle;
        this.f16851e = i11;
        this.f16852f = j12;
        this.f16853g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        long j11 = this.f16847a;
        int iA = lq.b.a(parcel);
        lq.b.r(parcel, 1, j11);
        lq.b.g(parcel, 2, this.f16848b, false);
        lq.b.u(parcel, 3, this.f16849c, false);
        lq.b.e(parcel, 4, this.f16850d, false);
        lq.b.n(parcel, 5, this.f16851e);
        lq.b.r(parcel, 6, this.f16852f);
        lq.b.u(parcel, 7, this.f16853g, false);
        lq.b.b(parcel, iA);
    }
}
