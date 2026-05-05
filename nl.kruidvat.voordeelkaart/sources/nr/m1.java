package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m1 extends lq.a {
    public static final Parcelable.Creator<m1> CREATOR = new n1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f55128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f55129b;

    private m1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m1) {
            m1 m1Var = (m1) obj;
            if (Arrays.equals(this.f55128a, m1Var.f55128a) && kq.p.a(Long.valueOf(this.f55129b), Long.valueOf(m1Var.f55129b))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55128a)), Long.valueOf(this.f55129b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.g(parcel, 1, this.f55128a, false);
        lq.b.r(parcel, 2, this.f55129b);
        lq.b.b(parcel, iA);
    }

    m1(byte[] bArr, long j11) {
        this.f55128a = bArr;
        this.f55129b = j11;
    }
}
