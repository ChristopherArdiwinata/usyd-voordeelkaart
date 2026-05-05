package yq;

import android.os.RemoteException;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h implements jq.p, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f91106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private jq.j f91107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f91108c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ i f91109d;

    h(i iVar, jq.j jVar, g gVar) {
        this.f91109d = iVar;
        this.f91107b = jVar;
        this.f91106a = gVar;
    }

    @Override // yq.z
    public final synchronized void a(jq.j jVar) {
        jq.j jVar2 = this.f91107b;
        if (jVar2 != jVar) {
            jVar2.a();
            this.f91107b = jVar;
        }
    }

    @Override // jq.p
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        j.a aVarB;
        boolean z11;
        d0 d0Var = (d0) obj;
        sr.k kVar = (sr.k) obj2;
        synchronized (this) {
            aVarB = this.f91107b.b();
            z11 = this.f91108c;
            this.f91107b.a();
        }
        if (aVarB == null) {
            kVar.c(Boolean.FALSE);
        } else {
            this.f91106a.a(d0Var, aVarB, z11, kVar);
        }
    }

    @Override // yq.z
    public final void e() {
        j.a<?> aVarB;
        synchronized (this) {
            this.f91108c = false;
            aVarB = this.f91107b.b();
        }
        if (aVarB != null) {
            this.f91109d.n(aVarB, 2441);
        }
    }

    @Override // yq.z
    public final synchronized jq.j zza() {
        return this.f91107b;
    }
}
