package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import ir.k;
import jr.g;
import kq.p;
import lq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class GoogleMapOptions extends lq.a implements ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f15819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f15820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraPosition f15822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f15823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f15824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f15825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f15826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f15827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f15828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f15829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f15830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f15831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Float f15832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Float f15833o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LatLngBounds f15834p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f15835q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f15836r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f15837x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f15838y;

    @NonNull
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new a();
    private static final Integer A = Integer.valueOf(Color.argb(255, 236, 233, 225));

    public GoogleMapOptions() {
        this.f15821c = -1;
        this.f15832n = null;
        this.f15833o = null;
        this.f15834p = null;
        this.f15836r = null;
        this.f15837x = null;
    }

    public static CameraPosition r0(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, k.f40000a);
        int i11 = k.f40006g;
        LatLng latLng = new LatLng(typedArrayObtainAttributes.hasValue(i11) ? typedArrayObtainAttributes.getFloat(i11, 0.0f) : 0.0f, typedArrayObtainAttributes.hasValue(k.f40007h) ? typedArrayObtainAttributes.getFloat(r0, 0.0f) : 0.0f);
        CameraPosition.a aVarF = CameraPosition.f();
        aVarF.c(latLng);
        int i12 = k.f40009j;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            aVarF.e(typedArrayObtainAttributes.getFloat(i12, 0.0f));
        }
        int i13 = k.f40003d;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            aVarF.a(typedArrayObtainAttributes.getFloat(i13, 0.0f));
        }
        int i14 = k.f40008i;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            aVarF.d(typedArrayObtainAttributes.getFloat(i14, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return aVarF.b();
    }

    public static LatLngBounds s0(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, k.f40000a);
        int i11 = k.f40012m;
        Float fValueOf = typedArrayObtainAttributes.hasValue(i11) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i11, 0.0f)) : null;
        int i12 = k.f40013n;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(i12) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i12, 0.0f)) : null;
        int i13 = k.f40010k;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(i13) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i13, 0.0f)) : null;
        int i14 = k.f40011l;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(i14) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i14, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    public static GoogleMapOptions y(Context context, AttributeSet attributeSet) {
        String string;
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, k.f40000a);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        int i11 = k.f40017r;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            googleMapOptions.d0(typedArrayObtainAttributes.getInt(i11, -1));
        }
        int i12 = k.B;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            googleMapOptions.o0(typedArrayObtainAttributes.getBoolean(i12, false));
        }
        int i13 = k.A;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            googleMapOptions.m0(typedArrayObtainAttributes.getBoolean(i13, false));
        }
        int i14 = k.f40018s;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.w(typedArrayObtainAttributes.getBoolean(i14, true));
        }
        int i15 = k.f40020u;
        if (typedArrayObtainAttributes.hasValue(i15)) {
            googleMapOptions.g0(typedArrayObtainAttributes.getBoolean(i15, true));
        }
        int i16 = k.f40022w;
        if (typedArrayObtainAttributes.hasValue(i16)) {
            googleMapOptions.k0(typedArrayObtainAttributes.getBoolean(i16, true));
        }
        int i17 = k.f40021v;
        if (typedArrayObtainAttributes.hasValue(i17)) {
            googleMapOptions.j0(typedArrayObtainAttributes.getBoolean(i17, true));
        }
        int i18 = k.f40023x;
        if (typedArrayObtainAttributes.hasValue(i18)) {
            googleMapOptions.l0(typedArrayObtainAttributes.getBoolean(i18, true));
        }
        int i19 = k.f40025z;
        if (typedArrayObtainAttributes.hasValue(i19)) {
            googleMapOptions.q0(typedArrayObtainAttributes.getBoolean(i19, true));
        }
        int i21 = k.f40024y;
        if (typedArrayObtainAttributes.hasValue(i21)) {
            googleMapOptions.p0(typedArrayObtainAttributes.getBoolean(i21, true));
        }
        int i22 = k.f40014o;
        if (typedArrayObtainAttributes.hasValue(i22)) {
            googleMapOptions.R(typedArrayObtainAttributes.getBoolean(i22, false));
        }
        int i23 = k.f40019t;
        if (typedArrayObtainAttributes.hasValue(i23)) {
            googleMapOptions.b0(typedArrayObtainAttributes.getBoolean(i23, true));
        }
        int i24 = k.f40001b;
        if (typedArrayObtainAttributes.hasValue(i24)) {
            googleMapOptions.f(typedArrayObtainAttributes.getBoolean(i24, false));
        }
        int i25 = k.f40005f;
        if (typedArrayObtainAttributes.hasValue(i25)) {
            googleMapOptions.f0(typedArrayObtainAttributes.getFloat(i25, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(i25)) {
            googleMapOptions.e0(typedArrayObtainAttributes.getFloat(k.f40004e, Float.POSITIVE_INFINITY));
        }
        int i26 = k.f40002c;
        if (typedArrayObtainAttributes.hasValue(i26)) {
            googleMapOptions.g(Integer.valueOf(typedArrayObtainAttributes.getColor(i26, A.intValue())));
        }
        int i27 = k.f40016q;
        if (typedArrayObtainAttributes.hasValue(i27) && (string = typedArrayObtainAttributes.getString(i27)) != null && !string.isEmpty()) {
            googleMapOptions.a0(string);
        }
        int i28 = k.f40015p;
        if (typedArrayObtainAttributes.hasValue(i28)) {
            googleMapOptions.Y(typedArrayObtainAttributes.getInt(i28, 0));
        }
        googleMapOptions.Q(s0(context, attributeSet));
        googleMapOptions.i(r0(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public Integer A() {
        return this.f15836r;
    }

    public CameraPosition C() {
        return this.f15822d;
    }

    public LatLngBounds D() {
        return this.f15834p;
    }

    public int H() {
        return this.f15838y;
    }

    public String I() {
        return this.f15837x;
    }

    public int J() {
        return this.f15821c;
    }

    public Float K() {
        return this.f15833o;
    }

    public Float L() {
        return this.f15832n;
    }

    @NonNull
    public GoogleMapOptions Q(LatLngBounds latLngBounds) {
        this.f15834p = latLngBounds;
        return this;
    }

    @NonNull
    public GoogleMapOptions R(boolean z11) {
        this.f15829k = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions Y(int i11) {
        this.f15838y = i11;
        return this;
    }

    @NonNull
    public GoogleMapOptions a0(@NonNull String str) {
        this.f15837x = str;
        return this;
    }

    @NonNull
    public GoogleMapOptions b0(boolean z11) {
        this.f15830l = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions d0(int i11) {
        this.f15821c = i11;
        return this;
    }

    @NonNull
    public GoogleMapOptions e0(float f11) {
        this.f15833o = Float.valueOf(f11);
        return this;
    }

    @NonNull
    public GoogleMapOptions f(boolean z11) {
        this.f15831m = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions f0(float f11) {
        this.f15832n = Float.valueOf(f11);
        return this;
    }

    @NonNull
    public GoogleMapOptions g(Integer num) {
        this.f15836r = num;
        return this;
    }

    @NonNull
    public GoogleMapOptions g0(boolean z11) {
        this.f15828j = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions i(CameraPosition cameraPosition) {
        this.f15822d = cameraPosition;
        return this;
    }

    @NonNull
    public GoogleMapOptions j0(boolean z11) {
        this.f15825g = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions k0(boolean z11) {
        this.f15835q = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions l0(boolean z11) {
        this.f15827i = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions m0(boolean z11) {
        this.f15820b = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions o0(boolean z11) {
        this.f15819a = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions p0(boolean z11) {
        this.f15823e = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public GoogleMapOptions q0(boolean z11) {
        this.f15826h = Boolean.valueOf(z11);
        return this;
    }

    @NonNull
    public String toString() {
        return p.c(this).a("MapType", Integer.valueOf(this.f15821c)).a("LiteMode", this.f15829k).a("Camera", this.f15822d).a("CompassEnabled", this.f15824f).a("ZoomControlsEnabled", this.f15823e).a("ScrollGesturesEnabled", this.f15825g).a("ZoomGesturesEnabled", this.f15826h).a("TiltGesturesEnabled", this.f15827i).a("RotateGesturesEnabled", this.f15828j).a("ScrollGesturesEnabledDuringRotateOrZoom", this.f15835q).a("MapToolbarEnabled", this.f15830l).a("AmbientEnabled", this.f15831m).a("MinZoomPreference", this.f15832n).a("MaxZoomPreference", this.f15833o).a("BackgroundColor", this.f15836r).a("LatLngBoundsForCameraTarget", this.f15834p).a("ZOrderOnTop", this.f15819a).a("UseViewLifecycleInFragment", this.f15820b).a("mapColorScheme", Integer.valueOf(this.f15838y)).toString();
    }

    @NonNull
    public GoogleMapOptions w(boolean z11) {
        this.f15824f = Boolean.valueOf(z11);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = b.a(parcel);
        b.f(parcel, 2, g.a(this.f15819a));
        b.f(parcel, 3, g.a(this.f15820b));
        b.n(parcel, 4, J());
        b.t(parcel, 5, C(), i11, false);
        b.f(parcel, 6, g.a(this.f15823e));
        b.f(parcel, 7, g.a(this.f15824f));
        b.f(parcel, 8, g.a(this.f15825g));
        b.f(parcel, 9, g.a(this.f15826h));
        b.f(parcel, 10, g.a(this.f15827i));
        b.f(parcel, 11, g.a(this.f15828j));
        b.f(parcel, 12, g.a(this.f15829k));
        b.f(parcel, 14, g.a(this.f15830l));
        b.f(parcel, 15, g.a(this.f15831m));
        b.l(parcel, 16, L(), false);
        b.l(parcel, 17, K(), false);
        b.t(parcel, 18, D(), i11, false);
        b.f(parcel, 19, g.a(this.f15835q));
        b.q(parcel, 20, A(), false);
        b.u(parcel, 21, I(), false);
        b.n(parcel, 23, H());
        b.b(parcel, iA);
    }

    GoogleMapOptions(byte b11, byte b12, int i11, CameraPosition cameraPosition, byte b13, byte b14, byte b15, byte b16, byte b17, byte b18, byte b19, byte b21, byte b22, Float f11, Float f12, LatLngBounds latLngBounds, byte b23, Integer num, String str, int i12) {
        this.f15821c = -1;
        this.f15832n = null;
        this.f15833o = null;
        this.f15834p = null;
        this.f15836r = null;
        this.f15837x = null;
        this.f15819a = g.b(b11);
        this.f15820b = g.b(b12);
        this.f15821c = i11;
        this.f15822d = cameraPosition;
        this.f15823e = g.b(b13);
        this.f15824f = g.b(b14);
        this.f15825g = g.b(b15);
        this.f15826h = g.b(b16);
        this.f15827i = g.b(b17);
        this.f15828j = g.b(b18);
        this.f15829k = g.b(b19);
        this.f15830l = g.b(b21);
        this.f15831m = g.b(b22);
        this.f15832n = f11;
        this.f15833o = f12;
        this.f15834p = latLngBounds;
        this.f15835q = g.b(b23);
        this.f15836r = num;
        this.f15837x = str;
        this.f15838y = i12;
    }
}
