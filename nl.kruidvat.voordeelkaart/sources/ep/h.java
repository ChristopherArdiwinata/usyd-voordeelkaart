package ep;

import gp.j0;

/* JADX INFO: compiled from: ContainerSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h<T> extends j0<T> {
    protected h(Class<T> cls) {
        super(cls);
    }

    protected abstract h<?> v(bp.h hVar);

    /* JADX WARN: Multi-variable type inference failed */
    public h<?> x(bp.h hVar) {
        return hVar == null ? this : v(hVar);
    }

    protected h(ro.k kVar) {
        super(kVar);
    }

    protected h(Class<?> cls, boolean z11) {
        super(cls, z11);
    }

    protected h(h<?> hVar) {
        super(hVar.f32859a, false);
    }
}
