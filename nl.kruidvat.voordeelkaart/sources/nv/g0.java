package nv;

import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.local.d1;
import com.google.firebase.firestore.local.u3;
import com.google.firebase.firestore.remote.z;
import io.grpc.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nv.j0;

/* JADX INFO: compiled from: SyncEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public class g0 implements z.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.firestore.local.a0 f55279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.firestore.remote.z f55280b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f55283e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private lv.j f55291m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f55292n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<d0, e0> f55281c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, List<d0>> f55282d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final LinkedHashSet<pv.k> f55284f = new LinkedHashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<pv.k, Integer> f55285g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Integer, a> f55286h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d1 f55287i = new d1();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<lv.j, Map<Integer, sr.k<Void>>> f55288j = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i0 f55290l = i0.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<Integer, List<sr.k<Void>>> f55289k = new HashMap();

    /* JADX INFO: compiled from: SyncEngine.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final pv.k f55293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f55294b;

        a(pv.k kVar) {
            this.f55293a = kVar;
        }
    }

    /* JADX INFO: compiled from: SyncEngine.java */
    interface b {
        void a(x xVar);

        void b(d0 d0Var, io.grpc.x xVar);

        void c(List<q0> list);
    }

    public g0(com.google.firebase.firestore.local.a0 a0Var, com.google.firebase.firestore.remote.z zVar, lv.j jVar, int i11) {
        this.f55279a = a0Var;
        this.f55280b = zVar;
        this.f55283e = i11;
        this.f55291m = jVar;
    }

    private void g(int i11, sr.k<Void> kVar) {
        Map<Integer, sr.k<Void>> map = this.f55288j.get(this.f55291m);
        if (map == null) {
            map = new HashMap<>();
            this.f55288j.put(this.f55291m, map);
        }
        map.put(Integer.valueOf(i11), kVar);
    }

    private void h(String str) {
        vv.b.c(this.f55292n != null, "Trying to call %s before setting callback", str);
    }

    private void i(cv.c<pv.k, pv.h> cVar, uv.l lVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<d0, e0>> it = this.f55281c.entrySet().iterator();
        if (it.hasNext()) {
            it.next().getValue().a();
            throw null;
        }
        this.f55292n.c(arrayList);
        this.f55279a.w(arrayList2);
    }

    private boolean j(io.grpc.x xVar) {
        x.b bVarM = xVar.m();
        return (bVarM == x.b.FAILED_PRECONDITION && (xVar.n() != null ? xVar.n() : "").contains("requires an index")) || bVarM == x.b.PERMISSION_DENIED;
    }

    private void k() {
        Iterator<Map.Entry<Integer, List<sr.k<Void>>>> it = this.f55289k.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<sr.k<Void>> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                it2.next().b(new FirebaseFirestoreException("'waitForPendingWrites' task is cancelled due to User change.", FirebaseFirestoreException.a.CANCELLED));
            }
        }
        this.f55289k.clear();
    }

    private void m(io.grpc.x xVar, String str, Object... objArr) {
        if (j(xVar)) {
            vv.r.d("Firestore", "%s: %s", String.format(str, objArr), xVar);
        }
    }

    private void n(int i11, io.grpc.x xVar) {
        Integer numValueOf;
        sr.k<Void> kVar;
        Map<Integer, sr.k<Void>> map = this.f55288j.get(this.f55291m);
        if (map == null || (kVar = map.get((numValueOf = Integer.valueOf(i11)))) == null) {
            return;
        }
        if (xVar != null) {
            kVar.b(vv.a0.m(xVar));
        } else {
            kVar.c(null);
        }
        map.remove(numValueOf);
    }

    private void o() {
        while (!this.f55284f.isEmpty() && this.f55285g.size() < this.f55283e) {
            Iterator<pv.k> it = this.f55284f.iterator();
            pv.k next = it.next();
            it.remove();
            int iC = this.f55290l.c();
            this.f55286h.put(Integer.valueOf(iC), new a(next));
            this.f55285g.put(next, Integer.valueOf(iC));
            this.f55280b.B(new u3(new j0.TargetWrapper(b0.a(next.n()).j()), iC, -1L, b1.LIMBO_RESOLUTION));
        }
    }

    private void p(int i11, io.grpc.x xVar) {
        for (d0 d0Var : this.f55282d.get(Integer.valueOf(i11))) {
            this.f55281c.remove(d0Var);
            if (!xVar.o()) {
                this.f55292n.b(d0Var, xVar);
                m(xVar, "Listen for %s failed", d0Var);
            }
        }
        this.f55282d.remove(Integer.valueOf(i11));
        cv.e<pv.k> eVarD = this.f55287i.d(i11);
        this.f55287i.h(i11);
        for (pv.k kVar : eVarD) {
            if (!this.f55287i.c(kVar)) {
                q(kVar);
            }
        }
    }

    private void q(pv.k kVar) {
        this.f55284f.remove(kVar);
        Integer num = this.f55285g.get(kVar);
        if (num != null) {
            this.f55280b.M(num.intValue());
            this.f55285g.remove(kVar);
            this.f55286h.remove(num);
            o();
        }
    }

    private void r(int i11) {
        if (this.f55289k.containsKey(Integer.valueOf(i11))) {
            Iterator<sr.k<Void>> it = this.f55289k.get(Integer.valueOf(i11)).iterator();
            while (it.hasNext()) {
                it.next().c(null);
            }
            this.f55289k.remove(Integer.valueOf(i11));
        }
    }

    @Override // com.google.firebase.firestore.remote.z.c
    public void a(x xVar) {
        h("handleOnlineStateChange");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<d0, e0>> it = this.f55281c.entrySet().iterator();
        if (it.hasNext()) {
            it.next().getValue().a();
            throw null;
        }
        this.f55292n.c(arrayList);
        this.f55292n.a(xVar);
    }

    @Override // com.google.firebase.firestore.remote.z.c
    public cv.e<pv.k> b(int i11) {
        a aVar = this.f55286h.get(Integer.valueOf(i11));
        if (aVar != null && aVar.f55294b) {
            return pv.k.d().a(aVar.f55293a);
        }
        cv.e<pv.k> eVarD = pv.k.d();
        if (this.f55282d.containsKey(Integer.valueOf(i11))) {
            for (d0 d0Var : this.f55282d.get(Integer.valueOf(i11))) {
                if (this.f55281c.containsKey(d0Var)) {
                    this.f55281c.get(d0Var).a();
                    throw null;
                }
            }
        }
        return eVarD;
    }

    @Override // com.google.firebase.firestore.remote.z.c
    public void c(int i11, io.grpc.x xVar) {
        h("handleRejectedListen");
        a aVar = this.f55286h.get(Integer.valueOf(i11));
        pv.k kVar = aVar != null ? aVar.f55293a : null;
        if (kVar == null) {
            this.f55279a.z(i11);
            p(i11, xVar);
            return;
        }
        this.f55285g.remove(kVar);
        this.f55286h.remove(Integer.valueOf(i11));
        o();
        pv.v vVar = pv.v.f61980b;
        Map mapSingletonMap = Collections.singletonMap(kVar, pv.r.r(kVar, vVar));
        Set setSingleton = Collections.singleton(kVar);
        Map map = Collections.EMPTY_MAP;
        e(new uv.l(vVar, map, map, mapSingletonMap, setSingleton));
    }

    @Override // com.google.firebase.firestore.remote.z.c
    public void d(qv.h hVar) {
        h("handleSuccessfulWrite");
        n(hVar.b().e(), null);
        r(hVar.b().e());
        i(this.f55279a.k(hVar), null);
    }

    @Override // com.google.firebase.firestore.remote.z.c
    public void e(uv.l lVar) {
        h("handleRemoteEvent");
        for (Map.Entry<Integer, uv.q> entry : lVar.d().entrySet()) {
            Integer key = entry.getKey();
            uv.q value = entry.getValue();
            a aVar = this.f55286h.get(key);
            if (aVar != null) {
                vv.b.c((value.a().size() + value.b().size()) + value.c().size() <= 1, "Limbo resolution for single document contains multiple changes.", new Object[0]);
                if (value.a().size() > 0) {
                    aVar.f55294b = true;
                } else if (value.b().size() > 0) {
                    vv.b.c(aVar.f55294b, "Received change for limbo target document without add.", new Object[0]);
                } else if (value.c().size() > 0) {
                    vv.b.c(aVar.f55294b, "Received remove for limbo target document without add.", new Object[0]);
                    aVar.f55294b = false;
                }
            }
        }
        i(this.f55279a.l(lVar), lVar);
    }

    @Override // com.google.firebase.firestore.remote.z.c
    public void f(int i11, io.grpc.x xVar) {
        h("handleRejectedWrite");
        cv.c<pv.k, pv.h> cVarY = this.f55279a.y(i11);
        if (!cVarY.isEmpty()) {
            m(xVar, "Write failed at %s", cVarY.d().n());
        }
        n(i11, xVar);
        r(i11);
        i(cVarY, null);
    }

    public void l(lv.j jVar) {
        boolean zEquals = this.f55291m.equals(jVar);
        this.f55291m = jVar;
        if (!zEquals) {
            k();
            i(this.f55279a.u(jVar), null);
        }
        this.f55280b.s();
    }

    public void s(b bVar) {
        this.f55292n = bVar;
    }

    public void t(List<qv.f> list, sr.k<Void> kVar) {
        h("writeMutations");
        com.google.firebase.firestore.local.n nVarF = this.f55279a.F(list);
        g(nVarF.b(), kVar);
        i(nVarF.c(), null);
        this.f55280b.r();
    }
}
