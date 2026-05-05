package wr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends lq.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f84645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f84646b;

    g() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f84645a, false);
        lq.b.u(parcel, 3, this.f84646b, false);
        lq.b.b(parcel, iA);
    }

    public g(@NonNull String str, @NonNull String str2) {
        this.f84645a = str;
        this.f84646b = str2;
    }
}
