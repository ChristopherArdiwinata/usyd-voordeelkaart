package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import java.util.ArrayList;
import wr.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepName
public class CommonWalletObject extends lq.a {

    @NonNull
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f17001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f17002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f17003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f17004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f17005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f17006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    String f17007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f17008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ArrayList f17009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f17010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList f17011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Deprecated
    String f17012m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Deprecated
    String f17013n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final ArrayList f17014o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f17015p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList f17016q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final ArrayList f17017r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final ArrayList f17018x;

    CommonWalletObject() {
        this.f17009j = com.google.android.gms.common.util.b.c();
        this.f17011l = com.google.android.gms.common.util.b.c();
        this.f17014o = com.google.android.gms.common.util.b.c();
        this.f17016q = com.google.android.gms.common.util.b.c();
        this.f17017r = com.google.android.gms.common.util.b.c();
        this.f17018x = com.google.android.gms.common.util.b.c();
    }

    public static a f() {
        return new a(new CommonWalletObject(), null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f17000a, false);
        lq.b.u(parcel, 3, this.f17001b, false);
        lq.b.u(parcel, 4, this.f17002c, false);
        lq.b.u(parcel, 5, this.f17003d, false);
        lq.b.u(parcel, 6, this.f17004e, false);
        lq.b.u(parcel, 7, this.f17005f, false);
        lq.b.u(parcel, 8, this.f17006g, false);
        lq.b.u(parcel, 9, this.f17007h, false);
        lq.b.n(parcel, 10, this.f17008i);
        lq.b.y(parcel, 11, this.f17009j, false);
        lq.b.t(parcel, 12, this.f17010k, i11, false);
        lq.b.y(parcel, 13, this.f17011l, false);
        lq.b.u(parcel, 14, this.f17012m, false);
        lq.b.u(parcel, 15, this.f17013n, false);
        lq.b.y(parcel, 16, this.f17014o, false);
        lq.b.c(parcel, 17, this.f17015p);
        lq.b.y(parcel, 18, this.f17016q, false);
        lq.b.y(parcel, 19, this.f17017r, false);
        lq.b.y(parcel, 20, this.f17018x, false);
        lq.b.b(parcel, iA);
    }

    CommonWalletObject(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i11, ArrayList arrayList, f fVar, ArrayList arrayList2, String str9, String str10, ArrayList arrayList3, boolean z11, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6) {
        this.f17000a = str;
        this.f17001b = str2;
        this.f17002c = str3;
        this.f17003d = str4;
        this.f17004e = str5;
        this.f17005f = str6;
        this.f17006g = str7;
        this.f17007h = str8;
        this.f17008i = i11;
        this.f17009j = arrayList;
        this.f17010k = fVar;
        this.f17011l = arrayList2;
        this.f17012m = str9;
        this.f17013n = str10;
        this.f17014o = arrayList3;
        this.f17015p = z11;
        this.f17016q = arrayList4;
        this.f17017r = arrayList5;
        this.f17018x = arrayList6;
    }
}
