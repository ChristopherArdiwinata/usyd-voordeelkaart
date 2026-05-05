package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t1 extends lq.a {
    public static final Parcelable.Creator<t1> CREATOR = new u1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k1 f55167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x f55168f;

    private t1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t1) {
            t1 t1Var = (t1) obj;
            if (kq.p.a(Integer.valueOf(this.f55163a), Integer.valueOf(t1Var.f55163a)) && kq.p.a(Boolean.valueOf(this.f55164b), Boolean.valueOf(t1Var.f55164b)) && kq.p.a(this.f55165c, t1Var.f55165c) && kq.p.a(this.f55166d, t1Var.f55166d) && kq.p.a(this.f55167e, t1Var.f55167e) && kq.p.a(this.f55168f, t1Var.f55168f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55163a), Boolean.valueOf(this.f55164b), this.f55165c, this.f55166d, this.f55167e, this.f55168f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55163a);
        lq.b.c(parcel, 2, this.f55164b);
        lq.b.u(parcel, 3, this.f55165c, false);
        lq.b.u(parcel, 4, this.f55166d, false);
        lq.b.t(parcel, 5, this.f55167e, i11, false);
        lq.b.t(parcel, 6, this.f55168f, i11, false);
        lq.b.b(parcel, iA);
    }

    t1(int i11, boolean z11, String str, String str2, k1 k1Var, x xVar) {
        this.f55163a = i11;
        this.f55164b = z11;
        this.f55165c = str;
        this.f55166d = str2;
        this.f55167e = k1Var;
        this.f55168f = xVar;
    }
}
