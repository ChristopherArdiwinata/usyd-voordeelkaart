package nv;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: UserData.java */
/* JADX INFO: loaded from: classes4.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f55325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<pv.q> f55326b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<qv.e> f55327c = new ArrayList<>();

    public l0(o0 o0Var) {
        this.f55325a = o0Var;
    }

    void b(pv.q qVar) {
        this.f55326b.add(qVar);
    }

    void c(pv.q qVar, qv.p pVar) {
        this.f55327c.add(new qv.e(qVar, pVar));
    }

    public boolean d(pv.q qVar) {
        Iterator<pv.q> it = this.f55326b.iterator();
        while (it.hasNext()) {
            if (qVar.o(it.next())) {
                return true;
            }
        }
        Iterator<qv.e> it2 = this.f55327c.iterator();
        while (it2.hasNext()) {
            if (qVar.o(it2.next().a())) {
                return true;
            }
        }
        return false;
    }

    public List<qv.e> e() {
        return this.f55327c;
    }

    public m0 f() {
        return new m0(this, pv.q.f61967e, false, null);
    }

    public n0 g(pv.s sVar) {
        return new n0(sVar, qv.d.b(this.f55326b), Collections.unmodifiableList(this.f55327c));
    }

    public n0 h(pv.s sVar, qv.d dVar) {
        ArrayList arrayList = new ArrayList();
        for (qv.e eVar : this.f55327c) {
            if (dVar.a(eVar.a())) {
                arrayList.add(eVar);
            }
        }
        return new n0(sVar, dVar, Collections.unmodifiableList(arrayList));
    }

    public n0 i(pv.s sVar) {
        return new n0(sVar, null, Collections.unmodifiableList(this.f55327c));
    }
}
