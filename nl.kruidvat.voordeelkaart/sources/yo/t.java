package yo;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import yo.v;

/* JADX INFO: compiled from: BasicClassIntrospector.java */
/* JADX INFO: loaded from: classes4.dex */
public class t extends v implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f91061a = Object.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f91062b = String.class;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f91063c = ro.m.class;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final s f91064d = s.K(null, hp.m.c0(String.class), e.h(String.class));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final s f91065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final s f91066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final s f91067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final s f91068h;

    static {
        Class cls = Boolean.TYPE;
        f91065e = s.K(null, hp.m.c0(cls), e.h(cls));
        Class cls2 = Integer.TYPE;
        f91066f = s.K(null, hp.m.c0(cls2), e.h(cls2));
        Class cls3 = Long.TYPE;
        f91067g = s.K(null, hp.m.c0(cls3), e.h(cls3));
        f91068h = s.K(null, hp.m.c0(Object.class), e.h(Object.class));
    }

    protected s f(to.q<?> qVar, ro.k kVar) {
        if (h(kVar)) {
            return s.K(qVar, kVar, i(qVar, kVar, qVar));
        }
        return null;
    }

    protected s g(to.q<?> qVar, ro.k kVar) {
        Class<?> clsQ = kVar.q();
        if (clsQ.isPrimitive()) {
            if (clsQ == Integer.TYPE) {
                return f91066f;
            }
            if (clsQ == Long.TYPE) {
                return f91067g;
            }
            if (clsQ == Boolean.TYPE) {
                return f91065e;
            }
            return null;
        }
        if (!ip.h.N(clsQ)) {
            if (f91063c.isAssignableFrom(clsQ)) {
                return s.K(qVar, kVar, e.h(clsQ));
            }
            return null;
        }
        if (clsQ == f91061a) {
            return f91068h;
        }
        if (clsQ == f91062b) {
            return f91064d;
        }
        if (clsQ == Integer.class) {
            return f91066f;
        }
        if (clsQ == Long.class) {
            return f91067g;
        }
        if (clsQ == Boolean.class) {
            return f91065e;
        }
        return null;
    }

    protected boolean h(ro.k kVar) {
        if (kVar.E() && !kVar.B()) {
            Class<?> clsQ = kVar.q();
            if (ip.h.N(clsQ) && (Collection.class.isAssignableFrom(clsQ) || Map.class.isAssignableFrom(clsQ))) {
                return true;
            }
        }
        return false;
    }

    protected d i(to.q<?> qVar, ro.k kVar, v.a aVar) {
        return e.i(qVar, kVar, aVar);
    }

    protected f0 j(to.q<?> qVar, ro.k kVar, v.a aVar, boolean z11) {
        d dVarI = i(qVar, kVar, aVar);
        return l(qVar, dVarI, kVar, z11, kVar.M() ? qVar.f().c(qVar, dVarI) : qVar.f().b(qVar, dVarI));
    }

    protected f0 k(to.q<?> qVar, ro.k kVar, v.a aVar, ro.c cVar, boolean z11) {
        d dVarI = i(qVar, kVar, aVar);
        return l(qVar, dVarI, kVar, z11, qVar.f().a(qVar, dVarI, cVar));
    }

    protected f0 l(to.q<?> qVar, d dVar, ro.k kVar, boolean z11, a aVar) {
        return new f0(qVar, z11, kVar, dVar, aVar);
    }

    @Override // yo.v
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public s a(to.q<?> qVar, ro.k kVar, v.a aVar) {
        s sVarG = g(qVar, kVar);
        return sVarG == null ? s.K(qVar, kVar, i(qVar, kVar, aVar)) : sVarG;
    }

    @Override // yo.v
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public s b(ro.f fVar, ro.k kVar, v.a aVar) {
        s sVarG = g(fVar, kVar);
        return (sVarG == null && (sVarG = f(fVar, kVar)) == null) ? s.J(j(fVar, kVar, aVar, false)) : sVarG;
    }

    @Override // yo.v
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public s c(ro.f fVar, ro.k kVar, v.a aVar) {
        s sVarG = g(fVar, kVar);
        return (sVarG == null && (sVarG = f(fVar, kVar)) == null) ? s.J(j(fVar, kVar, aVar, false)) : sVarG;
    }

    @Override // yo.v
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public s d(ro.f fVar, ro.k kVar, v.a aVar, ro.c cVar) {
        return s.J(k(fVar, kVar, aVar, cVar, false));
    }

    @Override // yo.v
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public s e(ro.y yVar, ro.k kVar, v.a aVar) {
        s sVarG = g(yVar, kVar);
        return (sVarG == null && (sVarG = f(yVar, kVar)) == null) ? s.L(j(yVar, kVar, aVar, true)) : sVarG;
    }
}
