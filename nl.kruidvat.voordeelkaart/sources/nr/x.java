package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends lq.a {
    public static final Parcelable.Creator<x> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p0 f55182d;

    private x() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (kq.p.a(this.f55179a, xVar.f55179a) && kq.p.a(this.f55180b, xVar.f55180b) && kq.p.a(this.f55181c, xVar.f55181c) && kq.p.a(this.f55182d, xVar.f55182d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55179a, this.f55180b, this.f55181c, this.f55182d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f55179a, false);
        lq.b.u(parcel, 2, this.f55180b, false);
        lq.b.u(parcel, 3, this.f55181c, false);
        lq.b.t(parcel, 4, this.f55182d, i11, false);
        lq.b.b(parcel, iA);
    }

    x(String str, String str2, String str3, p0 p0Var) {
        this.f55179a = str;
        this.f55180b = str2;
        this.f55181c = str3;
        this.f55182d = p0Var;
    }
}
