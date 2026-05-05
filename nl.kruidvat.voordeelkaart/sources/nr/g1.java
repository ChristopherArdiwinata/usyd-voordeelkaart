package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g1 extends lq.a {
    public static final Parcelable.Creator<g1> CREATOR = new h1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f55101a;

    private g1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g1) {
            return kq.p.a(Boolean.valueOf(this.f55101a), Boolean.valueOf(((g1) obj).f55101a));
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Boolean.valueOf(this.f55101a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.c(parcel, 1, this.f55101a);
        lq.b.b(parcel, iA);
    }

    g1(boolean z11) {
        this.f55101a = z11;
    }
}
