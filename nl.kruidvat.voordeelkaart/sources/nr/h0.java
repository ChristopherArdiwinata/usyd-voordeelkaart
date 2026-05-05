package nr;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends lq.a {
    public static final Parcelable.Creator<h0> CREATOR = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j0 f55102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f55103b;

    private h0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (kq.p.a(this.f55102a, h0Var.f55102a) && kq.p.a(this.f55103b, h0Var.f55103b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55102a, this.f55103b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f55102a, i11, false);
        lq.b.t(parcel, 2, this.f55103b, i11, false);
        lq.b.b(parcel, iA);
    }

    h0(j0 j0Var, Bitmap bitmap) {
        this.f55102a = j0Var;
        this.f55103b = bitmap;
    }
}
