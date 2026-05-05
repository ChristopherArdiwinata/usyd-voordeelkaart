package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x1 extends lq.a {
    public static final Parcelable.Creator<x1> CREATOR = new y1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55183a;

    private x1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x1) {
            return kq.p.a(Integer.valueOf(this.f55183a), Integer.valueOf(((x1) obj).f55183a));
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55183a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55183a);
        lq.b.b(parcel, iA);
    }

    x1(int i11) {
        this.f55183a = i11;
    }
}
