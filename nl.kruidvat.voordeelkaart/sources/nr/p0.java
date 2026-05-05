package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends lq.a {
    public static final Parcelable.Creator<p0> CREATOR = new p1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55146d;

    private p0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p0) {
            p0 p0Var = (p0) obj;
            if (kq.p.a(Integer.valueOf(this.f55143a), Integer.valueOf(p0Var.f55143a)) && kq.p.a(this.f55144b, p0Var.f55144b) && kq.p.a(Boolean.valueOf(this.f55145c), Boolean.valueOf(p0Var.f55145c)) && kq.p.a(this.f55146d, p0Var.f55146d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55143a), this.f55144b, Boolean.valueOf(this.f55145c), this.f55146d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55143a);
        lq.b.u(parcel, 2, this.f55144b, false);
        lq.b.c(parcel, 3, this.f55145c);
        lq.b.u(parcel, 4, this.f55146d, false);
        lq.b.b(parcel, iA);
    }

    p0(int i11, String str, boolean z11, String str2) {
        this.f55143a = i11;
        this.f55144b = str;
        this.f55145c = z11;
        this.f55146d = str2;
    }
}
