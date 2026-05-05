package nr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends lq.a {
    public static final Parcelable.Creator<s> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55160b;

    private s() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (kq.p.a(this.f55159a, sVar.f55159a) && kq.p.a(this.f55160b, sVar.f55160b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55159a, this.f55160b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f55159a, false);
        lq.b.u(parcel, 2, this.f55160b, false);
        lq.b.b(parcel, iA);
    }

    s(String str, String str2) {
        this.f55159a = str;
        this.f55160b = str2;
    }
}
