package nr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends lq.a {
    public static final Parcelable.Creator<f0> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f55096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55097e;

    private f0() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (kq.p.a(this.f55093a, f0Var.f55093a) && kq.p.a(this.f55094b, f0Var.f55094b) && kq.p.a(Boolean.valueOf(this.f55095c), Boolean.valueOf(f0Var.f55095c)) && Arrays.equals(this.f55096d, f0Var.f55096d) && kq.p.a(Integer.valueOf(this.f55097e), Integer.valueOf(f0Var.f55097e))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55093a, this.f55094b, Boolean.valueOf(this.f55095c), Integer.valueOf(Arrays.hashCode(this.f55096d)), Integer.valueOf(this.f55097e));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f55093a, false);
        lq.b.u(parcel, 2, this.f55094b, false);
        lq.b.c(parcel, 3, this.f55095c);
        lq.b.g(parcel, 4, this.f55096d, false);
        lq.b.n(parcel, 5, this.f55097e);
        lq.b.b(parcel, iA);
    }

    f0(String str, String str2, boolean z11, byte[] bArr, int i11) {
        this.f55093a = str;
        this.f55094b = str2;
        this.f55095c = z11;
        this.f55096d = bArr;
        this.f55097e = i11;
    }
}
