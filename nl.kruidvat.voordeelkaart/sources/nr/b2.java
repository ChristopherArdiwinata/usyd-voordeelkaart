package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b2 extends lq.a {
    public static final Parcelable.Creator<b2> CREATOR = new c2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f55082a;

    private b2() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b2) {
            return Arrays.equals(this.f55082a, ((b2) obj).f55082a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55082a)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.g(parcel, 1, this.f55082a, false);
        lq.b.b(parcel, iA);
    }

    b2(byte[] bArr) {
        this.f55082a = bArr;
    }
}
