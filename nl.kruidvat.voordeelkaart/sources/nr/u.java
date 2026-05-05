package nr;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends lq.a {
    public static final Parcelable.Creator<u> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Account f55169a;

    private u() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return kq.p.a(this.f55169a, ((u) obj).f55169a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f55169a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f55169a, i11, false);
        lq.b.b(parcel, iA);
    }

    u(Account account) {
        this.f55169a = account;
    }
}
