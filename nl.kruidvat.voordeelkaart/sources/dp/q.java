package dp;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: ObjectNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class q extends f<q> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<String, ro.m> f24427b;

    public q(l lVar) {
        super(lVar);
        this.f24427b = new LinkedHashMap();
    }

    @Override // dp.b, ro.n
    public void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        if (a0Var != null) {
            boolean zN0 = a0Var.n0(z.WRITE_EMPTY_JSON_ARRAYS);
            boolean z11 = !zN0;
            boolean zO0 = a0Var.o0(to.p.WRITE_NULL_PROPERTIES);
            boolean z12 = !zO0;
            if (!zN0 || !zO0) {
                eVar.s2(this);
                o(eVar, a0Var, z11, z12);
                eVar.R1();
                return;
            }
        }
        eVar.s2(this);
        for (Map.Entry<String, ro.m> entry : this.f24427b.entrySet()) {
            ro.m value = entry.getValue();
            eVar.U1(entry.getKey());
            value.a(eVar, a0Var);
        }
        eVar.R1();
    }

    @Override // ro.n
    public void b(com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        boolean z11;
        boolean z12;
        if (a0Var != null) {
            z11 = !a0Var.n0(z.WRITE_EMPTY_JSON_ARRAYS);
            z12 = !a0Var.o0(to.p.WRITE_NULL_PROPERTIES);
        } else {
            z11 = false;
            z12 = false;
        }
        po.b bVarG = hVar.g(eVar, hVar.d(this, com.fasterxml.jackson.core.i.START_OBJECT));
        if (z11 || z12) {
            o(eVar, a0Var, z11, z12);
        } else {
            for (Map.Entry<String, ro.m> entry : this.f24427b.entrySet()) {
                ro.m value = entry.getValue();
                eVar.U1(entry.getKey());
                value.a(eVar, a0Var);
            }
        }
        hVar.h(eVar, bVarG);
    }

    @Override // ro.n.a
    public boolean c(a0 a0Var) {
        return this.f24427b.isEmpty();
    }

    @Override // ro.m
    public Iterator<ro.m> d() {
        return this.f24427b.values().iterator();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof q)) {
            return l((q) obj);
        }
        return false;
    }

    @Override // ro.m
    public Iterator<Map.Entry<String, ro.m>> f() {
        return this.f24427b.entrySet().iterator();
    }

    @Override // ro.m
    public m g() {
        return m.OBJECT;
    }

    public int hashCode() {
        return this.f24427b.hashCode();
    }

    protected boolean l(q qVar) {
        return this.f24427b.equals(qVar.f24427b);
    }

    public ro.m m(String str) {
        return this.f24427b.get(str);
    }

    public ro.m n(String str, ro.m mVar) {
        if (mVar == null) {
            mVar = j();
        }
        return this.f24427b.put(str, mVar);
    }

    protected void o(com.fasterxml.jackson.core.e eVar, a0 a0Var, boolean z11, boolean z12) throws IOException {
        for (Map.Entry<String, ro.m> entry : this.f24427b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (!z11 || !bVar.h() || !bVar.c(a0Var)) {
                if (!z12 || !bVar.i()) {
                    eVar.U1(entry.getKey());
                    bVar.a(eVar, a0Var);
                }
            }
        }
    }

    public <T extends ro.m> T p(String str, ro.m mVar) {
        if (mVar == null) {
            mVar = j();
        }
        this.f24427b.put(str, mVar);
        return this;
    }

    @Override // ro.m
    public int size() {
        return this.f24427b.size();
    }
}
