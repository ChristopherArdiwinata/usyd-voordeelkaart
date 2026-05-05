package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends lq.a {
    public static final Parcelable.Creator<e> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h0[] f55090a;

    private e() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return Arrays.equals(this.f55090a, ((e) obj).f55090a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55090a)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.x(parcel, 2, this.f55090a, i11, false);
        lq.b.b(parcel, iA);
    }

    e(h0[] h0VarArr) {
        this.f55090a = h0VarArr;
    }
}
