package mr;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.ae;
import com.google.android.gms.measurement.internal.ud;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface d extends IInterface {
    List C0(ae aeVar, Bundle bundle) throws RemoteException;

    a D2(ae aeVar) throws RemoteException;

    List F(String str, String str2, String str3, boolean z11) throws RemoteException;

    void F0(com.google.android.gms.measurement.internal.g0 g0Var, ae aeVar) throws RemoteException;

    void G0(ae aeVar) throws RemoteException;

    void H0(ae aeVar) throws RemoteException;

    void H2(Bundle bundle, ae aeVar) throws RemoteException;

    void I(com.google.android.gms.measurement.internal.i iVar, ae aeVar) throws RemoteException;

    byte[] M0(com.google.android.gms.measurement.internal.g0 g0Var, String str) throws RemoteException;

    void M1(com.google.android.gms.measurement.internal.g0 g0Var, String str, String str2) throws RemoteException;

    void N0(com.google.android.gms.measurement.internal.i iVar) throws RemoteException;

    void Q2(ae aeVar) throws RemoteException;

    void S1(long j11, String str, String str2, String str3) throws RemoteException;

    void T0(ud udVar, ae aeVar) throws RemoteException;

    void T1(ae aeVar) throws RemoteException;

    void V2(ae aeVar) throws RemoteException;

    List X2(String str, String str2, boolean z11, ae aeVar) throws RemoteException;

    void e2(ae aeVar, Bundle bundle, g gVar) throws RemoteException;

    List g3(String str, String str2, ae aeVar) throws RemoteException;

    String l1(ae aeVar) throws RemoteException;

    List n0(String str, String str2, String str3) throws RemoteException;

    void o3(ae aeVar) throws RemoteException;

    List r1(ae aeVar, boolean z11) throws RemoteException;

    void u0(ae aeVar) throws RemoteException;

    void w2(ae aeVar, com.google.android.gms.measurement.internal.g gVar) throws RemoteException;

    void y0(ae aeVar, e0 e0Var, j jVar) throws RemoteException;
}
