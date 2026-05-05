package com.google.firebase.firestore.local;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MemoryEagerReferenceDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class k0 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d1 f19207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f19208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<pv.k> f19209c;

    k0(s0 s0Var) {
        this.f19208b = s0Var;
    }

    private boolean a(pv.k kVar) {
        if (this.f19208b.i().h(kVar) || b(kVar)) {
            return true;
        }
        d1 d1Var = this.f19207a;
        return d1Var != null && d1Var.c(kVar);
    }

    private boolean b(pv.k kVar) {
        Iterator<q0> it = this.f19208b.q().iterator();
        while (it.hasNext()) {
            if (it.next().k(kVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void c(pv.k kVar) {
        this.f19209c.add(kVar);
    }

    @Override // com.google.firebase.firestore.local.c1
    public long d() {
        return -1L;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void e(pv.k kVar) {
        if (a(kVar)) {
            this.f19209c.remove(kVar);
        } else {
            this.f19209c.add(kVar);
        }
    }

    @Override // com.google.firebase.firestore.local.c1
    public void h(pv.k kVar) {
        this.f19209c.add(kVar);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void i(pv.k kVar) {
        this.f19209c.remove(kVar);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void k() {
        t0 t0VarH = this.f19208b.h();
        ArrayList arrayList = new ArrayList();
        for (pv.k kVar : this.f19209c) {
            if (!a(kVar)) {
                arrayList.add(kVar);
            }
        }
        t0VarH.removeAll(arrayList);
        this.f19209c = null;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void l() {
        this.f19209c = new HashSet();
    }

    @Override // com.google.firebase.firestore.local.c1
    public void n(u3 u3Var) {
        u0 u0VarI = this.f19208b.i();
        Iterator<pv.k> it = u0VarI.l(u3Var.h()).iterator();
        while (it.hasNext()) {
            this.f19209c.add(it.next());
        }
        u0VarI.p(u3Var);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void p(d1 d1Var) {
        this.f19207a = d1Var;
    }
}
