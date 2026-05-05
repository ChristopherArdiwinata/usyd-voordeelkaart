package wr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends lq.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f84647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f84648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    f f84649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    g f84650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    g f84651e;

    h(String str, String str2, f fVar, g gVar, g gVar2) {
        this.f84647a = str;
        this.f84648b = str2;
        this.f84649c = fVar;
        this.f84650d = gVar;
        this.f84651e = gVar2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f84647a, false);
        lq.b.u(parcel, 3, this.f84648b, false);
        lq.b.t(parcel, 4, this.f84649c, i11, false);
        lq.b.t(parcel, 5, this.f84650d, i11, false);
        lq.b.t(parcel, 6, this.f84651e, i11, false);
        lq.b.b(parcel, iA);
    }
}
