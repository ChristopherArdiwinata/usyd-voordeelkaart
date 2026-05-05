package qv;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.local.x0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import pv.r;
import pv.v;

/* JADX INFO: compiled from: MutationBatch.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f63797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Timestamp f63798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<f> f63799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<f> f63800d;

    public g(int i11, Timestamp timestamp, List<f> list, List<f> list2) {
        vv.b.c(!list2.isEmpty(), "Cannot create an empty mutation batch", new Object[0]);
        this.f63797a = i11;
        this.f63798b = timestamp;
        this.f63799c = list;
        this.f63800d = list2;
    }

    public Map<pv.k, f> a(Map<pv.k, x0> map, Set<pv.k> set) {
        HashMap map2 = new HashMap();
        for (pv.k kVar : f()) {
            r rVar = (r) map.get(kVar).a();
            d dVarB = b(rVar, map.get(kVar).b());
            if (set.contains(kVar)) {
                dVarB = null;
            }
            f fVarC = f.c(rVar, dVarB);
            if (fVarC != null) {
                map2.put(kVar, fVarC);
            }
            if (!rVar.o()) {
                rVar.j(v.f61980b);
            }
        }
        return map2;
    }

    public d b(r rVar, d dVar) {
        for (int i11 = 0; i11 < this.f63799c.size(); i11++) {
            f fVar = this.f63799c.get(i11);
            if (fVar.g().equals(rVar.getKey())) {
                dVar = fVar.a(rVar, dVar, this.f63798b);
            }
        }
        for (int i12 = 0; i12 < this.f63800d.size(); i12++) {
            f fVar2 = this.f63800d.get(i12);
            if (fVar2.g().equals(rVar.getKey())) {
                dVar = fVar2.a(rVar, dVar, this.f63798b);
            }
        }
        return dVar;
    }

    public void c(r rVar, h hVar) {
        int size = this.f63800d.size();
        List<i> listE = hVar.e();
        vv.b.c(listE.size() == size, "Mismatch between mutations length (%d) and results length (%d)", Integer.valueOf(size), Integer.valueOf(listE.size()));
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = this.f63800d.get(i11);
            if (fVar.g().equals(rVar.getKey())) {
                fVar.b(rVar, listE.get(i11));
            }
        }
    }

    public List<f> d() {
        return this.f63799c;
    }

    public int e() {
        return this.f63797a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f63797a == gVar.f63797a && this.f63798b.equals(gVar.f63798b) && this.f63799c.equals(gVar.f63799c) && this.f63800d.equals(gVar.f63800d)) {
                return true;
            }
        }
        return false;
    }

    public Set<pv.k> f() {
        HashSet hashSet = new HashSet();
        Iterator<f> it = this.f63800d.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().g());
        }
        return hashSet;
    }

    public Timestamp g() {
        return this.f63798b;
    }

    public List<f> h() {
        return this.f63800d;
    }

    public int hashCode() {
        return (((((this.f63797a * 31) + this.f63798b.hashCode()) * 31) + this.f63799c.hashCode()) * 31) + this.f63800d.hashCode();
    }

    public String toString() {
        return "MutationBatch(batchId=" + this.f63797a + ", localWriteTime=" + this.f63798b + ", baseMutations=" + this.f63799c + ", mutations=" + this.f63800d + ')';
    }
}
