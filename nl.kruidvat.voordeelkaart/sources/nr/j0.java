package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends lq.a {
    public static final Parcelable.Creator<j0> CREATOR = new k0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55111b;

    private j0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            if (kq.p.a(Integer.valueOf(this.f55110a), Integer.valueOf(j0Var.f55110a)) && kq.p.a(this.f55111b, j0Var.f55111b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55110a), this.f55111b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55110a);
        lq.b.u(parcel, 2, this.f55111b, false);
        lq.b.b(parcel, iA);
    }

    j0(int i11, String str) {
        this.f55110a = i11;
        this.f55111b = str;
    }
}
