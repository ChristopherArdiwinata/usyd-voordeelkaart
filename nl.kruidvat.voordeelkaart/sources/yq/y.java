package yq;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ sr.k f91149a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hr.z f91150f;

    y(sr.k kVar, hr.z zVar) {
        this.f91149a = kVar;
        this.f91150f = zVar;
    }

    @Override // yq.d1
    public final void R(z0 z0Var) {
        jq.s.b(z0Var.a(), this.f91149a);
    }

    @Override // yq.d1
    public final void f() throws RemoteException {
        this.f91150f.f();
    }
}
