package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends lq.a {
    public static final Parcelable.Creator<t> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f15132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f15134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f15136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f15137g;

    t(String str, boolean z11, boolean z12, IBinder iBinder, boolean z13, boolean z14, boolean z15) {
        this.f15131a = str;
        this.f15132b = z11;
        this.f15133c = z12;
        this.f15134d = (Context) sq.d.C(b.a.A(iBinder));
        this.f15135e = z13;
        this.f15136f = z14;
        this.f15137g = z15;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, sq.b] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f15131a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        lq.b.c(parcel, 2, this.f15132b);
        lq.b.c(parcel, 3, this.f15133c);
        lq.b.m(parcel, 4, sq.d.t3(this.f15134d), false);
        lq.b.c(parcel, 5, this.f15135e);
        lq.b.c(parcel, 6, this.f15136f);
        lq.b.c(parcel, 8, this.f15137g);
        lq.b.b(parcel, iA);
    }
}
