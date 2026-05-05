package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import lq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-identity@@17.0.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class UserAddress extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<UserAddress> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f15197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f15198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f15199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f15200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f15201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f15202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f15203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f15204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f15205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f15206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f15207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f15208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f15209m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f15210n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f15211o;

    UserAddress() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = b.a(parcel);
        b.u(parcel, 2, this.f15197a, false);
        b.u(parcel, 3, this.f15198b, false);
        b.u(parcel, 4, this.f15199c, false);
        b.u(parcel, 5, this.f15200d, false);
        b.u(parcel, 6, this.f15201e, false);
        b.u(parcel, 7, this.f15202f, false);
        b.u(parcel, 8, this.f15203g, false);
        b.u(parcel, 9, this.f15204h, false);
        b.u(parcel, 10, this.f15205i, false);
        b.u(parcel, 11, this.f15206j, false);
        b.u(parcel, 12, this.f15207k, false);
        b.u(parcel, 13, this.f15208l, false);
        b.c(parcel, 14, this.f15209m);
        b.u(parcel, 15, this.f15210n, false);
        b.u(parcel, 16, this.f15211o, false);
        b.b(parcel, iA);
    }

    UserAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z11, String str13, String str14) {
        this.f15197a = str;
        this.f15198b = str2;
        this.f15199c = str3;
        this.f15200d = str4;
        this.f15201e = str5;
        this.f15202f = str6;
        this.f15203g = str7;
        this.f15204h = str8;
        this.f15205i = str9;
        this.f15206j = str10;
        this.f15207k = str11;
        this.f15208l = str12;
        this.f15209m = z11;
        this.f15210n = str13;
        this.f15211o = str14;
    }
}
