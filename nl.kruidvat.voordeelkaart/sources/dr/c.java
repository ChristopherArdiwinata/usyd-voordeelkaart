package dr;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import nr.a2;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends kq.h {
    public c(Context context, Looper looper, kq.e eVar, jq.d dVar, jq.m mVar) {
        super(context, looper, 198, eVar, dVar, mVar);
    }

    @Override // kq.c
    @NonNull
    protected final String E() {
        return "com.google.android.gms.pay.internal.IThirdPartyPayService";
    }

    @Override // kq.c
    @NonNull
    protected final String F() {
        return "com.google.android.gms.pay.service.THIRD_PARTY";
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.pay.internal.IThirdPartyPayService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder);
    }

    @Override // kq.c
    public final hq.c[] v() {
        return new hq.c[]{a2.f55035g, a2.B, a2.C, a2.E, a2.f55042j0, a2.f55062t0, a2.f55068w0, a2.f55072y0, a2.f55074z0, a2.A0};
    }
}
