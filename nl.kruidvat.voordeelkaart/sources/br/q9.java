package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class q9 extends lq.a {
    public static final Parcelable.Creator<q9> CREATOR = new nm();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f11125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f11126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f11127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f11128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f11129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f11130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f11131n;

    public q9() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f11118a, false);
        lq.b.u(parcel, 3, this.f11119b, false);
        lq.b.u(parcel, 4, this.f11120c, false);
        lq.b.u(parcel, 5, this.f11121d, false);
        lq.b.u(parcel, 6, this.f11122e, false);
        lq.b.u(parcel, 7, this.f11123f, false);
        lq.b.u(parcel, 8, this.f11124g, false);
        lq.b.u(parcel, 9, this.f11125h, false);
        lq.b.u(parcel, 10, this.f11126i, false);
        lq.b.u(parcel, 11, this.f11127j, false);
        lq.b.u(parcel, 12, this.f11128k, false);
        lq.b.u(parcel, 13, this.f11129l, false);
        lq.b.u(parcel, 14, this.f11130m, false);
        lq.b.u(parcel, 15, this.f11131n, false);
        lq.b.b(parcel, iA);
    }

    public q9(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f11118a = str;
        this.f11119b = str2;
        this.f11120c = str3;
        this.f11121d = str4;
        this.f11122e = str5;
        this.f11123f = str6;
        this.f11124g = str7;
        this.f11125h = str8;
        this.f11126i = str9;
        this.f11127j = str10;
        this.f11128k = str11;
        this.f11129l = str12;
        this.f11130m = str13;
        this.f11131n = str14;
    }
}
