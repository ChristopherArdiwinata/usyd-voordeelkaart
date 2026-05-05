package kr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends lq.a {

    @NonNull
    public static final Parcelable.Creator<m> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f45490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LatLng f45491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LatLng f45492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LatLng f45493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LatLngBounds f45494e;

    public m(@NonNull LatLng latLng, @NonNull LatLng latLng2, @NonNull LatLng latLng3, @NonNull LatLng latLng4, @NonNull LatLngBounds latLngBounds) {
        this.f45490a = latLng;
        this.f45491b = latLng2;
        this.f45492c = latLng3;
        this.f45493d = latLng4;
        this.f45494e = latLngBounds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f45490a.equals(mVar.f45490a) && this.f45491b.equals(mVar.f45491b) && this.f45492c.equals(mVar.f45492c) && this.f45493d.equals(mVar.f45493d) && this.f45494e.equals(mVar.f45494e);
    }

    public int hashCode() {
        return kq.p.b(this.f45490a, this.f45491b, this.f45492c, this.f45493d, this.f45494e);
    }

    @NonNull
    public String toString() {
        return kq.p.c(this).a("nearLeft", this.f45490a).a("nearRight", this.f45491b).a("farLeft", this.f45492c).a("farRight", this.f45493d).a("latLngBounds", this.f45494e).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        LatLng latLng = this.f45490a;
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 2, latLng, i11, false);
        lq.b.t(parcel, 3, this.f45491b, i11, false);
        lq.b.t(parcel, 4, this.f45492c, i11, false);
        lq.b.t(parcel, 5, this.f45493d, i11, false);
        lq.b.t(parcel, 6, this.f45494e, i11, false);
        lq.b.b(parcel, iA);
    }
}
