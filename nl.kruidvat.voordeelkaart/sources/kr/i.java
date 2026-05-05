package kr;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class i extends lq.a {

    @NonNull
    public static final Parcelable.Creator<i> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f45467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f45470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f45471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f45472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f45474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f45476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f45477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f45478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f45479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f45480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f45481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f45482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f45483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f45484r;

    public i() {
        this.f45471e = 0.5f;
        this.f45472f = 1.0f;
        this.f45474h = true;
        this.f45475i = false;
        this.f45476j = 0.0f;
        this.f45477k = 0.5f;
        this.f45478l = 0.0f;
        this.f45479m = 1.0f;
        this.f45481o = 0;
    }

    public float A() {
        return this.f45479m;
    }

    public float C() {
        return this.f45471e;
    }

    public float D() {
        return this.f45472f;
    }

    public float H() {
        return this.f45477k;
    }

    public float I() {
        return this.f45478l;
    }

    @NonNull
    public LatLng J() {
        return this.f45467a;
    }

    public float K() {
        return this.f45476j;
    }

    public String L() {
        return this.f45469c;
    }

    public String Q() {
        return this.f45468b;
    }

    public float R() {
        return this.f45480n;
    }

    @NonNull
    public i Y(b bVar) {
        this.f45470d = bVar;
        return this;
    }

    @NonNull
    public i a0(float f11, float f12) {
        this.f45477k = f11;
        this.f45478l = f12;
        return this;
    }

    public boolean b0() {
        return this.f45473g;
    }

    public boolean d0() {
        return this.f45475i;
    }

    public boolean e0() {
        return this.f45474h;
    }

    @NonNull
    public i f(float f11) {
        this.f45479m = f11;
        return this;
    }

    @NonNull
    public i f0(@NonNull LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f45467a = latLng;
        return this;
    }

    @NonNull
    public i g(float f11, float f12) {
        this.f45471e = f11;
        this.f45472f = f12;
        return this;
    }

    @NonNull
    public i g0(float f11) {
        this.f45476j = f11;
        return this;
    }

    @NonNull
    public i i(String str) {
        this.f45484r = str;
        return this;
    }

    @NonNull
    public i j0(String str) {
        this.f45469c = str;
        return this;
    }

    @NonNull
    public i k0(String str) {
        this.f45468b = str;
        return this;
    }

    @NonNull
    public i l0(boolean z11) {
        this.f45474h = z11;
        return this;
    }

    @NonNull
    public i m0(float f11) {
        this.f45480n = f11;
        return this;
    }

    public final int o0() {
        return this.f45483q;
    }

    @NonNull
    public i w(boolean z11) {
        this.f45473g = z11;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 2, J(), i11, false);
        lq.b.u(parcel, 3, Q(), false);
        lq.b.u(parcel, 4, L(), false);
        b bVar = this.f45470d;
        lq.b.m(parcel, 5, bVar == null ? null : bVar.a().asBinder(), false);
        lq.b.k(parcel, 6, C());
        lq.b.k(parcel, 7, D());
        lq.b.c(parcel, 8, b0());
        lq.b.c(parcel, 9, e0());
        lq.b.c(parcel, 10, d0());
        lq.b.k(parcel, 11, K());
        lq.b.k(parcel, 12, H());
        lq.b.k(parcel, 13, I());
        lq.b.k(parcel, 14, A());
        lq.b.k(parcel, 15, R());
        lq.b.n(parcel, 17, this.f45481o);
        lq.b.m(parcel, 18, sq.d.t3(this.f45482p).asBinder(), false);
        lq.b.n(parcel, 19, this.f45483q);
        lq.b.u(parcel, 20, this.f45484r, false);
        lq.b.b(parcel, iA);
    }

    @NonNull
    public i y(boolean z11) {
        this.f45475i = z11;
        return this;
    }

    i(LatLng latLng, String str, String str2, IBinder iBinder, float f11, float f12, boolean z11, boolean z12, boolean z13, float f13, float f14, float f15, float f16, float f17, int i11, IBinder iBinder2, int i12, String str3) {
        this.f45471e = 0.5f;
        this.f45472f = 1.0f;
        this.f45474h = true;
        this.f45475i = false;
        this.f45476j = 0.0f;
        this.f45477k = 0.5f;
        this.f45478l = 0.0f;
        this.f45479m = 1.0f;
        this.f45481o = 0;
        this.f45467a = latLng;
        this.f45468b = str;
        this.f45469c = str2;
        if (iBinder == null) {
            this.f45470d = null;
        } else {
            this.f45470d = new b(b.a.A(iBinder));
        }
        this.f45471e = f11;
        this.f45472f = f12;
        this.f45473g = z11;
        this.f45474h = z12;
        this.f45475i = z13;
        this.f45476j = f13;
        this.f45477k = f14;
        this.f45478l = f15;
        this.f45479m = f16;
        this.f45480n = f17;
        this.f45483q = i12;
        this.f45481o = i11;
        sq.b bVarA = b.a.A(iBinder2);
        this.f45482p = bVarA != null ? (View) sq.d.C(bVarA) : null;
        this.f45484r = str3;
    }
}
