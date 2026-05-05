package nr;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k1 extends lq.a {
    public static final Parcelable.Creator<k1> CREATOR = new l1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f55113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f55116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PendingIntent f55117e;

    private k1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k1) {
            k1 k1Var = (k1) obj;
            if (kq.p.a(this.f55113a, k1Var.f55113a) && kq.p.a(this.f55114b, k1Var.f55114b) && kq.p.a(this.f55115c, k1Var.f55115c) && kq.p.a(this.f55116d, k1Var.f55116d) && kq.p.a(this.f55117e, k1Var.f55117e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55113a, this.f55114b, this.f55115c, this.f55116d, this.f55117e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f55113a, i11, false);
        lq.b.u(parcel, 2, this.f55114b, false);
        lq.b.u(parcel, 3, this.f55115c, false);
        lq.b.t(parcel, 4, this.f55116d, i11, false);
        lq.b.t(parcel, 5, this.f55117e, i11, false);
        lq.b.b(parcel, iA);
    }

    k1(d dVar, String str, String str2, d dVar2, PendingIntent pendingIntent) {
        this.f55113a = dVar;
        this.f55114b = str;
        this.f55115c = str2;
        this.f55116d = dVar2;
        this.f55117e = pendingIntent;
    }
}
