package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends lq.a {
    public static final Parcelable.Creator<y0> CREATOR = new z0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55184a;

    private y0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y0) {
            return kq.p.a(Integer.valueOf(this.f55184a), Integer.valueOf(((y0) obj).f55184a));
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55184a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55184a);
        lq.b.b(parcel, iA);
    }

    y0(int i11) {
        this.f55184a = i11;
    }
}
