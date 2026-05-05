package dr;

import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import nr.b2;
import nr.d2;
import nr.f0;
import nr.f2;
import nr.g1;
import nr.h2;
import nr.i1;
import nr.n0;
import nr.o;
import nr.q;
import nr.u;
import nr.v1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface h extends IInterface {
    void C1(Status status, int i11) throws RemoteException;

    void D0(Status status, PendingIntent pendingIntent) throws RemoteException;

    void E1(Status status, nr.a aVar) throws RemoteException;

    void J2(Status status, o oVar) throws RemoteException;

    void N1(Status status, nr.g gVar) throws RemoteException;

    void O0(Status status, f2 f2Var) throws RemoteException;

    void P1(Status status, nr.m mVar) throws RemoteException;

    void Q1(Status status, h2 h2Var) throws RemoteException;

    void S2(f0 f0Var) throws RemoteException;

    void U(Status status, d2 d2Var) throws RemoteException;

    void U2(Status status, n0 n0Var) throws RemoteException;

    void c0(Status status, q qVar) throws RemoteException;

    void d1(Status status, nr.k kVar) throws RemoteException;

    void e1(Status status, byte[] bArr) throws RemoteException;

    void f1(Status status, boolean z11) throws RemoteException;

    void f3(Status status, long j11) throws RemoteException;

    void h0(v1 v1Var) throws RemoteException;

    void h1(Status status, nr.i iVar) throws RemoteException;

    void k3(Status status, i1 i1Var) throws RemoteException;

    void l2(Status status, g1 g1Var) throws RemoteException;

    void m3(Status status, b2 b2Var) throws RemoteException;

    void n2(Status status) throws RemoteException;

    void o1(Status status) throws RemoteException;

    void p1(Status status, u uVar) throws RemoteException;

    void t2(Status status, nr.e eVar) throws RemoteException;
}
