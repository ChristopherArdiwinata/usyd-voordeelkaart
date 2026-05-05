package kq;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Account account = null;
        int iW = 0;
        int iW2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iC) {
            int iU = SafeParcelReader.u(parcel);
            int iM = SafeParcelReader.m(iU);
            if (iM == 1) {
                iW = SafeParcelReader.w(parcel, iU);
            } else if (iM == 2) {
                account = (Account) SafeParcelReader.f(parcel, iU, Account.CREATOR);
            } else if (iM == 3) {
                iW2 = SafeParcelReader.w(parcel, iU);
            } else if (iM != 4) {
                SafeParcelReader.B(parcel, iU);
            } else {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.f(parcel, iU, GoogleSignInAccount.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iC);
        return new m0(iW, account, iW2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new m0[i11];
    }
}
