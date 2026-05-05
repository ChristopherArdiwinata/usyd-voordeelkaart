package yq;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.location.LocationRequest;
import f2.l1;
import java.util.Objects;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends kq.h {
    private final l1 W1;
    private final l1 X1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final l1 f91092x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final l1 f91093y1;

    public d0(Context context, Looper looper, kq.e eVar, jq.d dVar, jq.m mVar) {
        super(context, looper, 23, eVar, dVar, mVar);
        this.f91092x1 = new l1();
        this.f91093y1 = new l1();
        this.W1 = new l1();
        this.X1 = new l1();
    }

    private final boolean n0(hq.c cVar) {
        hq.c cVar2;
        hq.c[] cVarArrN = n();
        if (cVarArrN != null) {
            int i11 = 0;
            while (true) {
                if (i11 >= cVarArrN.length) {
                    cVar2 = null;
                    break;
                }
                cVar2 = cVarArrN[i11];
                if (cVar.g().equals(cVar2.g())) {
                    break;
                }
                i11++;
            }
            if (cVar2 != null && cVar2.i() >= cVar.i()) {
                return true;
            }
        }
        return false;
    }

    @Override // kq.c
    protected final String E() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // kq.c
    protected final String F() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // kq.c
    public final void M(int i11) {
        super.M(i11);
        synchronized (this.f91092x1) {
            this.f91092x1.clear();
        }
        synchronized (this.f91093y1) {
            this.f91093y1.clear();
        }
        synchronized (this.W1) {
            this.W1.clear();
        }
    }

    @Override // kq.c
    public final boolean T() {
        return true;
    }

    @Override // kq.c
    public final int m() {
        return 11717000;
    }

    public final void o0(hr.d dVar, sr.k kVar) throws RemoteException {
        if (n0(hr.s.f35685j)) {
            ((f1) D()).X0(dVar, f0.g(new w(kVar)));
        } else if (n0(hr.s.f35681f)) {
            ((f1) D()).l3(dVar, new w(kVar));
        } else {
            kVar.c(((f1) D()).D());
        }
    }

    public final void p0(z zVar, LocationRequest locationRequest, sr.k kVar) throws RemoteException {
        c0 c0Var;
        jq.j jVarZza = zVar.zza();
        j.a aVarB = jVarZza.b();
        Objects.requireNonNull(aVarB);
        boolean zN0 = n0(hr.s.f35685j);
        synchronized (this.f91092x1) {
            try {
                c0 c0Var2 = (c0) this.f91092x1.get(aVarB);
                if (c0Var2 == null || zN0) {
                    c0 c0Var3 = new c0(zVar);
                    this.f91092x1.put(aVarB, c0Var3);
                    c0Var = c0Var3;
                } else {
                    c0Var2.C(jVarZza);
                    c0Var = c0Var2;
                    c0Var2 = null;
                }
                if (zN0) {
                    ((f1) D()).j1(f0.f(c0Var2, c0Var, aVarB.a()), locationRequest, new v(null, kVar));
                } else {
                    ((f1) D()).g0(new j0(1, h0.f(null, locationRequest), c0Var, null, null, new y(kVar, c0Var), aVarB.a()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void q0(j.a aVar, boolean z11, sr.k kVar) throws RemoteException {
        synchronized (this.f91092x1) {
            try {
                c0 c0Var = (c0) this.f91092x1.remove(aVar);
                if (c0Var == null) {
                    kVar.c(Boolean.FALSE);
                    return;
                }
                c0Var.t3();
                if (!z11) {
                    kVar.c(Boolean.TRUE);
                } else if (n0(hr.s.f35685j)) {
                    f1 f1Var = (f1) D();
                    int iIdentityHashCode = System.identityHashCode(c0Var);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb2.append("ILocationListener@");
                    sb2.append(iIdentityHashCode);
                    f1Var.E(f0.f(null, c0Var, sb2.toString()), new v(Boolean.TRUE, kVar));
                } else {
                    ((f1) D()).g0(new j0(2, null, c0Var, null, null, new x(Boolean.TRUE, kVar), null));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kq.c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof f1 ? (f1) iInterfaceQueryLocalInterface : new e1(iBinder);
    }

    @Override // kq.c
    public final hq.c[] v() {
        return hr.s.f35691p;
    }
}
