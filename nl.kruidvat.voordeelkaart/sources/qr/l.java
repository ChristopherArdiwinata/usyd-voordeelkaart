package qr;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import kq.o0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends lq.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f63601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectionResult f63602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0 f63603c;

    l(int i11, ConnectionResult connectionResult, o0 o0Var) {
        this.f63601a = i11;
        this.f63602b = connectionResult;
        this.f63603c = o0Var;
    }

    public final ConnectionResult f() {
        return this.f63602b;
    }

    public final o0 g() {
        return this.f63603c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f63601a);
        lq.b.t(parcel, 2, this.f63602b, i11, false);
        lq.b.t(parcel, 3, this.f63603c, i11, false);
        lq.b.b(parcel, iA);
    }
}
