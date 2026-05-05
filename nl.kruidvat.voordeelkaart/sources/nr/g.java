package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends lq.a {
    public static final Parcelable.Creator<g> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l0[] f55099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55100b;

    private g() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (Arrays.equals(this.f55099a, gVar.f55099a) && kq.p.a(Integer.valueOf(this.f55100b), Integer.valueOf(gVar.f55100b))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55099a)), Integer.valueOf(this.f55100b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.x(parcel, 1, this.f55099a, i11, false);
        lq.b.n(parcel, 2, this.f55100b);
        lq.b.b(parcel, iA);
    }

    g(l0[] l0VarArr, int i11) {
        this.f55099a = l0VarArr;
        this.f55100b = i11;
    }
}
