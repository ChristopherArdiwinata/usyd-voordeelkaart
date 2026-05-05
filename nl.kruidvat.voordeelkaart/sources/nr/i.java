package nr;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends lq.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PendingIntent f55106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[][] f55107c;

    private i() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (kq.p.a(Integer.valueOf(this.f55105a), Integer.valueOf(iVar.f55105a)) && kq.p.a(this.f55106b, iVar.f55106b) && Arrays.equals(this.f55107c, iVar.f55107c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55105a), this.f55106b, Integer.valueOf(Arrays.hashCode(this.f55107c)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f55105a);
        lq.b.t(parcel, 2, this.f55106b, i11, false);
        lq.b.h(parcel, 4, this.f55107c, false);
        lq.b.b(parcel, iA);
    }

    i(int i11, PendingIntent pendingIntent, byte[][] bArr) {
        this.f55105a = i11;
        this.f55106b = pendingIntent;
        this.f55107c = bArr;
    }
}
