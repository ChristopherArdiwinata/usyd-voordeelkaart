package fp;

import java.io.IOException;
import java.util.Iterator;
import ro.a0;

/* JADX INFO: compiled from: IteratorSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class g extends gp.b<Iterator<?>> {
    public g(ro.k kVar, boolean z11, bp.h hVar) {
        super((Class<?>) Iterator.class, kVar, z11, hVar, (ro.o<Object>) null);
    }

    protected void C(Iterator<?> it, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        bp.h hVar = this.f32823g;
        k kVar = this.f32825i;
        do {
            Object next = it.next();
            if (next == null) {
                a0Var.F(eVar);
            } else {
                Class<?> cls = next.getClass();
                ro.o<Object> oVarJ = kVar.j(cls);
                if (oVarJ == null) {
                    oVarJ = this.f32819c.x() ? z(kVar, a0Var.B(this.f32819c, cls), a0Var) : y(kVar, cls, a0Var);
                    kVar = this.f32825i;
                }
                if (hVar == null) {
                    oVarJ.f(next, eVar, a0Var);
                } else {
                    oVarJ.g(next, eVar, a0Var, hVar);
                }
            }
        } while (it.hasNext());
    }

    @Override // ro.o
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean d(a0 a0Var, Iterator<?> it) {
        return !it.hasNext();
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void f(Iterator<?> it, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.p2(it);
        A(it, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(Iterator<?> it, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        if (it.hasNext()) {
            ro.o<Object> oVar = this.f32824h;
            if (oVar == null) {
                C(it, eVar, a0Var);
                return;
            }
            bp.h hVar = this.f32823g;
            do {
                Object next = it.next();
                if (next == null) {
                    a0Var.F(eVar);
                } else if (hVar == null) {
                    oVar.f(next, eVar, a0Var);
                } else {
                    oVar.g(next, eVar, a0Var, hVar);
                }
            } while (it.hasNext());
        }
    }

    @Override // gp.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public g B(ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        return new g(this, dVar, hVar, oVar, bool);
    }

    @Override // ep.h
    public ep.h<?> v(bp.h hVar) {
        return new g(this, this.f32820d, hVar, this.f32824h, this.f32822f);
    }

    public g(g gVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        super(gVar, dVar, hVar, oVar, bool);
    }
}
