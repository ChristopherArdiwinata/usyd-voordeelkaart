package tr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class w extends lq.a {
    public static final Parcelable.Creator<w> CREATOR = new m0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f74173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f74174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f74175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f74176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f74177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f74178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f74179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f74180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f74181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f74182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f74183k;

    w() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f74173a, false);
        lq.b.u(parcel, 3, this.f74174b, false);
        lq.b.u(parcel, 4, this.f74175c, false);
        lq.b.u(parcel, 5, this.f74176d, false);
        lq.b.u(parcel, 6, this.f74177e, false);
        lq.b.u(parcel, 7, this.f74178f, false);
        lq.b.u(parcel, 8, this.f74179g, false);
        lq.b.u(parcel, 9, this.f74180h, false);
        lq.b.u(parcel, 10, this.f74181i, false);
        lq.b.c(parcel, 11, this.f74182j);
        lq.b.u(parcel, 12, this.f74183k, false);
        lq.b.b(parcel, iA);
    }

    w(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z11, String str10) {
        this.f74173a = str;
        this.f74174b = str2;
        this.f74175c = str3;
        this.f74176d = str4;
        this.f74177e = str5;
        this.f74178f = str6;
        this.f74179g = str7;
        this.f74180h = str8;
        this.f74181i = str9;
        this.f74182j = z11;
        this.f74183k = str10;
    }
}
