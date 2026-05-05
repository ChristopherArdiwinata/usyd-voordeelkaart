package gp;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: IterableSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class r extends b<Iterable<?>> {
    public r(ro.k kVar, boolean z11, bp.h hVar) {
        super((Class<?>) Iterable.class, kVar, z11, hVar, (ro.o<Object>) null);
    }

    public boolean C(Iterable<?> iterable) {
        if (iterable == null) {
            return false;
        }
        Iterator<?> it = iterable.iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next();
        return !it.hasNext();
    }

    @Override // ro.o
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, Iterable<?> iterable) {
        return !iterable.iterator().hasNext();
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void f(Iterable<?> iterable, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (((this.f32822f == null && a0Var.n0(ro.z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32822f == Boolean.TRUE) && C(iterable)) {
            A(iterable, eVar, a0Var);
            return;
        }
        eVar.p2(iterable);
        A(iterable, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(Iterable<?> iterable, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        ro.o<Object> oVar;
        Iterator<?> it = iterable.iterator();
        if (it.hasNext()) {
            bp.h hVar = this.f32823g;
            Class<?> cls = null;
            ro.o<Object> oVarT = null;
            do {
                Object next = it.next();
                if (next == null) {
                    a0Var.F(eVar);
                } else {
                    ro.o<Object> oVar2 = this.f32824h;
                    if (oVar2 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            oVarT = a0Var.T(cls2, this.f32820d);
                            cls = cls2;
                        }
                        oVar = oVarT;
                    } else {
                        oVar = oVarT;
                        oVarT = oVar2;
                    }
                    if (hVar == null) {
                        oVarT.f(next, eVar, a0Var);
                    } else {
                        oVarT.g(next, eVar, a0Var, hVar);
                    }
                    oVarT = oVar;
                }
            } while (it.hasNext());
        }
    }

    @Override // gp.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public r B(ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        return new r(this, dVar, hVar, oVar, bool);
    }

    @Override // ep.h
    public ep.h<?> v(bp.h hVar) {
        return new r(this, this.f32820d, hVar, this.f32824h, this.f32822f);
    }

    public r(r rVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        super(rVar, dVar, hVar, oVar, bool);
    }
}
