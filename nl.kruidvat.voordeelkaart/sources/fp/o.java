package fp;

import gp.c0;
import java.io.IOException;
import java.util.Collection;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: StringCollectionSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class o extends c0<Collection<String>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f30614d = new o();

    protected o() {
        super(Collection.class);
    }

    private final void z(Collection<String> collection, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        int i11 = 0;
        try {
            for (String str : collection) {
                if (str == null) {
                    a0Var.F(eVar);
                } else {
                    eVar.v2(str);
                }
                i11++;
            }
        } catch (Exception e11) {
            t(a0Var, e11, collection, i11);
        }
    }

    @Override // ro.o
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(Collection<String> collection, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(collection, com.fasterxml.jackson.core.i.START_ARRAY));
        eVar.i0(collection);
        z(collection, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    @Override // gp.c0
    public ro.o<?> v(ro.d dVar, Boolean bool) {
        return new o(this, bool);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void f(Collection<String> collection, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        int size = collection.size();
        if (size == 1 && ((this.f32827c == null && a0Var.n0(z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32827c == Boolean.TRUE)) {
            z(collection, eVar, a0Var);
            return;
        }
        eVar.q2(collection, size);
        z(collection, eVar, a0Var);
        eVar.d1();
    }

    protected o(o oVar, Boolean bool) {
        super(oVar, bool);
    }
}
