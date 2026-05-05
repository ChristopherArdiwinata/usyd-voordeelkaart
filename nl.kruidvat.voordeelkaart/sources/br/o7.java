package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class o7 extends lq.a {
    public static final Parcelable.Creator<o7> CREATOR = new yk();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n6 f11060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n6 f11061g;

    public o7() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f11055a, false);
        lq.b.u(parcel, 3, this.f11056b, false);
        lq.b.u(parcel, 4, this.f11057c, false);
        lq.b.u(parcel, 5, this.f11058d, false);
        lq.b.u(parcel, 6, this.f11059e, false);
        lq.b.t(parcel, 7, this.f11060f, i11, false);
        lq.b.t(parcel, 8, this.f11061g, i11, false);
        lq.b.b(parcel, iA);
    }

    public o7(String str, String str2, String str3, String str4, String str5, n6 n6Var, n6 n6Var2) {
        this.f11055a = str;
        this.f11056b = str2;
        this.f11057c = str3;
        this.f11058d = str4;
        this.f11059e = str5;
        this.f11060f = n6Var;
        this.f11061g = n6Var2;
    }
}
