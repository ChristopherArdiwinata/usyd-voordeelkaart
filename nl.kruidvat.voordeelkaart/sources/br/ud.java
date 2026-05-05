package br;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ud extends lq.a {
    public static final Parcelable.Creator<ud> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11229b;

    public ud() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f11228a);
        lq.b.u(parcel, 3, this.f11229b, false);
        lq.b.b(parcel, iA);
    }

    public ud(int i11, String str) {
        this.f11228a = i11;
        this.f11229b = str;
    }
}
