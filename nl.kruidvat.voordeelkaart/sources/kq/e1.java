package kq;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e1 extends lq.a {
    public static final Parcelable.Creator<e1> CREATOR = new f1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f45340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    hq.c[] f45341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f45342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    f f45343d;

    public e1() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.e(parcel, 1, this.f45340a, false);
        lq.b.x(parcel, 2, this.f45341b, i11, false);
        lq.b.n(parcel, 3, this.f45342c);
        lq.b.t(parcel, 4, this.f45343d, i11, false);
        lq.b.b(parcel, iA);
    }

    e1(Bundle bundle, hq.c[] cVarArr, int i11, f fVar) {
        this.f45340a = bundle;
        this.f45341b = cVarArr;
        this.f45342c = i11;
        this.f45343d = fVar;
    }
}
