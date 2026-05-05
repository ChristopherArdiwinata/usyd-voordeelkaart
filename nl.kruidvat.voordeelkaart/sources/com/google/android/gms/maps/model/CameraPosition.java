package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import kq.p;
import kq.q;
import kr.n;
import lq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class CameraPosition extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<CameraPosition> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f15839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f15840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f15842d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLng f15843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f15844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f15845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f15846d;

        @NonNull
        public a a(float f11) {
            this.f15846d = f11;
            return this;
        }

        @NonNull
        public CameraPosition b() {
            return new CameraPosition(this.f15843a, this.f15844b, this.f15845c, this.f15846d);
        }

        @NonNull
        public a c(@NonNull LatLng latLng) {
            this.f15843a = (LatLng) q.m(latLng, "location must not be null.");
            return this;
        }

        @NonNull
        public a d(float f11) {
            this.f15845c = f11;
            return this;
        }

        @NonNull
        public a e(float f11) {
            this.f15844b = f11;
            return this;
        }
    }

    public CameraPosition(@NonNull LatLng latLng, float f11, float f12, float f13) {
        q.m(latLng, "camera target must not be null.");
        boolean z11 = false;
        if (f12 >= 0.0f && f12 <= 90.0f) {
            z11 = true;
        }
        q.c(z11, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f12));
        this.f15839a = latLng;
        this.f15840b = f11;
        this.f15841c = f12 + 0.0f;
        this.f15842d = (((double) f13) <= 0.0d ? (f13 % 360.0f) + 360.0f : f13) % 360.0f;
    }

    @NonNull
    public static a f() {
        return new a();
    }

    @NonNull
    public static final CameraPosition g(@NonNull LatLng latLng, float f11) {
        return new CameraPosition(latLng, f11, 0.0f, 0.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f15839a.equals(cameraPosition.f15839a) && Float.floatToIntBits(this.f15840b) == Float.floatToIntBits(cameraPosition.f15840b) && Float.floatToIntBits(this.f15841c) == Float.floatToIntBits(cameraPosition.f15841c) && Float.floatToIntBits(this.f15842d) == Float.floatToIntBits(cameraPosition.f15842d);
    }

    public int hashCode() {
        return p.b(this.f15839a, Float.valueOf(this.f15840b), Float.valueOf(this.f15841c), Float.valueOf(this.f15842d));
    }

    @NonNull
    public String toString() {
        return p.c(this).a("target", this.f15839a).a("zoom", Float.valueOf(this.f15840b)).a("tilt", Float.valueOf(this.f15841c)).a("bearing", Float.valueOf(this.f15842d)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        LatLng latLng = this.f15839a;
        int iA = b.a(parcel);
        b.t(parcel, 2, latLng, i11, false);
        b.k(parcel, 3, this.f15840b);
        b.k(parcel, 4, this.f15841c);
        b.k(parcel, 5, this.f15842d);
        b.b(parcel, iA);
    }
}
