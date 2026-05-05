package br;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zh extends lq.a {
    public static final Parcelable.Creator<zh> CREATOR = new wi();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Point[] f11391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ra f11392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ud f11393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ve f11394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public yg f11395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public xf f11396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public sb f11397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o7 f11398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p8 f11399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q9 f11400n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f11401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f11403q;

    public zh() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f11387a);
        lq.b.u(parcel, 3, this.f11388b, false);
        lq.b.u(parcel, 4, this.f11389c, false);
        lq.b.n(parcel, 5, this.f11390d);
        lq.b.x(parcel, 6, this.f11391e, i11, false);
        lq.b.t(parcel, 7, this.f11392f, i11, false);
        lq.b.t(parcel, 8, this.f11393g, i11, false);
        lq.b.t(parcel, 9, this.f11394h, i11, false);
        lq.b.t(parcel, 10, this.f11395i, i11, false);
        lq.b.t(parcel, 11, this.f11396j, i11, false);
        lq.b.t(parcel, 12, this.f11397k, i11, false);
        lq.b.t(parcel, 13, this.f11398l, i11, false);
        lq.b.t(parcel, 14, this.f11399m, i11, false);
        lq.b.t(parcel, 15, this.f11400n, i11, false);
        lq.b.g(parcel, 16, this.f11401o, false);
        lq.b.c(parcel, 17, this.f11402p);
        lq.b.i(parcel, 18, this.f11403q);
        lq.b.b(parcel, iA);
    }

    public zh(int i11, String str, String str2, int i12, Point[] pointArr, ra raVar, ud udVar, ve veVar, yg ygVar, xf xfVar, sb sbVar, o7 o7Var, p8 p8Var, q9 q9Var, byte[] bArr, boolean z11, double d11) {
        this.f11387a = i11;
        this.f11388b = str;
        this.f11401o = bArr;
        this.f11389c = str2;
        this.f11390d = i12;
        this.f11391e = pointArr;
        this.f11402p = z11;
        this.f11403q = d11;
        this.f11392f = raVar;
        this.f11393g = udVar;
        this.f11394h = veVar;
        this.f11395i = ygVar;
        this.f11396j = xfVar;
        this.f11397k = sbVar;
        this.f11398l = o7Var;
        this.f11399m = p8Var;
        this.f11400n = q9Var;
    }
}
