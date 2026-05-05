package gr;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.FullWallet;
import com.google.android.gms.wallet.MaskedWallet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface q extends IInterface {
    void O1(Status status, boolean z11, Bundle bundle) throws RemoteException;

    void W2(Status status, tr.i iVar, Bundle bundle) throws RemoteException;

    void Y(int i11, boolean z11, Bundle bundle) throws RemoteException;

    void a1(int i11, Bundle bundle) throws RemoteException;

    void h2(Status status, tr.h hVar, Bundle bundle) throws RemoteException;

    void h3(int i11, FullWallet fullWallet, Bundle bundle) throws RemoteException;

    void x0(int i11, MaskedWallet maskedWallet, Bundle bundle) throws RemoteException;
}
