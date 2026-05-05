package nr;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends lq.a {
    public static final Parcelable.Creator<o> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o1[] f55131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f55132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f55133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t1[] f55134d;

    private o() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (Arrays.equals(this.f55131a, oVar.f55131a) && kq.p.a(this.f55132b, oVar.f55132b) && kq.p.a(this.f55133c, oVar.f55133c) && Arrays.equals(this.f55134d, oVar.f55134d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(Integer.valueOf(Arrays.hashCode(this.f55131a)), this.f55132b, this.f55133c, Integer.valueOf(Arrays.hashCode(this.f55134d)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.x(parcel, 1, this.f55131a, i11, false);
        lq.b.t(parcel, 2, this.f55132b, i11, false);
        lq.b.t(parcel, 3, this.f55133c, i11, false);
        lq.b.x(parcel, 4, this.f55134d, i11, false);
        lq.b.b(parcel, iA);
    }

    o(o1[] o1VarArr, Bitmap bitmap, Bitmap bitmap2, t1[] t1VarArr) {
        this.f55131a = o1VarArr;
        this.f55132b = bitmap;
        this.f55133c = bitmap2;
        this.f55134d = t1VarArr;
    }
}
