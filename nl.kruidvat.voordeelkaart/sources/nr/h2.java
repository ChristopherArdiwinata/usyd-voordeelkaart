package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h2 extends lq.a {
    public static final Parcelable.Creator<h2> CREATOR = new i2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z[] f55104a;

    private h2() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h2) {
            return Arrays.equals(this.f55104a, ((h2) obj).f55104a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55104a)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.x(parcel, 1, this.f55104a, i11, false);
        lq.b.b(parcel, iA);
    }

    h2(z[] zVarArr) {
        this.f55104a = zVarArr;
    }
}
