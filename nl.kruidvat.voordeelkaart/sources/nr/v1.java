package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v1 extends lq.a {
    public static final Parcelable.Creator<v1> CREATOR = new w1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private x1 f55173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a1 f55174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u0 f55175c;

    private v1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v1) {
            v1 v1Var = (v1) obj;
            if (kq.p.a(this.f55173a, v1Var.f55173a) && kq.p.a(this.f55174b, v1Var.f55174b) && kq.p.a(this.f55175c, v1Var.f55175c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55173a, this.f55174b, this.f55175c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f55173a, i11, false);
        lq.b.t(parcel, 2, this.f55174b, i11, false);
        lq.b.t(parcel, 3, this.f55175c, i11, false);
        lq.b.b(parcel, iA);
    }

    v1(x1 x1Var, a1 a1Var, u0 u0Var) {
        this.f55173a = x1Var;
        this.f55174b = a1Var;
        this.f55175c = u0Var;
    }
}
