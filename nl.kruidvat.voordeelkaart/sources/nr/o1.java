package nr;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o1 extends lq.a {
    public static final Parcelable.Creator<o1> CREATOR = new q1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f55137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f55138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f55139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PendingIntent f55141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r1 f55142h;

    private o1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o1) {
            o1 o1Var = (o1) obj;
            if (kq.p.a(Integer.valueOf(this.f55135a), Integer.valueOf(o1Var.f55135a)) && kq.p.a(this.f55136b, o1Var.f55136b) && kq.p.a(this.f55137c, o1Var.f55137c) && kq.p.a(this.f55138d, o1Var.f55138d) && kq.p.a(this.f55139e, o1Var.f55139e) && kq.p.a(this.f55140f, o1Var.f55140f) && kq.p.a(this.f55141g, o1Var.f55141g) && kq.p.a(this.f55142h, o1Var.f55142h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55135a), this.f55136b, this.f55137c, this.f55138d, this.f55139e, this.f55140f, this.f55141g, this.f55142h);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55135a);
        lq.b.u(parcel, 2, this.f55136b, false);
        lq.b.t(parcel, 3, this.f55137c, i11, false);
        lq.b.t(parcel, 4, this.f55138d, i11, false);
        lq.b.u(parcel, 5, this.f55139e, false);
        lq.b.u(parcel, 6, this.f55140f, false);
        lq.b.t(parcel, 7, this.f55141g, i11, false);
        lq.b.t(parcel, 8, this.f55142h, i11, false);
        lq.b.b(parcel, iA);
    }

    o1(int i11, String str, Bitmap bitmap, Bitmap bitmap2, String str2, String str3, PendingIntent pendingIntent, r1 r1Var) {
        this.f55135a = i11;
        this.f55136b = str;
        this.f55137c = bitmap;
        this.f55138d = bitmap2;
        this.f55139e = str2;
        this.f55140f = str3;
        this.f55141g = pendingIntent;
        this.f55142h = r1Var;
    }
}
