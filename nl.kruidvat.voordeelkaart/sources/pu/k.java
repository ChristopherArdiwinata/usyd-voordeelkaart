package pu;

import uu.o;
import yv.a;

/* JADX INFO: compiled from: RemoteConfigDeferredProxy.java */
/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yv.a<uw.a> f61936a;

    public k(yv.a<uw.a> aVar) {
        this.f61936a = aVar;
    }

    public static /* synthetic */ void a(e eVar, yv.b bVar) {
        ((uw.a) bVar.get()).a("firebase", eVar);
        g.f().b("Registering RemoteConfig Rollouts subscriber");
    }

    public void b(o oVar) {
        if (oVar == null) {
            g.f().k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final e eVar = new e(oVar);
            this.f61936a.a(new a.InterfaceC1333a() { // from class: pu.j
                @Override // yv.a.InterfaceC1333a
                public final void a(yv.b bVar) {
                    k.a(eVar, bVar);
                }
            });
        }
    }
}
