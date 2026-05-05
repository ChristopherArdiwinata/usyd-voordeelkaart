package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e1 extends lq.a {
    public static final Parcelable.Creator<e1> CREATOR = new f1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1[] f55092b;

    private e1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e1) {
            e1 e1Var = (e1) obj;
            if (kq.p.a(Integer.valueOf(this.f55091a), Integer.valueOf(e1Var.f55091a)) && Arrays.equals(this.f55092b, e1Var.f55092b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55091a), Integer.valueOf(Arrays.hashCode(this.f55092b)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55091a);
        lq.b.x(parcel, 2, this.f55092b, i11, false);
        lq.b.b(parcel, iA);
    }

    e1(int i11, c1[] c1VarArr) {
        this.f55091a = i11;
        this.f55092b = c1VarArr;
    }
}
