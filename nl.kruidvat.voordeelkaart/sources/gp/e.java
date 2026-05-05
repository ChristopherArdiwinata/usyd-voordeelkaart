package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;

/* JADX INFO: compiled from: BooleanSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public final class e extends i0<Object> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f32846c;

    /* JADX INFO: compiled from: BooleanSerializer.java */
    static final class a extends i0<Object> implements ep.i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final boolean f32847c;

        public a(boolean z11) {
            super(z11 ? Boolean.TYPE : Boolean.class, false);
            this.f32847c = z11;
        }

        @Override // ep.i
        public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
            k.d dVarP = p(a0Var, dVar, Boolean.class);
            return (dVarP == null || dVarP.i().a()) ? this : new e(this.f32847c);
        }

        @Override // gp.j0, ro.o
        public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.Y1(!Boolean.FALSE.equals(obj) ? 1 : 0);
        }

        @Override // gp.i0, ro.o
        public final void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
            eVar.b1(Boolean.TRUE.equals(obj));
        }
    }

    public e(boolean z11) {
        super(z11 ? Boolean.TYPE : Boolean.class, false);
        this.f32846c = z11;
    }

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        k.d dVarP = p(a0Var, dVar, c());
        if (dVarP != null) {
            k.c cVarI = dVarP.i();
            if (cVarI.a()) {
                return new a(this.f32846c);
            }
            if (cVarI == k.c.STRING) {
                return new n0(this.f32859a);
            }
        }
        return this;
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.b1(Boolean.TRUE.equals(obj));
    }

    @Override // gp.i0, ro.o
    public final void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        eVar.b1(Boolean.TRUE.equals(obj));
    }
}
