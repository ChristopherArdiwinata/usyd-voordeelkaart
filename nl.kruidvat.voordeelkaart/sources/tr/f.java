package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends lq.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new t0();
    final ArrayList A;
    wr.c B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f74081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f74082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f74083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f74084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f74085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f74086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f74087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f74088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    String f74089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f74090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f74091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList f74092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    wr.f f74093m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final ArrayList f74094n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Deprecated
    String f74095o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Deprecated
    String f74096p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList f74097q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f74098r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final ArrayList f74099x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final ArrayList f74100y;

    f() {
        this.f74092l = com.google.android.gms.common.util.b.c();
        this.f74094n = com.google.android.gms.common.util.b.c();
        this.f74097q = com.google.android.gms.common.util.b.c();
        this.f74099x = com.google.android.gms.common.util.b.c();
        this.f74100y = com.google.android.gms.common.util.b.c();
        this.A = com.google.android.gms.common.util.b.c();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f74081a, false);
        lq.b.u(parcel, 3, this.f74082b, false);
        lq.b.u(parcel, 4, this.f74083c, false);
        lq.b.u(parcel, 5, this.f74084d, false);
        lq.b.u(parcel, 6, this.f74085e, false);
        lq.b.u(parcel, 7, this.f74086f, false);
        lq.b.u(parcel, 8, this.f74087g, false);
        lq.b.u(parcel, 9, this.f74088h, false);
        lq.b.u(parcel, 10, this.f74089i, false);
        lq.b.u(parcel, 11, this.f74090j, false);
        lq.b.n(parcel, 12, this.f74091k);
        lq.b.y(parcel, 13, this.f74092l, false);
        lq.b.t(parcel, 14, this.f74093m, i11, false);
        lq.b.y(parcel, 15, this.f74094n, false);
        lq.b.u(parcel, 16, this.f74095o, false);
        lq.b.u(parcel, 17, this.f74096p, false);
        lq.b.y(parcel, 18, this.f74097q, false);
        lq.b.c(parcel, 19, this.f74098r);
        lq.b.y(parcel, 20, this.f74099x, false);
        lq.b.y(parcel, 21, this.f74100y, false);
        lq.b.y(parcel, 22, this.A, false);
        lq.b.t(parcel, 23, this.B, i11, false);
        lq.b.b(parcel, iA);
    }

    f(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i11, ArrayList arrayList, wr.f fVar, ArrayList arrayList2, String str11, String str12, ArrayList arrayList3, boolean z11, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, wr.c cVar) {
        this.f74081a = str;
        this.f74082b = str2;
        this.f74083c = str3;
        this.f74084d = str4;
        this.f74085e = str5;
        this.f74086f = str6;
        this.f74087g = str7;
        this.f74088h = str8;
        this.f74089i = str9;
        this.f74090j = str10;
        this.f74091k = i11;
        this.f74092l = arrayList;
        this.f74093m = fVar;
        this.f74094n = arrayList2;
        this.f74095o = str11;
        this.f74096p = str12;
        this.f74097q = arrayList3;
        this.f74098r = z11;
        this.f74099x = arrayList4;
        this.f74100y = arrayList5;
        this.A = arrayList6;
        this.B = cVar;
    }
}
