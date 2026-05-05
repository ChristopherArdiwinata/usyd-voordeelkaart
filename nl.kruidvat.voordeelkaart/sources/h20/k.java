package h20;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FilterFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f34103b = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<g20.i, j> f34104a;

    private k() {
        HashMap map = new HashMap();
        this.f34104a = map;
        l lVar = new l();
        g gVar = new g();
        e eVar = new e();
        o oVar = new o();
        c cVar = new c();
        a aVar = new a();
        q qVar = new q();
        f fVar = new f();
        n nVar = new n();
        map.put(g20.i.f31039o5, lVar);
        map.put(g20.i.f31050p5, lVar);
        map.put(g20.i.K3, gVar);
        map.put(g20.i.L3, gVar);
        map.put(g20.i.K2, eVar);
        map.put(g20.i.L2, eVar);
        map.put(g20.i.X6, oVar);
        map.put(g20.i.Y6, oVar);
        map.put(g20.i.f31143y1, cVar);
        map.put(g20.i.W1, cVar);
        map.put(g20.i.X1, aVar);
        map.put(g20.i.Y1, aVar);
        map.put(g20.i.f31065q9, qVar);
        map.put(g20.i.f31076r9, qVar);
        map.put(g20.i.E3, fVar);
        map.put(g20.i.f31114v6, nVar);
    }

    public j a(g20.i iVar) throws IOException {
        j jVar = this.f34104a.get(iVar);
        if (jVar != null) {
            return jVar;
        }
        throw new IOException("Invalid filter: " + iVar);
    }
}
