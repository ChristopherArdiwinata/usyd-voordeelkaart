package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends lq.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ud f16260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g0 f16264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g0 f16266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f16267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g0 f16268k;

    i(i iVar) {
        kq.q.l(iVar);
        this.f16258a = iVar.f16258a;
        this.f16259b = iVar.f16259b;
        this.f16260c = iVar.f16260c;
        this.f16261d = iVar.f16261d;
        this.f16262e = iVar.f16262e;
        this.f16263f = iVar.f16263f;
        this.f16264g = iVar.f16264g;
        this.f16265h = iVar.f16265h;
        this.f16266i = iVar.f16266i;
        this.f16267j = iVar.f16267j;
        this.f16268k = iVar.f16268k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f16258a, false);
        lq.b.u(parcel, 3, this.f16259b, false);
        lq.b.t(parcel, 4, this.f16260c, i11, false);
        lq.b.r(parcel, 5, this.f16261d);
        lq.b.c(parcel, 6, this.f16262e);
        lq.b.u(parcel, 7, this.f16263f, false);
        lq.b.t(parcel, 8, this.f16264g, i11, false);
        lq.b.r(parcel, 9, this.f16265h);
        lq.b.t(parcel, 10, this.f16266i, i11, false);
        lq.b.r(parcel, 11, this.f16267j);
        lq.b.t(parcel, 12, this.f16268k, i11, false);
        lq.b.b(parcel, iA);
    }

    i(String str, String str2, ud udVar, long j11, boolean z11, String str3, g0 g0Var, long j12, g0 g0Var2, long j13, g0 g0Var3) {
        this.f16258a = str;
        this.f16259b = str2;
        this.f16260c = udVar;
        this.f16261d = j11;
        this.f16262e = z11;
        this.f16263f = str3;
        this.f16264g = g0Var;
        this.f16265h = j12;
        this.f16266i = g0Var2;
        this.f16267j = j13;
        this.f16268k = g0Var3;
    }
}
