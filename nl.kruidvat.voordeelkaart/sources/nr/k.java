package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends lq.a {
    public static final Parcelable.Creator<k> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e1 f55112a;

    private k() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return kq.p.a(this.f55112a, ((k) obj).f55112a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55112a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f55112a, i11, false);
        lq.b.b(parcel, iA);
    }

    k(e1 e1Var) {
        this.f55112a = e1Var;
    }
}
