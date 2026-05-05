package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f2 extends lq.a {
    public static final Parcelable.Creator<f2> CREATOR = new g2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f55098a;

    private f2() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f2) {
            return kq.p.a(Long.valueOf(this.f55098a), Long.valueOf(((f2) obj).f55098a));
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Long.valueOf(this.f55098a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.r(parcel, 1, this.f55098a);
        lq.b.b(parcel, iA);
    }

    f2(long j11) {
        this.f55098a = j11;
    }
}
