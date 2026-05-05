package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends lq.a {

    @NonNull
    public static final Parcelable.Creator<k> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f74127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f74128b;

    private k() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f74127a);
        lq.b.u(parcel, 3, this.f74128b, false);
        lq.b.b(parcel, iA);
    }

    k(int i11, String str) {
        this.f74127a = i11;
        this.f74128b = str;
    }
}
