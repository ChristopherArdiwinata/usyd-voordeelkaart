package tr;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends lq.a {
    public static final Parcelable.Creator<k0> CREATOR = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f74129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Bundle f74130b;

    private k0() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f74129a, false);
        lq.b.e(parcel, 3, this.f74130b, false);
        lq.b.b(parcel, iA);
    }

    k0(String str, Bundle bundle) {
        this.f74129a = str;
        this.f74130b = bundle;
    }
}
