package nr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a extends lq.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new z1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f55021a;

    public a(int i11) {
        this.f55021a = i11;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return kq.p.a(Integer.valueOf(this.f55021a), Integer.valueOf(((a) obj).f55021a));
        }
        return false;
    }

    public int f() {
        return this.f55021a;
    }

    public int hashCode() {
        return kq.p.b(Integer.valueOf(this.f55021a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, f());
        lq.b.b(parcel, iA);
    }
}
