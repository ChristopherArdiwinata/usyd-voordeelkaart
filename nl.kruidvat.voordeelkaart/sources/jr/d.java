package jr;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface d extends IInterface {
    void R0(y yVar) throws RemoteException;

    @NonNull
    sq.b getView() throws RemoteException;

    void k() throws RemoteException;

    void l() throws RemoteException;

    void onDestroy() throws RemoteException;

    void onLowMemory() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void v(@NonNull Bundle bundle) throws RemoteException;
}
