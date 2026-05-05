package com.google.firebase.firestore.local;

import android.util.SparseArray;
import com.google.firebase.firestore.local.g0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MemoryLruReferenceDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class o0 implements c1, c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f19243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19244b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d1 f19246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g0 f19247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final nv.u f19248f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<pv.k, Long> f19245c = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f19249g = -1;

    o0(s0 s0Var, g0.b bVar, p pVar) {
        this.f19243a = s0Var;
        this.f19244b = pVar;
        this.f19248f = new nv.u(s0Var.i().k());
        this.f19247e = new g0(this, bVar);
    }

    public static /* synthetic */ void q(long[] jArr, Long l11) {
        jArr[0] = jArr[0] + 1;
    }

    private boolean r(pv.k kVar, long j11) {
        if (s(kVar) || this.f19246d.c(kVar) || this.f19243a.i().h(kVar)) {
            return true;
        }
        Long l11 = this.f19245c.get(kVar);
        return l11 != null && l11.longValue() > j11;
    }

    private boolean s(pv.k kVar) {
        Iterator<q0> it = this.f19243a.q().iterator();
        while (it.hasNext()) {
            if (it.next().k(kVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.firestore.local.c0
    public long a() {
        long j11 = this.f19243a.i().j(this.f19244b) + this.f19243a.h().g(this.f19244b);
        Iterator<q0> it = this.f19243a.q().iterator();
        while (it.hasNext()) {
            j11 += it.next().l(this.f19244b);
        }
        return j11;
    }

    @Override // com.google.firebase.firestore.local.c0
    public g0 b() {
        return this.f19247e;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void c(pv.k kVar) {
        this.f19245c.put(kVar, Long.valueOf(d()));
    }

    @Override // com.google.firebase.firestore.local.c1
    public long d() {
        vv.b.c(this.f19249g != -1, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.f19249g;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void e(pv.k kVar) {
        this.f19245c.put(kVar, Long.valueOf(d()));
    }

    @Override // com.google.firebase.firestore.local.c0
    public void f(vv.k<Long> kVar) {
        for (Map.Entry<pv.k, Long> entry : this.f19245c.entrySet()) {
            if (!r(entry.getKey(), entry.getValue().longValue())) {
                kVar.accept(entry.getValue());
            }
        }
    }

    @Override // com.google.firebase.firestore.local.c0
    public int g(long j11) {
        t0 t0VarH = this.f19243a.h();
        ArrayList arrayList = new ArrayList();
        Iterator<pv.h> it = t0VarH.h().iterator();
        while (it.hasNext()) {
            pv.k key = it.next().getKey();
            if (!r(key, j11)) {
                arrayList.add(key);
                this.f19245c.remove(key);
            }
        }
        t0VarH.removeAll(arrayList);
        return arrayList.size();
    }

    @Override // com.google.firebase.firestore.local.c1
    public void h(pv.k kVar) {
        this.f19245c.put(kVar, Long.valueOf(d()));
    }

    @Override // com.google.firebase.firestore.local.c1
    public void i(pv.k kVar) {
        this.f19245c.put(kVar, Long.valueOf(d()));
    }

    @Override // com.google.firebase.firestore.local.c0
    public int j(long j11, SparseArray<?> sparseArray) {
        return this.f19243a.i().o(j11, sparseArray);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void k() {
        vv.b.c(this.f19249g != -1, "Committing a transaction without having started one", new Object[0]);
        this.f19249g = -1L;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void l() {
        vv.b.c(this.f19249g == -1, "Starting a transaction without committing the previous one", new Object[0]);
        this.f19249g = this.f19248f.a();
    }

    @Override // com.google.firebase.firestore.local.c0
    public void m(vv.k<u3> kVar) {
        this.f19243a.i().i(kVar);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void n(u3 u3Var) {
        this.f19243a.i().a(u3Var.l(d()));
    }

    @Override // com.google.firebase.firestore.local.c0
    public long o() {
        long jM = this.f19243a.i().m();
        final long[] jArr = new long[1];
        f(new vv.k() { // from class: com.google.firebase.firestore.local.n0
            @Override // vv.k
            public final void accept(Object obj) {
                o0.q(jArr, (Long) obj);
            }
        });
        return jM + jArr[0];
    }

    @Override // com.google.firebase.firestore.local.c1
    public void p(d1 d1Var) {
        this.f19246d = d1Var;
    }
}
