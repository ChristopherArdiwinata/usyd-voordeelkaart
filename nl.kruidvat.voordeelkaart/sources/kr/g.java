package kr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends lq.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45465a;

    public g(@NonNull String str) {
        kq.q.m(str, "json must not be null");
        this.f45465a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        String str = this.f45465a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, str, false);
        lq.b.b(parcel, iA);
    }
}
