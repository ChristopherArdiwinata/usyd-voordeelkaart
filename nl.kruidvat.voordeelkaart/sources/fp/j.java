package fp;

import io.k0;
import io.n0;
import yo.e0;

/* JADX INFO: compiled from: PropertyBasedObjectIdGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ep.c f30586b;

    public j(e0 e0Var, ep.c cVar) {
        this(e0Var.f(), cVar);
    }

    @Override // io.n0, io.l0, io.k0
    public boolean a(k0<?> k0Var) {
        if (k0Var.getClass() == getClass()) {
            j jVar = (j) k0Var;
            if (jVar.d() == this.f39835a && jVar.f30586b == this.f30586b) {
                return true;
            }
        }
        return false;
    }

    @Override // io.k0
    public k0<Object> b(Class<?> cls) {
        return cls == this.f39835a ? this : new j(cls, this.f30586b);
    }

    @Override // io.k0
    public Object c(Object obj) {
        try {
            return this.f30586b.n(obj);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new IllegalStateException("Problem accessing property '" + this.f30586b.getName() + "': " + e12.getMessage(), e12);
        }
    }

    @Override // io.k0
    public k0.a f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new k0.a(getClass(), this.f39835a, obj);
    }

    protected j(Class<?> cls, ep.c cVar) {
        super(cls);
        this.f30586b = cVar;
    }

    @Override // io.k0
    public k0<Object> h(Object obj) {
        return this;
    }
}
