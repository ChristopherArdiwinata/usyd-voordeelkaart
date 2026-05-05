package qv;

import com.google.firebase.Timestamp;
import pv.r;

/* JADX INFO: compiled from: DeleteMutation.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends f {
    public c(pv.k kVar, m mVar) {
        super(kVar, mVar);
    }

    @Override // qv.f
    public d a(r rVar, d dVar, Timestamp timestamp) {
        n(rVar);
        if (!h().e(rVar)) {
            return dVar;
        }
        rVar.j(rVar.getVersion()).u();
        return null;
    }

    @Override // qv.f
    public void b(r rVar, i iVar) {
        n(rVar);
        vv.b.c(iVar.a().isEmpty(), "Transform results received by DeleteMutation.", new Object[0]);
        rVar.j(iVar.b()).t();
    }

    @Override // qv.f
    public d e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return i((c) obj);
    }

    public int hashCode() {
        return j();
    }

    public String toString() {
        return "DeleteMutation{" + k() + "}";
    }
}
