package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import kq.p;
import kr.q;
import lq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class LatLngBounds extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f15849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LatLng f15850b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f15851a = Double.POSITIVE_INFINITY;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f15852b = Double.NEGATIVE_INFINITY;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f15853c = Double.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private double f15854d = Double.NaN;

        @NonNull
        public LatLngBounds a() {
            kq.q.q(!Double.isNaN(this.f15853c), "no included points");
            return new LatLngBounds(new LatLng(this.f15851a, this.f15853c), new LatLng(this.f15852b, this.f15854d));
        }

        @NonNull
        public a b(@NonNull LatLng latLng) {
            kq.q.m(latLng, "point must not be null");
            this.f15851a = Math.min(this.f15851a, latLng.f15847a);
            this.f15852b = Math.max(this.f15852b, latLng.f15847a);
            double d11 = latLng.f15848b;
            if (Double.isNaN(this.f15853c)) {
                this.f15853c = d11;
                this.f15854d = d11;
                return this;
            }
            double d12 = this.f15853c;
            double d13 = this.f15854d;
            if (d12 > d13 ? !(d12 <= d11 || d11 <= d13) : !(d12 <= d11 && d11 <= d13)) {
                Parcelable.Creator<LatLngBounds> creator = LatLngBounds.CREATOR;
                if (((d12 - d11) + 360.0d) % 360.0d < ((d11 - d13) + 360.0d) % 360.0d) {
                    this.f15853c = d11;
                    return this;
                }
                this.f15854d = d11;
            }
            return this;
        }
    }

    public LatLngBounds(@NonNull LatLng latLng, @NonNull LatLng latLng2) {
        kq.q.m(latLng, "southwest must not be null.");
        kq.q.m(latLng2, "northeast must not be null.");
        double d11 = latLng2.f15847a;
        double d12 = latLng.f15847a;
        kq.q.c(d11 >= d12, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d12), Double.valueOf(latLng2.f15847a));
        this.f15849a = latLng;
        this.f15850b = latLng2;
    }

    @NonNull
    public static a f() {
        return new a();
    }

    private final boolean i(double d11) {
        LatLng latLng = this.f15850b;
        double d12 = this.f15849a.f15848b;
        double d13 = latLng.f15848b;
        return d12 <= d13 ? d12 <= d11 && d11 <= d13 : d12 <= d11 || d11 <= d13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f15849a.equals(latLngBounds.f15849a) && this.f15850b.equals(latLngBounds.f15850b);
    }

    public boolean g(@NonNull LatLng latLng) {
        LatLng latLng2 = (LatLng) kq.q.m(latLng, "point must not be null.");
        double d11 = latLng2.f15847a;
        return this.f15849a.f15847a <= d11 && d11 <= this.f15850b.f15847a && i(latLng2.f15848b);
    }

    public int hashCode() {
        return p.b(this.f15849a, this.f15850b);
    }

    @NonNull
    public String toString() {
        return p.c(this).a("southwest", this.f15849a).a("northeast", this.f15850b).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        LatLng latLng = this.f15849a;
        int iA = b.a(parcel);
        b.t(parcel, 2, latLng, i11, false);
        b.t(parcel, 3, this.f15850b, i11, false);
        b.b(parcel, iA);
    }
}
