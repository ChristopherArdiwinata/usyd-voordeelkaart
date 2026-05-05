package nr;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends lq.a {
    public static final Parcelable.Creator<z> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f55185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f55189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PendingIntent f55191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f55192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f55193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f55194j;

    private z() {
        this.f55194j = 14343392;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (kq.p.a(this.f55185a, zVar.f55185a) && kq.p.a(this.f55186b, zVar.f55186b) && kq.p.a(this.f55187c, zVar.f55187c) && kq.p.a(this.f55188d, zVar.f55188d) && kq.p.a(this.f55189e, zVar.f55189e) && kq.p.a(this.f55190f, zVar.f55190f) && kq.p.a(this.f55191g, zVar.f55191g) && kq.p.a(this.f55192h, zVar.f55192h) && kq.p.a(this.f55193i, zVar.f55193i) && kq.p.a(Integer.valueOf(this.f55194j), Integer.valueOf(zVar.f55194j))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55185a, this.f55186b, this.f55187c, this.f55188d, this.f55189e, this.f55190f, this.f55191g, this.f55192h, this.f55193i, Integer.valueOf(this.f55194j));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f55185a, i11, false);
        lq.b.u(parcel, 2, this.f55186b, false);
        lq.b.u(parcel, 3, this.f55187c, false);
        lq.b.u(parcel, 4, this.f55188d, false);
        lq.b.t(parcel, 5, this.f55189e, i11, false);
        lq.b.u(parcel, 6, this.f55190f, false);
        lq.b.t(parcel, 7, this.f55191g, i11, false);
        lq.b.u(parcel, 8, this.f55192h, false);
        lq.b.t(parcel, 9, this.f55193i, i11, false);
        lq.b.n(parcel, 10, this.f55194j);
        lq.b.b(parcel, iA);
    }

    z(b0 b0Var, String str, String str2, String str3, Bitmap bitmap, String str4, PendingIntent pendingIntent, String str5, Bitmap bitmap2, int i11) {
        this.f55185a = b0Var;
        this.f55186b = str;
        this.f55187c = str2;
        this.f55188d = str3;
        this.f55189e = bitmap;
        this.f55190f = str4;
        this.f55191g = pendingIntent;
        this.f55192h = str5;
        this.f55193i = bitmap2;
        this.f55194j = i11;
    }
}
