package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends lq.a {
    public static final Parcelable.Creator<w0> CREATOR = new x0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y0 f55176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55178c;

    private w0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            if (kq.p.a(this.f55176a, w0Var.f55176a) && kq.p.a(this.f55177b, w0Var.f55177b) && kq.p.a(this.f55178c, w0Var.f55178c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55176a, this.f55177b, this.f55178c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f55176a, i11, false);
        lq.b.u(parcel, 2, this.f55177b, false);
        lq.b.u(parcel, 3, this.f55178c, false);
        lq.b.b(parcel, iA);
    }

    w0(y0 y0Var, String str, String str2) {
        this.f55176a = y0Var;
        this.f55177b = str;
        this.f55178c = str2;
    }
}
