package hr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import org.checkerframework.dataflow.qual.Pure;
import yq.e0;
import yq.l0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends lq.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e0 f35653d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f35654a = Long.MAX_VALUE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f35655b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f35656c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e0 f35657d = null;

        @NonNull
        public d a() {
            return new d(this.f35654a, this.f35655b, this.f35656c, this.f35657d);
        }
    }

    d(long j11, int i11, boolean z11, e0 e0Var) {
        this.f35650a = j11;
        this.f35651b = i11;
        this.f35652c = z11;
        this.f35653d = e0Var;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f35650a == dVar.f35650a && this.f35651b == dVar.f35651b && this.f35652c == dVar.f35652c && kq.p.a(this.f35653d, dVar.f35653d);
    }

    @Pure
    public int f() {
        return this.f35651b;
    }

    @Pure
    public long g() {
        return this.f35650a;
    }

    public int hashCode() {
        return kq.p.b(Long.valueOf(this.f35650a), Integer.valueOf(this.f35651b), Boolean.valueOf(this.f35652c));
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LastLocationRequest[");
        if (this.f35650a != Long.MAX_VALUE) {
            sb2.append("maxAge=");
            l0.b(this.f35650a, sb2);
        }
        if (this.f35651b != 0) {
            sb2.append(", ");
            sb2.append(t.b(this.f35651b));
        }
        if (this.f35652c) {
            sb2.append(", bypass");
        }
        if (this.f35653d != null) {
            sb2.append(", impersonation=");
            sb2.append(this.f35653d);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.r(parcel, 1, g());
        lq.b.n(parcel, 2, f());
        lq.b.c(parcel, 3, this.f35652c);
        lq.b.t(parcel, 5, this.f35653d, i11, false);
        lq.b.b(parcel, iA);
    }
}
