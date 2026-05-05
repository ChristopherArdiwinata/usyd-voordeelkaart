package gp;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: CollectionSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends b<Collection<?>> {
    public j(ro.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        super((Class<?>) Collection.class, kVar, z11, hVar, oVar);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, Collection<?> collection) {
        return collection.isEmpty();
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void f(Collection<?> collection, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        int size = collection.size();
        if (size == 1 && ((this.f32822f == null && a0Var.n0(ro.z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32822f == Boolean.TRUE)) {
            A(collection, eVar, a0Var);
            return;
        }
        eVar.q2(collection, size);
        A(collection, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void A(Collection<?> collection, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.i0(collection);
        ro.o<Object> oVar = this.f32824h;
        if (oVar != null) {
            F(collection, eVar, a0Var, oVar);
            return;
        }
        Iterator<?> it = collection.iterator();
        if (it.hasNext()) {
            fp.k kVar = this.f32825i;
            bp.h hVar = this.f32823g;
            int i11 = 0;
            do {
                try {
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
                    i11++;
                } catch (Exception e11) {
                    t(a0Var, e11, collection, i11);
                    return;
                }
            } while (it.hasNext());
        }
    }

    public void F(Collection<?> collection, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, ro.o<Object> oVar) throws IOException {
        Iterator<?> it = collection.iterator();
        if (it.hasNext()) {
            bp.h hVar = this.f32823g;
            int i11 = 0;
            do {
                Object next = it.next();
                if (next == null) {
                    try {
                        a0Var.F(eVar);
                    } catch (Exception e11) {
                        t(a0Var, e11, collection, i11);
                    }
                } else if (hVar == null) {
                    oVar.f(next, eVar, a0Var);
                } else {
                    oVar.g(next, eVar, a0Var, hVar);
                }
                i11++;
            } while (it.hasNext());
        }
    }

    @Override // gp.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public j B(ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        return new j(this, dVar, hVar, oVar, bool);
    }

    @Override // ep.h
    public ep.h<?> v(bp.h hVar) {
        return new j(this, this.f32820d, hVar, this.f32824h, this.f32822f);
    }

    public j(j jVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        super(jVar, dVar, hVar, oVar, bool);
    }
}
