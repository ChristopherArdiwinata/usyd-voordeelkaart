package fp;

import java.io.IOException;
import java.util.List;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: IndexedListSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public final class e extends gp.b<List<?>> {
    public e(ro.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        super((Class<?>) List.class, kVar, z11, hVar, oVar);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean d(a0 a0Var, List<?> list) {
        return list.isEmpty();
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void f(List<?> list, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        int size = list.size();
        if (size == 1 && ((this.f32822f == null && a0Var.n0(z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32822f == Boolean.TRUE)) {
            A(list, eVar, a0Var);
            return;
        }
        eVar.q2(list, size);
        A(list, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void A(List<?> list, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        ro.o<Object> oVar = this.f32824h;
        if (oVar != null) {
            F(list, eVar, a0Var, oVar);
            return;
        }
        if (this.f32823g != null) {
            G(list, eVar, a0Var);
            return;
        }
        int size = list.size();
        if (size == 0) {
            return;
        }
        int i11 = 0;
        try {
            k kVar = this.f32825i;
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj == null) {
                    a0Var.F(eVar);
                } else {
                    Class<?> cls = obj.getClass();
                    ro.o<Object> oVarJ = kVar.j(cls);
                    if (oVarJ == null) {
                        oVarJ = this.f32819c.x() ? z(kVar, a0Var.B(this.f32819c, cls), a0Var) : y(kVar, cls, a0Var);
                        kVar = this.f32825i;
                    }
                    oVarJ.f(obj, eVar, a0Var);
                }
                i11++;
            }
        } catch (Exception e11) {
            t(a0Var, e11, list, i11);
        }
    }

    public void F(List<?> list, com.fasterxml.jackson.core.e eVar, a0 a0Var, ro.o<Object> oVar) throws IOException {
        int size = list.size();
        if (size == 0) {
            return;
        }
        bp.h hVar = this.f32823g;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj == null) {
                try {
                    a0Var.F(eVar);
                } catch (Exception e11) {
                    t(a0Var, e11, list, i11);
                }
            } else if (hVar == null) {
                oVar.f(obj, eVar, a0Var);
            } else {
                oVar.g(obj, eVar, a0Var, hVar);
            }
        }
    }

    public void G(List<?> list, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        int size = list.size();
        if (size == 0) {
            return;
        }
        int i11 = 0;
        try {
            bp.h hVar = this.f32823g;
            k kVar = this.f32825i;
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj == null) {
                    a0Var.F(eVar);
                } else {
                    Class<?> cls = obj.getClass();
                    ro.o<Object> oVarJ = kVar.j(cls);
                    if (oVarJ == null) {
                        oVarJ = this.f32819c.x() ? z(kVar, a0Var.B(this.f32819c, cls), a0Var) : y(kVar, cls, a0Var);
                        kVar = this.f32825i;
                    }
                    oVarJ.g(obj, eVar, a0Var, hVar);
                }
                i11++;
            }
        } catch (Exception e11) {
            t(a0Var, e11, list, i11);
        }
    }

    @Override // gp.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public e B(ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        return new e(this, dVar, hVar, oVar, bool);
    }

    @Override // ep.h
    public ep.h<?> v(bp.h hVar) {
        return new e(this, this.f32820d, hVar, this.f32824h, this.f32822f);
    }

    public e(e eVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        super(eVar, dVar, hVar, oVar, bool);
    }
}
