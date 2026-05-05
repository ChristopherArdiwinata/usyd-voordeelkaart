package wr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends lq.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f84632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f84633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    f f84634c;

    c() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f84632a, false);
        lq.b.t(parcel, 3, this.f84633b, i11, false);
        lq.b.t(parcel, 5, this.f84634c, i11, false);
        lq.b.b(parcel, iA);
    }

    c(String str, d dVar, f fVar) {
        this.f84632a = str;
        this.f84633b = dVar;
        this.f84634c = fVar;
    }
}
