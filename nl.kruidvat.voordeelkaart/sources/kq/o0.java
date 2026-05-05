package kq;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import kq.k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends lq.a {
    public static final Parcelable.Creator<o0> CREATOR = new p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f45425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final IBinder f45426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConnectionResult f45427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f45428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f45429e;

    o0(int i11, IBinder iBinder, ConnectionResult connectionResult, boolean z11, boolean z12) {
        this.f45425a = i11;
        this.f45426b = iBinder;
        this.f45427c = connectionResult;
        this.f45428d = z11;
        this.f45429e = z12;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f45427c.equals(o0Var.f45427c) && p.a(f(), o0Var.f());
    }

    public final k f() {
        IBinder iBinder = this.f45426b;
        if (iBinder == null) {
            return null;
        }
        return k.a.A(iBinder);
    }

    public final ConnectionResult g() {
        return this.f45427c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f45425a);
        lq.b.m(parcel, 2, this.f45426b, false);
        lq.b.t(parcel, 3, this.f45427c, i11, false);
        lq.b.c(parcel, 4, this.f45428d);
        lq.b.c(parcel, 5, this.f45429e);
        lq.b.b(parcel, iA);
    }
}
