package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends lq.a {
    public static final Parcelable.Creator<c1> CREATOR = new d1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f55084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55085c;

    private c1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c1) {
            c1 c1Var = (c1) obj;
            if (kq.p.a(this.f55083a, c1Var.f55083a) && kq.p.a(Long.valueOf(this.f55084b), Long.valueOf(c1Var.f55084b)) && kq.p.a(this.f55085c, c1Var.f55085c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55083a, Long.valueOf(this.f55084b), this.f55085c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f55083a, false);
        lq.b.r(parcel, 2, this.f55084b);
        lq.b.u(parcel, 3, this.f55085c, false);
        lq.b.b(parcel, iA);
    }

    c1(String str, long j11, String str2) {
        this.f55083a = str;
        this.f55084b = j11;
        this.f55085c = str2;
    }
}
