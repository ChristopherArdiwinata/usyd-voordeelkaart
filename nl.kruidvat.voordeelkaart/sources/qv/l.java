package qv;

import com.google.firebase.Timestamp;
import cx.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import pv.r;
import pv.s;

/* JADX INFO: compiled from: PatchMutation.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f63809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f63810e;

    public l(pv.k kVar, s sVar, d dVar, m mVar) {
        this(kVar, sVar, dVar, mVar, new ArrayList());
    }

    private List<pv.q> o() {
        ArrayList arrayList = new ArrayList();
        Iterator<e> it = f().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        return arrayList;
    }

    private Map<pv.q, x> p() {
        HashMap map = new HashMap();
        for (pv.q qVar : this.f63810e.c()) {
            if (!qVar.isEmpty()) {
                map.put(qVar, this.f63809d.k(qVar));
            }
        }
        return map;
    }

    @Override // qv.f
    public d a(r rVar, d dVar, Timestamp timestamp) {
        n(rVar);
        if (!h().e(rVar)) {
            return dVar;
        }
        Map<pv.q, x> mapL = l(timestamp, rVar);
        Map<pv.q, x> mapP = p();
        s data = rVar.getData();
        data.o(mapP);
        data.o(mapL);
        rVar.i(rVar.getVersion(), rVar.getData()).u();
        if (dVar == null) {
            return null;
        }
        HashSet hashSet = new HashSet(dVar.c());
        hashSet.addAll(this.f63810e.c());
        hashSet.addAll(o());
        return d.b(hashSet);
    }

    @Override // qv.f
    public void b(r rVar, i iVar) {
        n(rVar);
        if (!h().e(rVar)) {
            rVar.k(iVar.b());
            return;
        }
        Map<pv.q, x> mapM = m(rVar, iVar.a());
        s data = rVar.getData();
        data.o(p());
        data.o(mapM);
        rVar.i(iVar.b(), rVar.getData()).t();
    }

    @Override // qv.f
    public d e() {
        return this.f63810e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (i(lVar) && this.f63809d.equals(lVar.f63809d) && f().equals(lVar.f())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (j() * 31) + this.f63809d.hashCode();
    }

    public s q() {
        return this.f63809d;
    }

    public String toString() {
        return "PatchMutation{" + k() + ", mask=" + this.f63810e + ", value=" + this.f63809d + "}";
    }

    public l(pv.k kVar, s sVar, d dVar, m mVar, List<e> list) {
        super(kVar, mVar, list);
        this.f63809d = sVar;
        this.f63810e = dVar;
    }
}
