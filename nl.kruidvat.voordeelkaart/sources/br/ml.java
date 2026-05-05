package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ml extends lq.a {
    public static final Parcelable.Creator<ml> CREATOR = new gm();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f11017g;

    public ml(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f11011a = str;
        this.f11012b = str2;
        this.f11013c = str3;
        this.f11014d = str4;
        this.f11015e = str5;
        this.f11016f = str6;
        this.f11017g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f11011a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        lq.b.u(parcel, 2, this.f11012b, false);
        lq.b.u(parcel, 3, this.f11013c, false);
        lq.b.u(parcel, 4, this.f11014d, false);
        lq.b.u(parcel, 5, this.f11015e, false);
        lq.b.u(parcel, 6, this.f11016f, false);
        lq.b.u(parcel, 7, this.f11017g, false);
        lq.b.b(parcel, iA);
    }
}
