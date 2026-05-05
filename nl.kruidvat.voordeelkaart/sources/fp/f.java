package fp;

import gp.c0;
import java.io.IOException;
import java.util.List;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: IndexedStringListSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public final class f extends c0<List<String>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f30567d = new f();

    protected f() {
        super(List.class);
    }

    private final void z(List<String> list, com.fasterxml.jackson.core.e eVar, a0 a0Var, int i11) throws IOException {
        for (int i12 = 0; i12 < i11; i12++) {
            try {
                String str = list.get(i12);
                if (str == null) {
                    a0Var.F(eVar);
                } else {
                    eVar.v2(str);
                }
            } catch (Exception e11) {
                t(a0Var, e11, list, i12);
                return;
            }
        }
    }

    @Override // ro.o
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(List<String> list, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(list, com.fasterxml.jackson.core.i.START_ARRAY));
        eVar.i0(list);
        z(list, eVar, a0Var, list.size());
        hVar.h(eVar, bVarG);
    }

    @Override // gp.c0
    public ro.o<?> v(ro.d dVar, Boolean bool) {
        return new f(this, bool);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void f(List<String> list, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        int size = list.size();
        if (size == 1 && ((this.f32827c == null && a0Var.n0(z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32827c == Boolean.TRUE)) {
            z(list, eVar, a0Var, 1);
            return;
        }
        eVar.q2(list, size);
        z(list, eVar, a0Var, size);
        eVar.d1();
    }

    public f(f fVar, Boolean bool) {
        super(fVar, bool);
    }
}
