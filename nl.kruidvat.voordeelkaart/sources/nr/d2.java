package nr;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d2 extends lq.a {
    public static final Parcelable.Creator<d2> CREATOR = new e2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap[] f55089a;

    private d2() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d2) {
            return Arrays.equals(this.f55089a, ((d2) obj).f55089a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55089a)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.x(parcel, 2, this.f55089a, i11, false);
        lq.b.b(parcel, iA);
    }

    d2(Bitmap[] bitmapArr) {
        this.f55089a = bitmapArr;
    }
}
