package br;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class sl extends lq.a {
    public static final Parcelable.Creator<sl> CREATOR = new tl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f11180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Point[] f11181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final kl f11183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final nl f11184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ol f11185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final rl f11186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final pl f11187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ll f11188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final hl f11189m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final il f11190n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final jl f11191o;

    public sl(int i11, String str, String str2, byte[] bArr, Point[] pointArr, int i12, kl klVar, nl nlVar, ol olVar, rl rlVar, pl plVar, ll llVar, hl hlVar, il ilVar, jl jlVar) {
        this.f11177a = i11;
        this.f11178b = str;
        this.f11179c = str2;
        this.f11180d = bArr;
        this.f11181e = pointArr;
        this.f11182f = i12;
        this.f11183g = klVar;
        this.f11184h = nlVar;
        this.f11185i = olVar;
        this.f11186j = rlVar;
        this.f11187k = plVar;
        this.f11188l = llVar;
        this.f11189m = hlVar;
        this.f11190n = ilVar;
        this.f11191o = jlVar;
    }

    public final int f() {
        return this.f11177a;
    }

    public final int g() {
        return this.f11182f;
    }

    public final String i() {
        return this.f11179c;
    }

    public final Point[] w() {
        return this.f11181e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f11177a);
        lq.b.u(parcel, 2, this.f11178b, false);
        lq.b.u(parcel, 3, this.f11179c, false);
        lq.b.g(parcel, 4, this.f11180d, false);
        lq.b.x(parcel, 5, this.f11181e, i11, false);
        lq.b.n(parcel, 6, this.f11182f);
        lq.b.t(parcel, 7, this.f11183g, i11, false);
        lq.b.t(parcel, 8, this.f11184h, i11, false);
        lq.b.t(parcel, 9, this.f11185i, i11, false);
        lq.b.t(parcel, 10, this.f11186j, i11, false);
        lq.b.t(parcel, 11, this.f11187k, i11, false);
        lq.b.t(parcel, 12, this.f11188l, i11, false);
        lq.b.t(parcel, 13, this.f11189m, i11, false);
        lq.b.t(parcel, 14, this.f11190n, i11, false);
        lq.b.t(parcel, 15, this.f11191o, i11, false);
        lq.b.b(parcel, iA);
    }
}
