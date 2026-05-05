package wr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends lq.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f84627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f84628b;

    public a(@NonNull String str, @NonNull String str2) {
        this.f84627a = str;
        this.f84628b = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f84627a, false);
        lq.b.u(parcel, 3, this.f84628b, false);
        lq.b.b(parcel, iA);
    }
}
