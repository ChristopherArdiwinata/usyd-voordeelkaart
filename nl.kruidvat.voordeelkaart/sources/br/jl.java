package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class jl extends lq.a {
    public static final Parcelable.Creator<jl> CREATOR = new zl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f10863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f10865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f10866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f10867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f10868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f10869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f10870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f10871n;

    public jl(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f10858a = str;
        this.f10859b = str2;
        this.f10860c = str3;
        this.f10861d = str4;
        this.f10862e = str5;
        this.f10863f = str6;
        this.f10864g = str7;
        this.f10865h = str8;
        this.f10866i = str9;
        this.f10867j = str10;
        this.f10868k = str11;
        this.f10869l = str12;
        this.f10870m = str13;
        this.f10871n = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f10858a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        lq.b.u(parcel, 2, this.f10859b, false);
        lq.b.u(parcel, 3, this.f10860c, false);
        lq.b.u(parcel, 4, this.f10861d, false);
        lq.b.u(parcel, 5, this.f10862e, false);
        lq.b.u(parcel, 6, this.f10863f, false);
        lq.b.u(parcel, 7, this.f10864g, false);
        lq.b.u(parcel, 8, this.f10865h, false);
        lq.b.u(parcel, 9, this.f10866i, false);
        lq.b.u(parcel, 10, this.f10867j, false);
        lq.b.u(parcel, 11, this.f10868k, false);
        lq.b.u(parcel, 12, this.f10869l, false);
        lq.b.u(parcel, 13, this.f10870m, false);
        lq.b.u(parcel, 14, this.f10871n, false);
        lq.b.b(parcel, iA);
    }
}
