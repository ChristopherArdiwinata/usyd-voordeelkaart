package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends lq.a {

    @NonNull
    public static final Parcelable.Creator<u> CREATOR = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f74157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f74158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f74159c;

    private u() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f74157a);
        lq.b.u(parcel, 2, this.f74158b, false);
        lq.b.u(parcel, 3, this.f74159c, false);
        lq.b.b(parcel, iA);
    }

    public u(int i11, @NonNull String str, @NonNull String str2) {
        this.f74157a = i11;
        this.f74158b = str;
        this.f74159c = str2;
    }
}
