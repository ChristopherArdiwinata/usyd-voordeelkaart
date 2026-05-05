package jq;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import java.util.Objects;
import java.util.Set;
import kq.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g0 implements c.InterfaceC0651c, x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.f f42569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f42570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kq.k f42571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f42572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f42573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ e f42574f;

    public g0(e eVar, a.f fVar, b bVar) {
        Objects.requireNonNull(eVar);
        this.f42574f = eVar;
        this.f42571c = null;
        this.f42572d = null;
        this.f42573e = false;
        this.f42569a = fVar;
        this.f42570b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void e() {
        kq.k kVar;
        if (!this.f42573e || (kVar = this.f42571c) == null) {
            return;
        }
        this.f42569a.d(kVar, this.f42572d);
    }

    @Override // kq.c.InterfaceC0651c
    public final void a(@NonNull ConnectionResult connectionResult) {
        this.f42574f.f().post(new f0(this, connectionResult));
    }

    @Override // jq.x0
    public final void b(kq.k kVar, Set set) {
        if (kVar == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            d(new ConnectionResult(4));
        } else {
            this.f42571c = kVar;
            this.f42572d = set;
            e();
        }
    }

    @Override // jq.x0
    public final void c(int i11) {
        d0 d0Var = (d0) this.f42574f.c().get(this.f42570b);
        if (d0Var != null) {
            if (d0Var.b()) {
                d0Var.p(new ConnectionResult(17));
            } else {
                d0Var.A(i11);
            }
        }
    }

    @Override // jq.x0
    public final void d(ConnectionResult connectionResult) {
        d0 d0Var = (d0) this.f42574f.c().get(this.f42570b);
        if (d0Var != null) {
            d0Var.p(connectionResult);
        }
    }

    final /* synthetic */ a.f f() {
        return this.f42569a;
    }

    final /* synthetic */ b g() {
        return this.f42570b;
    }

    final /* synthetic */ void h(boolean z11) {
        this.f42573e = true;
    }
}
