package kq;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends lq.a {
    public static final Parcelable.Creator<m0> CREATOR = new n0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f45406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f45407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GoogleSignInAccount f45409d;

    m0(int i11, Account account, int i12, GoogleSignInAccount googleSignInAccount) {
        this.f45406a = i11;
        this.f45407b = account;
        this.f45408c = i12;
        this.f45409d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f45406a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.t(parcel, 2, this.f45407b, i11, false);
        lq.b.n(parcel, 3, this.f45408c);
        lq.b.t(parcel, 4, this.f45409d, i11, false);
        lq.b.b(parcel, iA);
    }

    public m0(Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i11, googleSignInAccount);
    }
}
