package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ra extends lq.a {
    public static final Parcelable.Creator<ra> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11158d;

    public ra() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f11155a);
        lq.b.u(parcel, 3, this.f11156b, false);
        lq.b.u(parcel, 4, this.f11157c, false);
        lq.b.u(parcel, 5, this.f11158d, false);
        lq.b.b(parcel, iA);
    }

    public ra(int i11, String str, String str2, String str3) {
        this.f11155a = i11;
        this.f11156b = str;
        this.f11157c = str2;
        this.f11158d = str3;
    }
}
