package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends lq.a {
    public static final Parcelable.Creator<s0> CREATOR = new t0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55162b;

    /* synthetic */ s0(r0 r0Var) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s0) {
            s0 s0Var = (s0) obj;
            if (kq.p.a(this.f55161a, s0Var.f55161a) && kq.p.a(this.f55162b, s0Var.f55162b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55161a, this.f55162b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f55161a, false);
        lq.b.u(parcel, 2, this.f55162b, false);
        lq.b.b(parcel, iA);
    }

    s0(String str, String str2) {
        this.f55161a = str;
        this.f55162b = str2;
    }
}
