package hr;

import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface z extends IInterface {
    void K(Location location) throws RemoteException;

    void f() throws RemoteException;
}
