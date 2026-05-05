package gr;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import tr.p0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends kq.h {
    private final String W1;
    private final int X1;
    private final boolean Y1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final Context f32974x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final int f32975y1;

    public v(Context context, Looper looper, kq.e eVar, c.a aVar, c.b bVar, int i11, int i12, boolean z11) {
        super(context, looper, 4, eVar, aVar, bVar);
        this.f32974x1 = context;
        this.f32975y1 = i11;
        Account accountA = eVar.a();
        this.W1 = accountA != null ? accountA.name : null;
        this.X1 = i12;
        this.Y1 = z11;
    }

    private final Bundle p0() {
        String packageName = this.f32974x1.getPackageName();
        Bundle bundle = new Bundle();
        bundle.putInt("com.google.android.gms.wallet.EXTRA_ENVIRONMENT", this.f32975y1);
        bundle.putBoolean("com.google.android.gms.wallet.EXTRA_USING_ANDROID_PAY_BRAND", this.Y1);
        bundle.putString("androidPackageName", packageName);
        String str = this.W1;
        if (!TextUtils.isEmpty(str)) {
            bundle.putParcelable("com.google.android.gms.wallet.EXTRA_BUYER_ACCOUNT", new Account(str, "com.google"));
        }
        bundle.putInt("com.google.android.gms.wallet.EXTRA_THEME", this.X1);
        return bundle;
    }

    @Override // kq.c
    protected final String E() {
        return "com.google.android.gms.wallet.internal.IOwService";
    }

    @Override // kq.c
    protected final String F() {
        return "com.google.android.gms.wallet.service.BIND";
    }

    @Override // kq.c
    public final boolean O() {
        return true;
    }

    @Override // kq.c
    public final boolean T() {
        return true;
    }

    @Override // kq.c
    public final int m() {
        return 12600000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0(tr.e eVar, sr.k kVar) throws RemoteException {
        t tVar = new t(kVar);
        try {
            ((o) D()).t3(eVar, p0(), tVar);
        } catch (RemoteException e11) {
            Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e11);
            tVar.O1(Status.f15052h, false, Bundle.EMPTY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(tr.j jVar, sr.k kVar) {
        Bundle bundleP0 = p0();
        bundleP0.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
        u uVar = new u(kVar);
        try {
            ((o) D()).u3(jVar, bundleP0, uVar);
        } catch (RemoteException e11) {
            Log.e("WalletClientImpl", "RemoteException getting payment data", e11);
            uVar.W2(Status.f15052h, null, Bundle.EMPTY);
        }
    }

    @Override // kq.c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wallet.internal.IOwService");
        return iInterfaceQueryLocalInterface instanceof o ? (o) iInterfaceQueryLocalInterface : new o(iBinder);
    }

    @Override // kq.c
    public final hq.c[] v() {
        return p0.f74146i;
    }
}
