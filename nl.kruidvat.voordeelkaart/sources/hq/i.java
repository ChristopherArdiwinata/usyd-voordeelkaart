package hq;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends lq.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f35649e;

    i(boolean z11, String str, int i11, int i12, long j11) {
        this.f35645a = z11;
        this.f35646b = str;
        this.f35647c = k.a(i11) - 1;
        this.f35648d = h.a(i12) - 1;
        this.f35649e = j11;
    }

    public final String f() {
        return this.f35646b;
    }

    public final long g() {
        return this.f35649e;
    }

    public final int i() {
        return k.a(this.f35647c);
    }

    public final int w() {
        return h.a(this.f35648d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.c(parcel, 1, this.f35645a);
        lq.b.u(parcel, 2, this.f35646b, false);
        lq.b.n(parcel, 3, this.f35647c);
        lq.b.n(parcel, 4, this.f35648d);
        lq.b.r(parcel, 5, this.f35649e);
        lq.b.b(parcel, iA);
    }

    public final boolean zza() {
        return this.f35645a;
    }
}
