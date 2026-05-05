package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends lq.a {
    public static final Parcelable.Creator<g0> CREATOR = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f16199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16201d;

    g0(g0 g0Var, long j11) {
        kq.q.l(g0Var);
        this.f16198a = g0Var.f16198a;
        this.f16199b = g0Var.f16199b;
        this.f16200c = g0Var.f16200c;
        this.f16201d = j11;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f16199b);
        String str = this.f16200c;
        int length = String.valueOf(str).length();
        String str2 = this.f16198a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        sb2.append("origin=");
        sb2.append(str);
        sb2.append(",name=");
        sb2.append(str2);
        sb2.append(",params=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        h0.a(this, parcel, i11);
    }

    public g0(String str, e0 e0Var, String str2, long j11) {
        this.f16198a = str;
        this.f16199b = e0Var;
        this.f16200c = str2;
        this.f16201d = j11;
    }
}
