package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i1 extends lq.a {
    public static final Parcelable.Creator<i1> CREATOR = new j1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f55108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f55109b;

    private i1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i1) {
            i1 i1Var = (i1) obj;
            if (kq.p.a(Boolean.valueOf(this.f55108a), Boolean.valueOf(i1Var.f55108a)) && Arrays.equals(this.f55109b, i1Var.f55109b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Boolean.valueOf(this.f55108a), Integer.valueOf(Arrays.hashCode(this.f55109b)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.c(parcel, 1, this.f55108a);
        lq.b.g(parcel, 2, this.f55109b, false);
        lq.b.b(parcel, iA);
    }

    i1(boolean z11, byte[] bArr) {
        this.f55108a = z11;
        this.f55109b = bArr;
    }
}
