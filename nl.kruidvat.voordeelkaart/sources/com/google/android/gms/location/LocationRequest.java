package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import hr.q;
import hr.r;
import hr.t;
import kq.p;
import lq.b;
import org.checkerframework.dataflow.qual.Pure;
import yq.e0;
import yq.l0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationRequest extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new com.google.android.gms.location.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f15795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f15797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f15799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f15800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f15801k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f15802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final WorkSource f15803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e0 f15804n;

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    private static String a0(long j11) {
        return j11 == Long.MAX_VALUE ? "∞" : l0.a(j11);
    }

    @Pure
    public int A() {
        return this.f15796f;
    }

    @Pure
    public float C() {
        return this.f15797g;
    }

    @Pure
    public long D() {
        return this.f15793c;
    }

    @Pure
    public int H() {
        return this.f15791a;
    }

    @Pure
    public boolean I() {
        long j11 = this.f15794d;
        return j11 > 0 && (j11 >> 1) >= this.f15792b;
    }

    @Pure
    public boolean J() {
        return this.f15791a == 105;
    }

    public boolean K() {
        return this.f15798h;
    }

    @Pure
    public final int L() {
        return this.f15801k;
    }

    @Pure
    public final boolean Q() {
        return this.f15802l;
    }

    @NonNull
    @Pure
    public final WorkSource R() {
        return this.f15803m;
    }

    @Pure
    public final e0 Y() {
        return this.f15804n;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f15791a == locationRequest.f15791a && ((J() || this.f15792b == locationRequest.f15792b) && this.f15793c == locationRequest.f15793c && I() == locationRequest.I() && ((!I() || this.f15794d == locationRequest.f15794d) && this.f15795e == locationRequest.f15795e && this.f15796f == locationRequest.f15796f && this.f15797g == locationRequest.f15797g && this.f15798h == locationRequest.f15798h && this.f15800j == locationRequest.f15800j && this.f15801k == locationRequest.f15801k && this.f15802l == locationRequest.f15802l && this.f15803m.equals(locationRequest.f15803m) && p.a(this.f15804n, locationRequest.f15804n)))) {
                return true;
            }
        }
        return false;
    }

    @Pure
    public long f() {
        return this.f15795e;
    }

    @Pure
    public int g() {
        return this.f15800j;
    }

    public int hashCode() {
        return p.b(Integer.valueOf(this.f15791a), Long.valueOf(this.f15792b), Long.valueOf(this.f15793c), this.f15803m);
    }

    @Pure
    public long i() {
        return this.f15792b;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request[");
        if (J()) {
            sb2.append(q.b(this.f15791a));
            if (this.f15794d > 0) {
                sb2.append("/");
                l0.b(this.f15794d, sb2);
            }
        } else {
            sb2.append("@");
            if (I()) {
                l0.b(this.f15792b, sb2);
                sb2.append("/");
                l0.b(this.f15794d, sb2);
            } else {
                l0.b(this.f15792b, sb2);
            }
            sb2.append(" ");
            sb2.append(q.b(this.f15791a));
        }
        if (J() || this.f15793c != this.f15792b) {
            sb2.append(", minUpdateInterval=");
            sb2.append(a0(this.f15793c));
        }
        if (this.f15797g > 0.0d) {
            sb2.append(", minUpdateDistance=");
            sb2.append(this.f15797g);
        }
        if (!J() ? this.f15799i != this.f15792b : this.f15799i != Long.MAX_VALUE) {
            sb2.append(", maxUpdateAge=");
            sb2.append(a0(this.f15799i));
        }
        if (this.f15795e != Long.MAX_VALUE) {
            sb2.append(", duration=");
            l0.b(this.f15795e, sb2);
        }
        if (this.f15796f != Integer.MAX_VALUE) {
            sb2.append(", maxUpdates=");
            sb2.append(this.f15796f);
        }
        if (this.f15801k != 0) {
            sb2.append(", ");
            sb2.append(r.b(this.f15801k));
        }
        if (this.f15800j != 0) {
            sb2.append(", ");
            sb2.append(t.b(this.f15800j));
        }
        if (this.f15798h) {
            sb2.append(", waitForAccurateLocation");
        }
        if (this.f15802l) {
            sb2.append(", bypass");
        }
        if (!com.google.android.gms.common.util.p.d(this.f15803m)) {
            sb2.append(", ");
            sb2.append(this.f15803m);
        }
        if (this.f15804n != null) {
            sb2.append(", impersonation=");
            sb2.append(this.f15804n);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Pure
    public long w() {
        return this.f15799i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = b.a(parcel);
        b.n(parcel, 1, H());
        b.r(parcel, 2, i());
        b.r(parcel, 3, D());
        b.n(parcel, 6, A());
        b.k(parcel, 7, C());
        b.r(parcel, 8, y());
        b.c(parcel, 9, K());
        b.r(parcel, 10, f());
        b.r(parcel, 11, w());
        b.n(parcel, 12, g());
        b.n(parcel, 13, this.f15801k);
        b.c(parcel, 15, this.f15802l);
        b.t(parcel, 16, this.f15803m, i11, false);
        b.t(parcel, 17, this.f15804n, i11, false);
        b.b(parcel, iA);
    }

    @Pure
    public long y() {
        return this.f15794d;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f15806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f15807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f15808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f15809e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f15810f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f15811g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f15812h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f15813i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f15814j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f15815k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f15816l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private WorkSource f15817m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private e0 f15818n;

        public a(int i11, long j11) {
            this(j11);
            j(i11);
        }

        @NonNull
        public LocationRequest a() {
            int i11 = this.f15805a;
            long j11 = this.f15806b;
            long jMin = this.f15807c;
            if (jMin == -1) {
                jMin = j11;
            } else if (i11 != 105) {
                jMin = Math.min(jMin, j11);
            }
            long jMax = Math.max(this.f15808d, this.f15806b);
            long j12 = this.f15809e;
            int i12 = this.f15810f;
            float f11 = this.f15811g;
            boolean z11 = this.f15812h;
            long j13 = this.f15813i;
            if (j13 == -1) {
                j13 = this.f15806b;
            }
            return new LocationRequest(i11, j11, jMin, jMax, Long.MAX_VALUE, j12, i12, f11, z11, j13, this.f15814j, this.f15815k, this.f15816l, new WorkSource(this.f15817m), this.f15818n);
        }

        @NonNull
        public a b(long j11) {
            kq.q.b(j11 > 0, "durationMillis must be greater than 0");
            this.f15809e = j11;
            return this;
        }

        @NonNull
        public a c(int i11) {
            t.a(i11);
            this.f15814j = i11;
            return this;
        }

        @NonNull
        public a d(long j11) {
            kq.q.b(j11 >= 0, "intervalMillis must be greater than or equal to 0");
            this.f15806b = j11;
            return this;
        }

        @NonNull
        public a e(long j11) {
            boolean z11 = true;
            if (j11 != -1 && j11 < 0) {
                z11 = false;
            }
            kq.q.b(z11, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.f15813i = j11;
            return this;
        }

        @NonNull
        public a f(long j11) {
            kq.q.b(j11 >= 0, "maxUpdateDelayMillis must be greater than or equal to 0");
            this.f15808d = j11;
            return this;
        }

        @NonNull
        public a g(int i11) {
            kq.q.b(i11 > 0, "maxUpdates must be greater than 0");
            this.f15810f = i11;
            return this;
        }

        @NonNull
        public a h(float f11) {
            kq.q.b(f11 >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
            this.f15811g = f11;
            return this;
        }

        @NonNull
        public a i(long j11) {
            boolean z11 = true;
            if (j11 != -1 && j11 < 0) {
                z11 = false;
            }
            kq.q.b(z11, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
            this.f15807c = j11;
            return this;
        }

        @NonNull
        public a j(int i11) {
            q.a(i11);
            this.f15805a = i11;
            return this;
        }

        @NonNull
        public a k(boolean z11) {
            this.f15812h = z11;
            return this;
        }

        @NonNull
        public final a l(int i11) {
            r.a(i11);
            this.f15815k = i11;
            return this;
        }

        @NonNull
        public final a m(boolean z11) {
            this.f15816l = z11;
            return this;
        }

        @NonNull
        public final a n(WorkSource workSource) {
            this.f15817m = workSource;
            return this;
        }

        public a(long j11) {
            this.f15805a = 102;
            this.f15807c = -1L;
            this.f15808d = 0L;
            this.f15809e = Long.MAX_VALUE;
            this.f15810f = Integer.MAX_VALUE;
            this.f15811g = 0.0f;
            this.f15812h = true;
            this.f15813i = -1L;
            this.f15814j = 0;
            this.f15815k = 0;
            this.f15816l = false;
            this.f15817m = null;
            this.f15818n = null;
            d(j11);
        }

        public a(@NonNull LocationRequest locationRequest) {
            this(locationRequest.H(), locationRequest.i());
            i(locationRequest.D());
            f(locationRequest.y());
            b(locationRequest.f());
            g(locationRequest.A());
            h(locationRequest.C());
            k(locationRequest.K());
            e(locationRequest.w());
            c(locationRequest.g());
            int iL = locationRequest.L();
            r.a(iL);
            this.f15815k = iL;
            this.f15816l = locationRequest.Q();
            this.f15817m = locationRequest.R();
            e0 e0VarY = locationRequest.Y();
            boolean z11 = true;
            if (e0VarY != null && e0VarY.zza()) {
                z11 = false;
            }
            kq.q.a(z11);
            this.f15818n = e0VarY;
        }
    }

    LocationRequest(int i11, long j11, long j12, long j13, long j14, long j15, int i12, float f11, boolean z11, long j16, int i13, int i14, boolean z12, WorkSource workSource, e0 e0Var) {
        this.f15791a = i11;
        if (i11 == 105) {
            this.f15792b = Long.MAX_VALUE;
        } else {
            this.f15792b = j11;
        }
        this.f15793c = j12;
        this.f15794d = j13;
        this.f15795e = j14 == Long.MAX_VALUE ? j15 : Math.min(Math.max(1L, j14 - SystemClock.elapsedRealtime()), j15);
        this.f15796f = i12;
        this.f15797g = f11;
        this.f15798h = z11;
        this.f15799i = j16 != -1 ? j16 : j11;
        this.f15800j = i13;
        this.f15801k = i14;
        this.f15802l = z12;
        this.f15803m = workSource;
        this.f15804n = e0Var;
    }
}
