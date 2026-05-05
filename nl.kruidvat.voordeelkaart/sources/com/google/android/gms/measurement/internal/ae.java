package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ae extends lq.a {
    public static final Parcelable.Creator<ae> CREATOR = new be();
    public final String A;
    public final boolean B;
    public final long C;
    public final int D;
    public final String E;
    public final int F;
    public final long H;
    public final String L;
    public final String M;
    public final long N;
    public final int Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f15898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f15899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f15900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f15901i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f15902j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f15903k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f15904l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f15905m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f15906n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f15907o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Boolean f15908p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f15909q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f15910r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f15911x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f15912y;

    ae(String str, String str2, String str3, long j11, String str4, long j12, long j13, String str5, boolean z11, boolean z12, String str6, long j14, int i11, boolean z13, boolean z14, Boolean bool, long j15, List list, String str7, String str8, String str9, boolean z15, long j16, int i12, String str10, int i13, long j17, String str11, String str12, long j18, int i14) {
        kq.q.f(str);
        this.f15893a = str;
        this.f15894b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f15895c = str3;
        this.f15902j = j11;
        this.f15896d = str4;
        this.f15897e = j12;
        this.f15898f = j13;
        this.f15899g = str5;
        this.f15900h = z11;
        this.f15901i = z12;
        this.f15903k = str6;
        this.f15904l = j14;
        this.f15905m = i11;
        this.f15906n = z13;
        this.f15907o = z14;
        this.f15908p = bool;
        this.f15909q = j15;
        this.f15910r = list;
        this.f15911x = str7;
        this.f15912y = str8;
        this.A = str9;
        this.B = z15;
        this.C = j16;
        this.D = i12;
        this.E = str10;
        this.F = i13;
        this.H = j17;
        this.L = str11;
        this.M = str12;
        this.N = j18;
        this.Q = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f15893a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, str, false);
        lq.b.u(parcel, 3, this.f15894b, false);
        lq.b.u(parcel, 4, this.f15895c, false);
        lq.b.u(parcel, 5, this.f15896d, false);
        lq.b.r(parcel, 6, this.f15897e);
        lq.b.r(parcel, 7, this.f15898f);
        lq.b.u(parcel, 8, this.f15899g, false);
        lq.b.c(parcel, 9, this.f15900h);
        lq.b.c(parcel, 10, this.f15901i);
        lq.b.r(parcel, 11, this.f15902j);
        lq.b.u(parcel, 12, this.f15903k, false);
        lq.b.r(parcel, 14, this.f15904l);
        lq.b.n(parcel, 15, this.f15905m);
        lq.b.c(parcel, 16, this.f15906n);
        lq.b.c(parcel, 18, this.f15907o);
        lq.b.d(parcel, 21, this.f15908p, false);
        lq.b.r(parcel, 22, this.f15909q);
        lq.b.w(parcel, 23, this.f15910r, false);
        lq.b.u(parcel, 25, this.f15911x, false);
        lq.b.u(parcel, 26, this.f15912y, false);
        lq.b.u(parcel, 27, this.A, false);
        lq.b.c(parcel, 28, this.B);
        lq.b.r(parcel, 29, this.C);
        lq.b.n(parcel, 30, this.D);
        lq.b.u(parcel, 31, this.E, false);
        lq.b.n(parcel, 32, this.F);
        lq.b.r(parcel, 34, this.H);
        lq.b.u(parcel, 35, this.L, false);
        lq.b.u(parcel, 36, this.M, false);
        lq.b.r(parcel, 37, this.N);
        lq.b.n(parcel, 38, this.Q);
        lq.b.b(parcel, iA);
    }

    ae(String str, String str2, String str3, String str4, long j11, long j12, String str5, boolean z11, boolean z12, long j13, String str6, long j14, int i11, boolean z13, boolean z14, Boolean bool, long j15, List list, String str7, String str8, String str9, boolean z15, long j16, int i12, String str10, int i13, long j17, String str11, String str12, long j18, int i14) {
        this.f15893a = str;
        this.f15894b = str2;
        this.f15895c = str3;
        this.f15902j = j13;
        this.f15896d = str4;
        this.f15897e = j11;
        this.f15898f = j12;
        this.f15899g = str5;
        this.f15900h = z11;
        this.f15901i = z12;
        this.f15903k = str6;
        this.f15904l = j14;
        this.f15905m = i11;
        this.f15906n = z13;
        this.f15907o = z14;
        this.f15908p = bool;
        this.f15909q = j15;
        this.f15910r = list;
        this.f15911x = str7;
        this.f15912y = str8;
        this.A = str9;
        this.B = z15;
        this.C = j16;
        this.D = i12;
        this.E = str10;
        this.F = i13;
        this.H = j17;
        this.L = str11;
        this.M = str12;
        this.N = j18;
        this.Q = i14;
    }
}
