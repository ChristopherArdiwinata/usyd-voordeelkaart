package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ve extends lq.a {
    public static final Parcelable.Creator<ve> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11256b;

    public ve() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f11255a, false);
        lq.b.u(parcel, 3, this.f11256b, false);
        lq.b.b(parcel, iA);
    }

    public ve(String str, String str2) {
        this.f11255a = str;
        this.f11256b = str2;
    }
}
