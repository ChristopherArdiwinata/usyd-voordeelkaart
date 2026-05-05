package kq;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o1 extends xq.a implements k {
    o1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // kq.k
    public final Account zzb() throws RemoteException {
        Parcel parcelW = w(2, A());
        Account account = (Account) xq.o.b(parcelW, Account.CREATOR);
        parcelW.recycle();
        return account;
    }
}
