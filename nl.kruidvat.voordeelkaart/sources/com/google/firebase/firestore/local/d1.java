package com.google.firebase.firestore.local;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ReferenceSet.java */
/* JADX INFO: loaded from: classes4.dex */
public class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cv.e<e> f19130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cv.e<e> f19131b;

    public d1() {
        List list = Collections.EMPTY_LIST;
        this.f19130a = new cv.e<>(list, e.f19135c);
        this.f19131b = new cv.e<>(list, e.f19136d);
    }

    private void e(e eVar) {
        this.f19130a = this.f19130a.c(eVar);
        this.f19131b = this.f19131b.c(eVar);
    }

    public void a(pv.k kVar, int i11) {
        e eVar = new e(kVar, i11);
        this.f19130a = this.f19130a.a(eVar);
        this.f19131b = this.f19131b.a(eVar);
    }

    public void b(cv.e<pv.k> eVar, int i11) {
        Iterator<pv.k> it = eVar.iterator();
        while (it.hasNext()) {
            a(it.next(), i11);
        }
    }

    public boolean c(pv.k kVar) {
        Iterator<e> itB = this.f19130a.b(new e(kVar, 0));
        if (itB.hasNext()) {
            return itB.next().d().equals(kVar);
        }
        return false;
    }

    public cv.e<pv.k> d(int i11) {
        Iterator<e> itB = this.f19131b.b(new e(pv.k.c(), i11));
        cv.e<pv.k> eVarD = pv.k.d();
        while (itB.hasNext()) {
            e next = itB.next();
            if (next.c() != i11) {
                break;
            }
            eVarD = eVarD.a(next.d());
        }
        return eVarD;
    }

    public void f(pv.k kVar, int i11) {
        e(new e(kVar, i11));
    }

    public void g(cv.e<pv.k> eVar, int i11) {
        Iterator<pv.k> it = eVar.iterator();
        while (it.hasNext()) {
            f(it.next(), i11);
        }
    }

    public cv.e<pv.k> h(int i11) {
        Iterator<e> itB = this.f19131b.b(new e(pv.k.c(), i11));
        cv.e<pv.k> eVarD = pv.k.d();
        while (itB.hasNext()) {
            e next = itB.next();
            if (next.c() != i11) {
                break;
            }
            eVarD = eVarD.a(next.d());
            e(next);
        }
        return eVarD;
    }
}
