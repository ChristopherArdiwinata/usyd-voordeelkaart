package zq;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface e extends IInterface {
    void B1(String str) throws RemoteException;

    boolean B2(e eVar) throws RemoteException;

    void C2(String str) throws RemoteException;

    void L(float f11, float f12) throws RemoteException;

    void M2(boolean z11) throws RemoteException;

    void O(boolean z11) throws RemoteException;

    void P(float f11) throws RemoteException;

    void X(LatLng latLng) throws RemoteException;

    void c3(float f11) throws RemoteException;

    void g1(float f11) throws RemoteException;

    int i() throws RemoteException;

    LatLng j() throws RemoteException;

    void k2(sq.b bVar) throws RemoteException;

    String m() throws RemoteException;

    void n1(sq.b bVar) throws RemoteException;

    void o() throws RemoteException;

    String r() throws RemoteException;

    void s0(boolean z11) throws RemoteException;

    boolean u() throws RemoteException;

    void x2(float f11, float f12) throws RemoteException;

    void y() throws RemoteException;
}
