package wr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends lq.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f84643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f84644b;

    f() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.r(parcel, 2, this.f84643a);
        lq.b.r(parcel, 3, this.f84644b);
        lq.b.b(parcel, iA);
    }

    public f(long j11, long j12) {
        this.f84643a = j11;
        this.f84644b = j12;
    }
}
