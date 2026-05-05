package q1;

import androidx.camera.core.o;
import b1.r0;
import i1.p;
import i1.r;
import i1.t;
import i1.v;
import i1.w;

/* JADX INFO: compiled from: ZslRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a<o> {
    public d(int i11, b<o> bVar) {
        super(i11, bVar);
    }

    private boolean e(r0 r0Var) {
        v vVarA = w.a(r0Var);
        if (vVarA == null) {
            return false;
        }
        return (vVarA.h() == r.LOCKED_FOCUSED || vVarA.h() == r.PASSIVE_FOCUSED) && vVarA.k() == p.CONVERGED && vVarA.i() == t.CONVERGED;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void d(o oVar) {
        if (e(oVar.v1())) {
            super.b(oVar);
        } else {
            this.f62306d.a((T) oVar);
        }
    }
}
