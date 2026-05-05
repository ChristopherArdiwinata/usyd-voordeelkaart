package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends lq.a {
    public static final Parcelable.Creator<u0> CREATOR = new v0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f55171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w0 f55172c;

    private u0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u0) {
            u0 u0Var = (u0) obj;
            if (kq.p.a(Integer.valueOf(this.f55170a), Integer.valueOf(u0Var.f55170a)) && kq.p.a(this.f55171b, u0Var.f55171b) && kq.p.a(this.f55172c, u0Var.f55172c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55170a), this.f55171b, this.f55172c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55170a);
        lq.b.t(parcel, 2, this.f55171b, i11, false);
        lq.b.t(parcel, 3, this.f55172c, i11, false);
        lq.b.b(parcel, iA);
    }

    u0(int i11, s sVar, w0 w0Var) {
        this.f55170a = i11;
        this.f55171b = sVar;
        this.f55172c = w0Var;
    }
}
