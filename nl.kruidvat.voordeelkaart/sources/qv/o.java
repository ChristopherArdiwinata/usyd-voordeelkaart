package qv;

import com.google.firebase.Timestamp;
import cx.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import pv.r;
import pv.s;

/* JADX INFO: compiled from: SetMutation.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f63815d;

    public o(pv.k kVar, s sVar, m mVar) {
        this(kVar, sVar, mVar, new ArrayList());
    }

    @Override // qv.f
    public d a(r rVar, d dVar, Timestamp timestamp) {
        n(rVar);
        if (!h().e(rVar)) {
            return dVar;
        }
        Map<pv.q, x> mapL = l(timestamp, rVar);
        s sVarClone = this.f63815d.clone();
        sVarClone.o(mapL);
        rVar.i(rVar.getVersion(), sVarClone).u();
        return null;
    }

    @Override // qv.f
    public void b(r rVar, i iVar) {
        n(rVar);
        s sVarClone = this.f63815d.clone();
        sVarClone.o(m(rVar, iVar.a()));
        rVar.i(iVar.b(), sVarClone).t();
    }

    @Override // qv.f
    public d e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (i(oVar) && this.f63815d.equals(oVar.f63815d) && f().equals(oVar.f())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (j() * 31) + this.f63815d.hashCode();
    }

    public s o() {
        return this.f63815d;
    }

    public String toString() {
        return "SetMutation{" + k() + ", value=" + this.f63815d + "}";
    }

    public o(pv.k kVar, s sVar, m mVar, List<e> list) {
        super(kVar, mVar, list);
        this.f63815d = sVar;
    }
}
