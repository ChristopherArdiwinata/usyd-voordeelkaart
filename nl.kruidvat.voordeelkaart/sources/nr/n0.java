package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends lq.a {
    public static final Parcelable.Creator<n0> CREATOR = new o0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f55130a;

    private n0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            return Arrays.equals(this.f55130a, ((n0) obj).f55130a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55130a)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.g(parcel, 1, this.f55130a, false);
        lq.b.b(parcel, iA);
    }

    n0(byte[] bArr) {
        this.f55130a = bArr;
    }
}
