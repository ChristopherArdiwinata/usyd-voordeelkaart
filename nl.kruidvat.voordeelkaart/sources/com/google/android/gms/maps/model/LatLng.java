package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import kr.r;
import lq.a;
import lq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class LatLng extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LatLng> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f15847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f15848b;

    public LatLng(double d11, double d12) {
        if (d12 < -180.0d || d12 >= 180.0d) {
            this.f15848b = ((((d12 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.f15848b = d12;
        }
        this.f15847a = Math.max(-90.0d, Math.min(90.0d, d11));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.f15847a) == Double.doubleToLongBits(latLng.f15847a) && Double.doubleToLongBits(this.f15848b) == Double.doubleToLongBits(latLng.f15848b);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f15847a);
        long j11 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f15848b);
        return ((((int) j11) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    @NonNull
    public String toString() {
        return "lat/lng: (" + this.f15847a + "," + this.f15848b + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        double d11 = this.f15847a;
        int iA = b.a(parcel);
        b.i(parcel, 2, d11);
        b.i(parcel, 3, this.f15848b);
        b.b(parcel, iA);
    }
}
