package nr;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class r1 extends lq.a {
    public static final Parcelable.Creator<r1> CREATOR = new s1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PendingIntent f55153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f55154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PendingIntent f55155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f55156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Bitmap[] f55157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p0 f55158i;

    private r1() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r1) {
            r1 r1Var = (r1) obj;
            if (kq.p.a(this.f55150a, r1Var.f55150a) && kq.p.a(this.f55151b, r1Var.f55151b) && kq.p.a(this.f55152c, r1Var.f55152c) && kq.p.a(this.f55153d, r1Var.f55153d) && kq.p.a(this.f55154e, r1Var.f55154e) && kq.p.a(this.f55155f, r1Var.f55155f) && kq.p.a(this.f55156g, r1Var.f55156g) && Arrays.equals(this.f55157h, r1Var.f55157h) && kq.p.a(this.f55158i, r1Var.f55158i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55150a, this.f55151b, this.f55152c, this.f55153d, this.f55154e, this.f55155f, this.f55156g, Integer.valueOf(Arrays.hashCode(this.f55157h)), this.f55158i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f55150a, false);
        lq.b.u(parcel, 2, this.f55151b, false);
        lq.b.u(parcel, 3, this.f55152c, false);
        lq.b.t(parcel, 4, this.f55153d, i11, false);
        lq.b.u(parcel, 5, this.f55154e, false);
        lq.b.t(parcel, 6, this.f55155f, i11, false);
        lq.b.t(parcel, 7, this.f55156g, i11, false);
        lq.b.x(parcel, 8, this.f55157h, i11, false);
        lq.b.t(parcel, 9, this.f55158i, i11, false);
        lq.b.b(parcel, iA);
    }

    r1(String str, String str2, String str3, PendingIntent pendingIntent, String str4, PendingIntent pendingIntent2, Bitmap bitmap, Bitmap[] bitmapArr, p0 p0Var) {
        this.f55150a = str;
        this.f55151b = str2;
        this.f55152c = str3;
        this.f55153d = pendingIntent;
        this.f55154e = str4;
        this.f55155f = pendingIntent2;
        this.f55156g = bitmap;
        this.f55157h = bitmapArr;
        this.f55158i = p0Var;
    }
}
