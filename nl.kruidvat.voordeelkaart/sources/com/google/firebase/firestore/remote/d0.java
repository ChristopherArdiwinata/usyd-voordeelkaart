package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.local.u3;
import com.google.firebase.firestore.remote.BloomFilter;
import com.google.firebase.firestore.remote.b0;
import com.google.firebase.firestore.remote.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nv.g;

/* JADX INFO: compiled from: WatchChangeAggregator.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f19475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, a0> f19476b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<pv.k, pv.r> f19477c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<pv.k, Set<Integer>> f19478d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<Integer, b1> f19479e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pv.f f19480f;

    /* JADX INFO: compiled from: WatchChangeAggregator.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19481a;

        static {
            int[] iArr = new int[c0.e.values().length];
            f19481a = iArr;
            try {
                iArr[c0.e.NoChange.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19481a[c0.e.Added.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19481a[c0.e.Removed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19481a[c0.e.Current.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19481a[c0.e.Reset.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: WatchChangeAggregator.java */
    enum b {
        SUCCESS,
        SKIPPED,
        FALSE_POSITIVE
    }

    /* JADX INFO: compiled from: WatchChangeAggregator.java */
    public interface c {
        u3 a(int i11);

        cv.e<pv.k> b(int i11);
    }

    public d0(pv.f fVar, c cVar) {
        this.f19480f = fVar;
        this.f19475a = cVar;
    }

    private void a(int i11, pv.r rVar) {
        if (l(i11)) {
            e(i11).a(rVar.getKey(), s(i11, rVar.getKey()) ? g.a.MODIFIED : g.a.ADDED);
            this.f19477c.put(rVar.getKey(), rVar);
            d(rVar.getKey()).add(Integer.valueOf(i11));
        }
    }

    private b b(BloomFilter bloomFilter, c0.c cVar, int i11) {
        return cVar.a().a() == i11 - f(bloomFilter, cVar.b()) ? b.SUCCESS : b.FALSE_POSITIVE;
    }

    private Set<Integer> d(pv.k kVar) {
        Set<Integer> set = this.f19478d.get(kVar);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.f19478d.put(kVar, hashSet);
        return hashSet;
    }

    private a0 e(int i11) {
        a0 a0Var = this.f19476b.get(Integer.valueOf(i11));
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0();
        this.f19476b.put(Integer.valueOf(i11), a0Var2);
        return a0Var2;
    }

    private int f(BloomFilter bloomFilter, int i11) {
        cv.e<pv.k> eVarB = this.f19475a.b(i11);
        String str = "projects/" + this.f19480f.d() + "/databases/" + this.f19480f.c() + "/documents/";
        int i12 = 0;
        for (pv.k kVar : eVarB) {
            if (!bloomFilter.h(str + kVar.n().c())) {
                p(i11, kVar, null);
                i12++;
            }
        }
        return i12;
    }

    private int g(int i11) {
        uv.q qVarJ = e(i11).j();
        return (this.f19475a.b(i11).size() + qVarJ.a().size()) - qVarJ.c().size();
    }

    private Collection<Integer> h(c0.d dVar) {
        List<Integer> listD = dVar.d();
        if (!listD.isEmpty()) {
            return listD;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.f19476b.keySet()) {
            if (l(num.intValue())) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }

    private boolean l(int i11) {
        return n(i11) != null;
    }

    private BloomFilter m(c0.c cVar) {
        cx.d dVarB = cVar.a().b();
        if (dVarB != null && dVarB.d0()) {
            try {
                BloomFilter bloomFilterA = BloomFilter.a(dVarB.Y().Y(), dVarB.Y().c0(), dVarB.c0());
                if (bloomFilterA.c() == 0) {
                    return null;
                }
                return bloomFilterA;
            } catch (BloomFilter.BloomFilterCreateException e11) {
                vv.r.d("WatchChangeAggregator", "Applying bloom filter failed: (" + e11.getMessage() + "); ignoring the bloom filter and falling back to full re-query.", new Object[0]);
            }
        }
        return null;
    }

    private u3 n(int i11) {
        a0 a0Var = this.f19476b.get(Integer.valueOf(i11));
        if (a0Var == null || !a0Var.e()) {
            return this.f19475a.a(i11);
        }
        return null;
    }

    private void p(int i11, pv.k kVar, pv.r rVar) {
        if (l(i11)) {
            a0 a0VarE = e(i11);
            if (s(i11, kVar)) {
                a0VarE.a(kVar, g.a.REMOVED);
            } else {
                a0VarE.i(kVar);
            }
            d(kVar).add(Integer.valueOf(i11));
            if (rVar != null) {
                this.f19477c.put(kVar, rVar);
            }
        }
    }

    private void r(int i11) {
        vv.b.c((this.f19476b.get(Integer.valueOf(i11)) == null || this.f19476b.get(Integer.valueOf(i11)).e()) ? false : true, "Should only reset active targets", new Object[0]);
        this.f19476b.put(Integer.valueOf(i11), new a0());
        Iterator<pv.k> it = this.f19475a.b(i11).iterator();
        while (it.hasNext()) {
            p(i11, it.next(), null);
        }
    }

    private boolean s(int i11, pv.k kVar) {
        return this.f19475a.b(i11).contains(kVar);
    }

    public uv.l c(pv.v vVar) {
        HashMap map = new HashMap();
        for (Map.Entry<Integer, a0> entry : this.f19476b.entrySet()) {
            Integer key = entry.getKey();
            int iIntValue = key.intValue();
            a0 value = entry.getValue();
            u3 u3VarN = n(iIntValue);
            if (u3VarN != null) {
                pv.t tVarB = u3VarN.g().b();
                if (value.d() && tVarB != null) {
                    pv.k kVarI = pv.k.i(tVarB);
                    if (this.f19477c.get(kVarI) == null && !s(iIntValue, kVarI)) {
                        p(iIntValue, kVarI, pv.r.r(kVarI, vVar));
                    }
                }
                if (value.c()) {
                    map.put(key, value.j());
                    value.b();
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry<pv.k, Set<Integer>> entry2 : this.f19478d.entrySet()) {
            pv.k key2 = entry2.getKey();
            Iterator<Integer> it = entry2.getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.add(key2);
                    break;
                }
                u3 u3VarN2 = n(it.next().intValue());
                if (u3VarN2 == null || u3VarN2.c().equals(b1.LIMBO_RESOLUTION)) {
                }
            }
        }
        Iterator<pv.r> it2 = this.f19477c.values().iterator();
        while (it2.hasNext()) {
            it2.next().v(vVar);
        }
        uv.l lVar = new uv.l(vVar, Collections.unmodifiableMap(map), Collections.unmodifiableMap(this.f19479e), Collections.unmodifiableMap(this.f19477c), Collections.unmodifiableSet(hashSet));
        this.f19477c = new HashMap();
        this.f19478d = new HashMap();
        this.f19479e = new HashMap();
        return lVar;
    }

    public void i(c0.b bVar) {
        pv.r rVarB = bVar.b();
        pv.k kVarA = bVar.a();
        Iterator<Integer> it = bVar.d().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (rVarB == null || !rVarB.g()) {
                p(iIntValue, kVarA, rVarB);
            } else {
                a(iIntValue, rVarB);
            }
        }
        Iterator<Integer> it2 = bVar.c().iterator();
        while (it2.hasNext()) {
            p(it2.next().intValue(), kVarA, bVar.b());
        }
    }

    public void j(c0.c cVar) {
        int iB = cVar.b();
        int iA = cVar.a().a();
        u3 u3VarN = n(iB);
        if (u3VarN != null) {
            pv.t tVarB = u3VarN.g().b();
            if (tVarB != null) {
                if (iA != 0) {
                    vv.b.c(iA == 1, "Single document existence filter with count: %d", Integer.valueOf(iA));
                    return;
                } else {
                    pv.k kVarI = pv.k.i(tVarB);
                    p(iB, kVarI, pv.r.r(kVarI, pv.v.f61980b));
                    return;
                }
            }
            int iG = g(iB);
            if (iG != iA) {
                BloomFilter bloomFilterM = m(cVar);
                b bVarB = bloomFilterM != null ? b(bloomFilterM, cVar, iG) : b.SKIPPED;
                if (bVarB != b.SUCCESS) {
                    r(iB);
                    this.f19479e.put(Integer.valueOf(iB), bVarB == b.FALSE_POSITIVE ? b1.EXISTENCE_FILTER_MISMATCH_BLOOM : b1.EXISTENCE_FILTER_MISMATCH);
                }
                b0.a().b(b0.b.e(iG, cVar.a(), this.f19480f, bloomFilterM, bVarB));
            }
        }
    }

    public void k(c0.d dVar) {
        Iterator<Integer> it = h(dVar).iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            a0 a0VarE = e(iIntValue);
            int i11 = a.f19481a[dVar.b().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    a0VarE.h();
                    if (!a0VarE.e()) {
                        a0VarE.b();
                    }
                    a0VarE.k(dVar.c());
                } else if (i11 == 3) {
                    a0VarE.h();
                    if (!a0VarE.e()) {
                        q(iIntValue);
                    }
                    vv.b.c(dVar.a() == null, "WatchChangeAggregator does not handle errored targets", new Object[0]);
                } else if (i11 != 4) {
                    if (i11 != 5) {
                        throw vv.b.a("Unknown target watch change state: %s", dVar.b());
                    }
                    if (l(iIntValue)) {
                        r(iIntValue);
                        a0VarE.k(dVar.c());
                    }
                } else if (l(iIntValue)) {
                    a0VarE.f();
                    a0VarE.k(dVar.c());
                }
            } else if (l(iIntValue)) {
                a0VarE.k(dVar.c());
            }
        }
    }

    void o(int i11) {
        e(i11).g();
    }

    void q(int i11) {
        this.f19476b.remove(Integer.valueOf(i11));
    }
}
