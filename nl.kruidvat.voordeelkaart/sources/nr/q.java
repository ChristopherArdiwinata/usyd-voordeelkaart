package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends lq.a {
    public static final Parcelable.Creator<q> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f55147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f55148b;

    private q() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (kq.p.a(Boolean.valueOf(this.f55147a), Boolean.valueOf(qVar.f55147a)) && Arrays.equals(this.f55148b, qVar.f55148b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Boolean.valueOf(this.f55147a), Integer.valueOf(Arrays.hashCode(this.f55148b)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.c(parcel, 1, this.f55147a);
        lq.b.o(parcel, 2, this.f55148b, false);
        lq.b.b(parcel, iA);
    }

    q(boolean z11, int[] iArr) {
        this.f55147a = z11;
        this.f55148b = iArr;
    }
}
