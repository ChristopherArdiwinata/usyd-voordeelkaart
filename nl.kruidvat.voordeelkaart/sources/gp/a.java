package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: ArraySerializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T> extends ep.h<T> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.d f32807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Boolean f32808d;

    protected a(Class<T> cls) {
        super(cls);
        this.f32807c = null;
        this.f32808d = null;
    }

    protected abstract void A(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException;

    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        k.d dVarP;
        if (dVar != null && (dVarP = p(a0Var, dVar, c())) != null) {
            Boolean boolE = dVarP.e(k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
            if (!Objects.equals(boolE, this.f32808d)) {
                return z(dVar, boolE);
            }
        }
        return this;
    }

    @Override // ro.o
    public final void g(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(t11, com.fasterxml.jackson.core.i.START_ARRAY));
        eVar.i0(t11);
        A(t11, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    protected final boolean y(ro.a0 a0Var) {
        Boolean bool = this.f32808d;
        return bool == null ? a0Var.n0(ro.z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : bool.booleanValue();
    }

    public abstract ro.o<?> z(ro.d dVar, Boolean bool);

    protected a(a<?> aVar, ro.d dVar, Boolean bool) {
        super(aVar.f32859a, false);
        this.f32807c = dVar;
        this.f32808d = bool;
    }
}
