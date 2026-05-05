package tr;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends lq.a {

    @NonNull
    public static final Parcelable.Creator<l> CREATOR = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f74131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Bundle f74132b;

    private l() {
        this.f74132b = new Bundle();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 2, this.f74131a);
        lq.b.e(parcel, 3, this.f74132b, false);
        lq.b.b(parcel, iA);
    }

    l(int i11, Bundle bundle) {
        new Bundle();
        this.f74131a = i11;
        this.f74132b = bundle;
    }
}
