package dp;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ro.a0;

/* JADX INFO: compiled from: ArrayNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends f<a> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ro.m> f24392b;

    public a(l lVar) {
        super(lVar);
        this.f24392b = new ArrayList();
    }

    @Override // dp.b, ro.n
    public void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        List<ro.m> list = this.f24392b;
        int size = list.size();
        eVar.q2(this, size);
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).a(eVar, a0Var);
        }
        eVar.d1();
    }

    @Override // ro.n
    public void b(com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(this, com.fasterxml.jackson.core.i.START_ARRAY));
        Iterator<ro.m> it = this.f24392b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(eVar, a0Var);
        }
        hVar.h(eVar, bVarG);
    }

    @Override // ro.n.a
    public boolean c(a0 a0Var) {
        return this.f24392b.isEmpty();
    }

    @Override // ro.m
    public Iterator<ro.m> d() {
        return this.f24392b.iterator();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof a)) {
            return this.f24392b.equals(((a) obj).f24392b);
        }
        return false;
    }

    @Override // ro.m
    public m g() {
        return m.ARRAY;
    }

    @Override // ro.m
    public boolean h() {
        return true;
    }

    public int hashCode() {
        return this.f24392b.hashCode();
    }

    protected a l(ro.m mVar) {
        this.f24392b.add(mVar);
        return this;
    }

    public a m(ro.m mVar) {
        if (mVar == null) {
            mVar = j();
        }
        l(mVar);
        return this;
    }

    @Override // ro.m
    public int size() {
        return this.f24392b.size();
    }
}
