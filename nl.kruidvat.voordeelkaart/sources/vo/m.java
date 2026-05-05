package vo;

import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import uo.u;

/* JADX INFO: compiled from: ManagedReferenceProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends u.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final String f81449p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final boolean f81450q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final uo.u f81451r;

    public m(uo.u uVar, String str, uo.u uVar2, boolean z11) {
        super(uVar);
        this.f81449p = str;
        this.f81451r = uVar2;
        this.f81450q = z11;
    }

    @Override // uo.u.a, uo.u
    public final void E(Object obj, Object obj2) throws IOException {
        F(obj, obj2);
    }

    @Override // uo.u.a, uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            if (!this.f81450q) {
                this.f81451r.E(obj2, obj);
            } else if (obj2 instanceof Object[]) {
                for (Object obj3 : (Object[]) obj2) {
                    if (obj3 != null) {
                        this.f81451r.E(obj3, obj);
                    }
                }
            } else if (obj2 instanceof Collection) {
                for (Object obj4 : (Collection) obj2) {
                    if (obj4 != null) {
                        this.f81451r.E(obj4, obj);
                    }
                }
            } else {
                if (!(obj2 instanceof Map)) {
                    throw new IllegalStateException("Unsupported container type (" + obj2.getClass().getName() + ") when resolving reference '" + this.f81449p + "'");
                }
                for (Object obj5 : ((Map) obj2).values()) {
                    if (obj5 != null) {
                        this.f81451r.E(obj5, obj);
                    }
                }
            }
        }
        return this.f76459o.F(obj, obj2);
    }

    @Override // uo.u.a
    protected uo.u P(uo.u uVar) {
        throw new IllegalStateException("Should never try to reset delegate");
    }

    @Override // uo.u
    public void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        E(obj, this.f76459o.k(gVar, gVar2));
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        return F(obj, k(gVar, gVar2));
    }

    @Override // uo.u.a, uo.u
    public void o(ro.f fVar) {
        this.f76459o.o(fVar);
        this.f81451r.o(fVar);
    }
}
