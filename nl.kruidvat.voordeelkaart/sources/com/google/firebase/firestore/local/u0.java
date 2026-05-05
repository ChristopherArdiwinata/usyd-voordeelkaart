package com.google.firebase.firestore.local;

import android.util.SparseArray;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MemoryTargetCache.java */
/* JADX INFO: loaded from: classes4.dex */
final class u0 implements t3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19367c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s0 f19370f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<nv.j0, u3> f19365a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d1 f19366b = new d1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private pv.v f19368d = pv.v.f61980b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f19369e = 0;

    u0(s0 s0Var) {
        this.f19370f = s0Var;
    }

    @Override // com.google.firebase.firestore.local.t3
    public void a(u3 u3Var) {
        g(u3Var);
    }

    @Override // com.google.firebase.firestore.local.t3
    public void b(cv.e<pv.k> eVar, int i11) {
        this.f19366b.b(eVar, i11);
        c1 c1VarG = this.f19370f.g();
        Iterator<pv.k> it = eVar.iterator();
        while (it.hasNext()) {
            c1VarG.i(it.next());
        }
    }

    @Override // com.google.firebase.firestore.local.t3
    public int c() {
        return this.f19367c;
    }

    @Override // com.google.firebase.firestore.local.t3
    public pv.v d() {
        return this.f19368d;
    }

    @Override // com.google.firebase.firestore.local.t3
    public void e(pv.v vVar) {
        this.f19368d = vVar;
    }

    @Override // com.google.firebase.firestore.local.t3
    public void f(cv.e<pv.k> eVar, int i11) {
        this.f19366b.g(eVar, i11);
        c1 c1VarG = this.f19370f.g();
        Iterator<pv.k> it = eVar.iterator();
        while (it.hasNext()) {
            c1VarG.h(it.next());
        }
    }

    public void g(u3 u3Var) {
        this.f19365a.put(u3Var.g(), u3Var);
        int iH = u3Var.h();
        if (iH > this.f19367c) {
            this.f19367c = iH;
        }
        if (u3Var.e() > this.f19369e) {
            this.f19369e = u3Var.e();
        }
    }

    public boolean h(pv.k kVar) {
        return this.f19366b.c(kVar);
    }

    public void i(vv.k<u3> kVar) {
        Iterator<u3> it = this.f19365a.values().iterator();
        while (it.hasNext()) {
            kVar.accept(it.next());
        }
    }

    long j(p pVar) {
        Iterator<Map.Entry<nv.j0, u3>> it = this.f19365a.entrySet().iterator();
        long serializedSize = 0;
        while (it.hasNext()) {
            serializedSize += (long) pVar.n(it.next().getValue()).getSerializedSize();
        }
        return serializedSize;
    }

    public long k() {
        return this.f19369e;
    }

    public cv.e<pv.k> l(int i11) {
        return this.f19366b.d(i11);
    }

    public long m() {
        return this.f19365a.size();
    }

    public void n(int i11) {
        this.f19366b.h(i11);
    }

    int o(long j11, SparseArray<?> sparseArray) {
        Iterator<Map.Entry<nv.j0, u3>> it = this.f19365a.entrySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Map.Entry<nv.j0, u3> next = it.next();
            int iH = next.getValue().h();
            if (next.getValue().e() <= j11 && sparseArray.get(iH) == null) {
                it.remove();
                n(iH);
                i11++;
            }
        }
        return i11;
    }

    public void p(u3 u3Var) {
        this.f19365a.remove(u3Var.g());
        this.f19366b.h(u3Var.h());
    }
}
