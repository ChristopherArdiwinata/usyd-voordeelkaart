package xs;

import android.os.Bundle;
import android.os.RemoteException;
import ys.t;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
class j extends ys.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ys.i f88310a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final sr.k f88311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ l f88312g;

    j(l lVar, ys.i iVar, sr.k kVar) {
        this.f88312g = lVar;
        this.f88310a = iVar;
        this.f88311f = kVar;
    }

    @Override // ys.h
    public void B(Bundle bundle) throws RemoteException {
        t tVar = this.f88312g.f88314a;
        if (tVar != null) {
            tVar.u(this.f88311f);
        }
        this.f88310a.c("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
