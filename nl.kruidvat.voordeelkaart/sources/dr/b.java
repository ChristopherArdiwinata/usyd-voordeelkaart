package dr;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import nr.a2;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends kq.h {
    public b(Context context, Looper looper, kq.e eVar, jq.d dVar, jq.m mVar) {
        super(context, looper, 198, eVar, dVar, mVar);
    }

    @Override // kq.c
    @NonNull
    protected final String E() {
        return "com.google.android.gms.pay.internal.IPayService";
    }

    @Override // kq.c
    @NonNull
    protected final String F() {
        return "com.google.android.gms.pay.service.BIND";
    }

    @Override // kq.c
    protected final boolean I() {
        return true;
    }

    @Override // kq.c
    public final boolean T() {
        return true;
    }

    @Override // kq.c
    public final int m() {
        return 17895000;
    }

    @Override // kq.c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.pay.internal.IPayService");
        return iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new f(iBinder);
    }

    @Override // kq.c
    public final hq.c[] v() {
        return new hq.c[]{a2.f55023a, a2.f55025b, a2.S, a2.f55029d, a2.f55031e, a2.f55033f, a2.f55035g, a2.f55037h, a2.f55039i, a2.f55041j, a2.f55043k, a2.f55045l, a2.f55047m, a2.f55049n, a2.f55053p, a2.f55051o, a2.f55055q, a2.f55063u, a2.f55061t, a2.f55027c, a2.f55065v, a2.f55067w, a2.f55069x, a2.f55073z, a2.A, a2.D, a2.B, a2.C, a2.F, a2.E, a2.I, a2.J, a2.K, a2.L, a2.N, a2.O, a2.P, a2.R, a2.T, a2.U, a2.V, a2.W, a2.X, a2.G, a2.Y, a2.Z, a2.f55024a0, a2.f55026b0, a2.f55028c0, a2.f55032e0, a2.f55034f0, a2.f55036g0, a2.f55071y, a2.f55057r, a2.f55038h0, a2.H, a2.Q, a2.f55040i0, a2.f55042j0, a2.f55044k0, a2.f55046l0, a2.f55050n0, a2.f55048m0, a2.f55052o0, a2.f55054p0, a2.f55059s, a2.f55056q0, a2.f55058r0, a2.f55060s0, a2.f55062t0, a2.f55064u0, a2.f55066v0, a2.f55070x0, a2.f55068w0, a2.f55030d0, a2.f55072y0, a2.f55074z0, a2.A0, a2.B0};
    }
}
