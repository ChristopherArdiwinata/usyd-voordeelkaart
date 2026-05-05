package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class hl extends lq.a {
    public static final Parcelable.Creator<hl> CREATOR = new xl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final gl f10817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final gl f10818g;

    public hl(String str, String str2, String str3, String str4, String str5, gl glVar, gl glVar2) {
        this.f10812a = str;
        this.f10813b = str2;
        this.f10814c = str3;
        this.f10815d = str4;
        this.f10816e = str5;
        this.f10817f = glVar;
        this.f10818g = glVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f10812a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        lq.b.u(parcel, 2, this.f10813b, false);
        lq.b.u(parcel, 3, this.f10814c, false);
        lq.b.u(parcel, 4, this.f10815d, false);
        lq.b.u(parcel, 5, this.f10816e, false);
        lq.b.t(parcel, 6, this.f10817f, i11, false);
        lq.b.t(parcel, 7, this.f10818g, i11, false);
        lq.b.b(parcel, iA);
    }
}
