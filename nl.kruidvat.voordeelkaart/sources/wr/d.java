package wr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends lq.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f84635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f84636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f84637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f84638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f84639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f84640f;

    d() {
        this.f84640f = -1;
        this.f84635a = -1;
        this.f84637c = -1.0d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f84635a);
        lq.b.u(parcel, 3, this.f84636b, false);
        lq.b.i(parcel, 4, this.f84637c);
        lq.b.u(parcel, 5, this.f84638d, false);
        lq.b.r(parcel, 6, this.f84639e);
        lq.b.n(parcel, 7, this.f84640f);
        lq.b.b(parcel, iA);
    }

    d(int i11, String str, double d11, String str2, long j11, int i12) {
        this.f84635a = i11;
        this.f84636b = str;
        this.f84637c = d11;
        this.f84638d = str2;
        this.f84639e = j11;
        this.f84640f = i12;
    }
}
