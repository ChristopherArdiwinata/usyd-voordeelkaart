package jq;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends qr.d implements c.a, c.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.AbstractC0243a f42660l = pr.e.f61890c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42661a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f42662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a.AbstractC0243a f42663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f42664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final kq.e f42665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private pr.f f42666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private x0 f42667k;

    public y0(Context context, Handler handler, @NonNull kq.e eVar) {
        a.AbstractC0243a abstractC0243a = f42660l;
        this.f42661a = context;
        this.f42662f = handler;
        this.f42665i = (kq.e) kq.q.m(eVar, "ClientSettings must not be null");
        this.f42664h = eVar.e();
        this.f42663g = abstractC0243a;
    }

    @Override // jq.d
    public final void A(int i11) {
        this.f42667k.c(i11);
    }

    @Override // jq.m
    public final void C(@NonNull ConnectionResult connectionResult) {
        this.f42667k.d(connectionResult);
    }

    @Override // qr.f
    public final void Z0(qr.l lVar) {
        this.f42662f.post(new w0(this, lVar));
    }

    public final void u3(x0 x0Var) {
        pr.f fVar = this.f42666j;
        if (fVar != null) {
            fVar.k();
        }
        kq.e eVar = this.f42665i;
        eVar.i(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0243a abstractC0243a = this.f42663g;
        Context context = this.f42661a;
        Handler handler = this.f42662f;
        this.f42666j = (pr.f) abstractC0243a.a(context, handler.getLooper(), eVar, eVar.g(), this, this);
        this.f42667k = x0Var;
        Set set = this.f42664h;
        if (set == null || set.isEmpty()) {
            handler.post(new v0(this));
        } else {
            this.f42666j.f();
        }
    }

    public final void v3() {
        pr.f fVar = this.f42666j;
        if (fVar != null) {
            fVar.k();
        }
    }

    @Override // jq.d
    public final void w(Bundle bundle) {
        this.f42666j.p(this);
    }

    final /* synthetic */ void w3(qr.l lVar) {
        ConnectionResult connectionResultF = lVar.f();
        if (connectionResultF.A()) {
            kq.o0 o0Var = (kq.o0) kq.q.l(lVar.g());
            ConnectionResult connectionResultG = o0Var.g();
            if (!connectionResultG.A()) {
                String strValueOf = String.valueOf(connectionResultG);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                this.f42667k.d(connectionResultG);
                this.f42666j.k();
                return;
            }
            this.f42667k.b(o0Var.f(), this.f42664h);
        } else {
            this.f42667k.d(connectionResultF);
        }
        this.f42666j.k();
    }

    final /* synthetic */ x0 x3() {
        return this.f42667k;
    }
}
