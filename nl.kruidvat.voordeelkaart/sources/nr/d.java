package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends lq.a {
    public static final Parcelable.Creator<d> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55088c;

    private d() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (kq.p.a(this.f55086a, dVar.f55086a) && kq.p.a(this.f55087b, dVar.f55087b) && kq.p.a(this.f55088c, dVar.f55088c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55086a, this.f55087b, this.f55088c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f55086a, false);
        lq.b.u(parcel, 2, this.f55087b, false);
        lq.b.u(parcel, 3, this.f55088c, false);
        lq.b.b(parcel, iA);
    }

    d(String str, String str2, String str3) {
        this.f55086a = str;
        this.f55087b = str2;
        this.f55088c = str3;
    }
}
