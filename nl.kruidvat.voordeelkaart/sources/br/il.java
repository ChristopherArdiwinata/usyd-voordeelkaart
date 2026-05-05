package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class il extends lq.a {
    public static final Parcelable.Creator<il> CREATOR = new yl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ml f10836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final nl[] f10839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kl[] f10840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f10841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final fl[] f10842g;

    public il(ml mlVar, String str, String str2, nl[] nlVarArr, kl[] klVarArr, String[] strArr, fl[] flVarArr) {
        this.f10836a = mlVar;
        this.f10837b = str;
        this.f10838c = str2;
        this.f10839d = nlVarArr;
        this.f10840e = klVarArr;
        this.f10841f = strArr;
        this.f10842g = flVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f10836a, i11, false);
        lq.b.u(parcel, 2, this.f10837b, false);
        lq.b.u(parcel, 3, this.f10838c, false);
        lq.b.x(parcel, 4, this.f10839d, i11, false);
        lq.b.x(parcel, 5, this.f10840e, i11, false);
        lq.b.v(parcel, 6, this.f10841f, false);
        lq.b.x(parcel, 7, this.f10842g, i11, false);
        lq.b.b(parcel, iA);
    }
}
