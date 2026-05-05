package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends lq.a {
    public static final Parcelable.Creator<m> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m1[] f55127a;

    private m() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return Arrays.equals(this.f55127a, ((m) obj).f55127a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55127a)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.x(parcel, 1, this.f55127a, i11, false);
        lq.b.b(parcel, iA);
    }

    m(m1[] m1VarArr) {
        this.f55127a = m1VarArr;
    }
}
