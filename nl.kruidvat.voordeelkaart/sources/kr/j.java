package kr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends lq.a {

    @NonNull
    public static final Parcelable.Creator<j> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f45485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f45486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f45487c;

    public j(@NonNull LatLng latLng, @NonNull String str, @NonNull String str2) {
        this.f45485a = latLng;
        this.f45486b = str;
        this.f45487c = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        LatLng latLng = this.f45485a;
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 2, latLng, i11, false);
        lq.b.u(parcel, 3, this.f45486b, false);
        lq.b.u(parcel, 4, this.f45487c, false);
        lq.b.b(parcel, iA);
    }
}
