package qr;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.c;
import kq.c;
import kq.m0;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a extends kq.h<g> implements pr.f {
    public static final /* synthetic */ int Y1 = 0;
    private final Bundle W1;
    private final Integer X1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final boolean f63592x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final kq.e f63593y1;

    public a(@NonNull Context context, @NonNull Looper looper, boolean z11, @NonNull kq.e eVar, @NonNull Bundle bundle, @NonNull c.a aVar, @NonNull c.b bVar) {
        super(context, looper, 44, eVar, aVar, bVar);
        this.f63592x1 = true;
        this.f63593y1 = eVar;
        this.W1 = bundle;
        this.X1 = eVar.h();
    }

    @NonNull
    public static Bundle n0(@NonNull kq.e eVar) {
        eVar.g();
        Integer numH = eVar.h();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", eVar.a());
        if (numH != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numH.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // kq.c
    @NonNull
    protected final Bundle A() {
        kq.e eVar = this.f63593y1;
        if (!y().getPackageName().equals(eVar.d())) {
            this.W1.putString("com.google.android.gms.signin.internal.realClientPackageName", eVar.d());
        }
        return this.W1;
    }

    @Override // kq.c
    @NonNull
    protected final String E() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // kq.c
    @NonNull
    protected final String F() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // pr.f
    public final void f() {
        i(new c.d(this));
    }

    @Override // kq.c, com.google.android.gms.common.api.a.f
    public final boolean g() {
        return this.f63592x1;
    }

    @Override // kq.c
    public final int m() {
        return 12451000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pr.f
    public final void p(f fVar) {
        q.m(fVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountB = this.f63593y1.b();
            ((g) D()).t3(new j(1, new m0(accountB, ((Integer) q.l(this.X1)).intValue(), "<<default account>>".equals(accountB.name) ? eq.a.a(y()).b() : null)), fVar);
        } catch (RemoteException e11) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                fVar.Z0(new l(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e11);
            }
        }
    }

    @Override // kq.c
    @NonNull
    protected final /* synthetic */ IInterface s(@NonNull IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }
}
