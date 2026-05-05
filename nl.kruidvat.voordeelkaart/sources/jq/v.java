package jq;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends j1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f2.b f42651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f42652g;

    v(i iVar, e eVar, com.google.android.gms.common.a aVar) {
        super(iVar, aVar);
        this.f42651f = new f2.b();
        this.f42652g = eVar;
        this.f42577a.o("ConnectionlessLifecycleHelper", this);
    }

    public static void t(Activity activity, e eVar, b bVar) {
        i iVarC = h.c(activity);
        v vVar = (v) iVarC.e("ConnectionlessLifecycleHelper", v.class);
        if (vVar == null) {
            vVar = new v(iVarC, eVar, com.google.android.gms.common.a.n());
        }
        kq.q.m(bVar, "ApiKey cannot be null");
        vVar.f42651f.add(bVar);
        eVar.p(vVar);
    }

    private final void v() {
        if (this.f42651f.isEmpty()) {
            return;
        }
        this.f42652g.p(this);
    }

    @Override // jq.h
    public final void h() {
        super.h();
        v();
    }

    @Override // jq.j1, jq.h
    public final void j() {
        super.j();
        v();
    }

    @Override // jq.j1, jq.h
    public final void k() {
        super.k();
        this.f42652g.q(this);
    }

    @Override // jq.j1
    protected final void o(ConnectionResult connectionResult, int i11) {
        this.f42652g.y(connectionResult, i11);
    }

    @Override // jq.j1
    protected final void p() {
        this.f42652g.s();
    }

    final f2.b u() {
        return this.f42651f;
    }
}
