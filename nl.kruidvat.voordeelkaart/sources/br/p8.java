package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class p8 extends lq.a {
    public static final Parcelable.Creator<p8> CREATOR = new ql();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public tc f11090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ud[] f11093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ra[] f11094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f11095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m5[] f11096g;

    public p8() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 2, this.f11090a, i11, false);
        lq.b.u(parcel, 3, this.f11091b, false);
        lq.b.u(parcel, 4, this.f11092c, false);
        lq.b.x(parcel, 5, this.f11093d, i11, false);
        lq.b.x(parcel, 6, this.f11094e, i11, false);
        lq.b.v(parcel, 7, this.f11095f, false);
        lq.b.x(parcel, 8, this.f11096g, i11, false);
        lq.b.b(parcel, iA);
    }

    public p8(tc tcVar, String str, String str2, ud[] udVarArr, ra[] raVarArr, String[] strArr, m5[] m5VarArr) {
        this.f11090a = tcVar;
        this.f11091b = str;
        this.f11092c = str2;
        this.f11093d = udVarArr;
        this.f11094e = raVarArr;
        this.f11095f = strArr;
        this.f11096g = m5VarArr;
    }
}
