package nr;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 extends lq.a {
    public static final Parcelable.Creator<l0> CREATOR = new m0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f55120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f55122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f55124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PendingIntent f55125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f55126i;

    private l0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l0) {
            l0 l0Var = (l0) obj;
            if (kq.p.a(Integer.valueOf(this.f55118a), Integer.valueOf(l0Var.f55118a)) && kq.p.a(this.f55119b, l0Var.f55119b) && kq.p.a(this.f55120c, l0Var.f55120c) && kq.p.a(this.f55121d, l0Var.f55121d) && kq.p.a(this.f55122e, l0Var.f55122e) && kq.p.a(this.f55123f, l0Var.f55123f) && kq.p.a(this.f55124g, l0Var.f55124g) && kq.p.a(this.f55125h, l0Var.f55125h) && kq.p.a(Integer.valueOf(this.f55126i), Integer.valueOf(l0Var.f55126i))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55118a), this.f55119b, this.f55120c, this.f55121d, this.f55122e, this.f55123f, this.f55124g, this.f55125h, Integer.valueOf(this.f55126i));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55118a);
        lq.b.u(parcel, 2, this.f55119b, false);
        lq.b.t(parcel, 3, this.f55120c, i11, false);
        lq.b.u(parcel, 4, this.f55121d, false);
        lq.b.u(parcel, 5, this.f55122e, false);
        lq.b.t(parcel, 6, this.f55124g, i11, false);
        lq.b.t(parcel, 7, this.f55125h, i11, false);
        lq.b.u(parcel, 8, this.f55123f, false);
        lq.b.n(parcel, 9, this.f55126i);
        lq.b.b(parcel, iA);
    }

    l0(int i11, String str, Bitmap bitmap, String str2, String str3, String str4, Bitmap bitmap2, PendingIntent pendingIntent, int i12) {
        this.f55118a = i11;
        this.f55119b = str;
        this.f55120c = bitmap;
        this.f55121d = str2;
        this.f55122e = str3;
        this.f55123f = str4;
        this.f55124g = bitmap2;
        this.f55125h = pendingIntent;
        this.f55126i = i12;
    }
}
