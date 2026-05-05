package qv;

import com.google.firebase.Timestamp;
import pv.r;

/* JADX INFO: compiled from: VerifyMutation.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends f {
    public q(pv.k kVar, m mVar) {
        super(kVar, mVar);
    }

    @Override // qv.f
    public d a(r rVar, d dVar, Timestamp timestamp) {
        throw vv.b.a("VerifyMutation should only be used in Transactions.", new Object[0]);
    }

    @Override // qv.f
    public void b(r rVar, i iVar) {
        throw vv.b.a("VerifyMutation should only be used in Transactions.", new Object[0]);
    }

    @Override // qv.f
    public d e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        return i((q) obj);
    }

    public int hashCode() {
        return j();
    }

    public String toString() {
        return "VerifyMutation{" + k() + "}";
    }
}
