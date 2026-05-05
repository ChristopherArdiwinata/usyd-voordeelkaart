package gp;

import java.io.IOException;
import java.util.EnumSet;

/* JADX INFO: compiled from: EnumSetSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class n extends b<EnumSet<? extends Enum<?>>> {
    public n(ro.k kVar) {
        super((Class<?>) EnumSet.class, kVar, true, (bp.h) null, (ro.o<Object>) null);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, EnumSet<? extends Enum<?>> enumSet) {
        return enumSet.isEmpty();
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void f(EnumSet<? extends Enum<?>> enumSet, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        int size = enumSet.size();
        if (size == 1 && ((this.f32822f == null && a0Var.n0(ro.z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32822f == Boolean.TRUE)) {
            A(enumSet, eVar, a0Var);
            return;
        }
        eVar.q2(enumSet, size);
        A(enumSet, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(EnumSet<? extends Enum<?>> enumSet, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        ro.o<Object> oVarH = this.f32824h;
        for (Enum<?> r12 : enumSet) {
            if (oVarH == null) {
                oVarH = a0Var.H(r12.getDeclaringClass(), this.f32820d);
            }
            oVarH.f(r12, eVar, a0Var);
        }
    }

    @Override // gp.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public n B(ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        return new n(this, dVar, hVar, oVar, bool);
    }

    public n(n nVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        super(nVar, dVar, hVar, oVar, bool);
    }

    @Override // ep.h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public n v(bp.h hVar) {
        return this;
    }
}
