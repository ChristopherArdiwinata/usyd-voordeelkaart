package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class tc extends lq.a {
    public static final Parcelable.Creator<tc> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11211g;

    public tc() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f11205a, false);
        lq.b.u(parcel, 3, this.f11206b, false);
        lq.b.u(parcel, 4, this.f11207c, false);
        lq.b.u(parcel, 5, this.f11208d, false);
        lq.b.u(parcel, 6, this.f11209e, false);
        lq.b.u(parcel, 7, this.f11210f, false);
        lq.b.u(parcel, 8, this.f11211g, false);
        lq.b.b(parcel, iA);
    }

    public tc(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f11205a = str;
        this.f11206b = str2;
        this.f11207c = str3;
        this.f11208d = str4;
        this.f11209e = str5;
        this.f11210f = str6;
        this.f11211g = str7;
    }
}
