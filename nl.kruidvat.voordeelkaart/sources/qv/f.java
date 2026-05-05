package qv;

import com.google.firebase.Timestamp;
import cx.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import pv.r;
import pv.s;

/* JADX INFO: compiled from: Mutation.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.k f63794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f63795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<e> f63796c;

    f(pv.k kVar, m mVar) {
        this(kVar, mVar, new ArrayList());
    }

    public static f c(r rVar, d dVar) {
        if (!rVar.m()) {
            return null;
        }
        if (dVar != null && dVar.c().isEmpty()) {
            return null;
        }
        if (dVar == null) {
            return rVar.e() ? new c(rVar.getKey(), m.f63811c) : new o(rVar.getKey(), rVar.getData(), m.f63811c);
        }
        s data = rVar.getData();
        s sVar = new s();
        HashSet hashSet = new HashSet();
        for (pv.q qVarR : dVar.c()) {
            if (!hashSet.contains(qVarR)) {
                if (data.k(qVarR) == null && qVarR.p() > 1) {
                    qVarR = qVarR.r();
                }
                sVar.n(qVarR, data.k(qVarR));
                hashSet.add(qVarR);
            }
        }
        return new l(rVar.getKey(), sVar, d.b(hashSet), m.f63811c);
    }

    public abstract d a(r rVar, d dVar, Timestamp timestamp);

    public abstract void b(r rVar, i iVar);

    public s d(pv.h hVar) {
        s sVar = null;
        for (e eVar : this.f63796c) {
            x xVarC = eVar.b().c(hVar.d(eVar.a()));
            if (xVarC != null) {
                if (sVar == null) {
                    sVar = new s();
                }
                sVar.n(eVar.a(), xVarC);
            }
        }
        return sVar;
    }

    public abstract d e();

    public List<e> f() {
        return this.f63796c;
    }

    public pv.k g() {
        return this.f63794a;
    }

    public m h() {
        return this.f63795b;
    }

    boolean i(f fVar) {
        return this.f63794a.equals(fVar.f63794a) && this.f63795b.equals(fVar.f63795b);
    }

    int j() {
        return (g().hashCode() * 31) + this.f63795b.hashCode();
    }

    String k() {
        return "key=" + this.f63794a + ", precondition=" + this.f63795b;
    }

    protected Map<pv.q, x> l(Timestamp timestamp, r rVar) {
        HashMap map = new HashMap(this.f63796c.size());
        for (e eVar : this.f63796c) {
            map.put(eVar.a(), eVar.b().b(rVar.d(eVar.a()), timestamp));
        }
        return map;
    }

    protected Map<pv.q, x> m(r rVar, List<x> list) {
        HashMap map = new HashMap(this.f63796c.size());
        vv.b.c(this.f63796c.size() == list.size(), "server transform count (%d) should match field transform count (%d)", Integer.valueOf(list.size()), Integer.valueOf(this.f63796c.size()));
        for (int i11 = 0; i11 < list.size(); i11++) {
            e eVar = this.f63796c.get(i11);
            map.put(eVar.a(), eVar.b().a(rVar.d(eVar.a()), list.get(i11)));
        }
        return map;
    }

    void n(r rVar) {
        vv.b.c(rVar.getKey().equals(g()), "Can only apply a mutation to a document with the same key", new Object[0]);
    }

    f(pv.k kVar, m mVar, List<e> list) {
        this.f63794a = kVar;
        this.f63795b = mVar;
        this.f63796c = list;
    }
}
