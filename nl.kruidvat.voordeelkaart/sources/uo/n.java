package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.Serializable;
import java.util.HashMap;
import ro.l;
import wo.b0;

/* JADX INFO: compiled from: DeserializerCache.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ip.p<ro.k, ro.l<Object>> f76432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final HashMap<ro.k, ro.l<Object>> f76433b;

    public n() {
        this(2000);
    }

    private boolean h(ro.k kVar) {
        if (!kVar.E()) {
            return false;
        }
        ro.k kVarK = kVar.k();
        if (kVarK == null || (kVarK.u() == null && kVarK.t() == null)) {
            return kVar.K() && kVar.p().u() != null;
        }
        return true;
    }

    private Class<?> i(Object obj, String str, Class<?> cls) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Class) {
            Class<?> cls2 = (Class) obj;
            if (cls2 == cls || ip.h.J(cls2)) {
                return null;
            }
            return cls2;
        }
        throw new IllegalStateException("AnnotationIntrospector." + str + "() returned value of type " + obj.getClass().getName() + ": expected type JsonSerializer or Class<JsonSerializer> instead");
    }

    private ro.k o(ro.g gVar, yo.b bVar, ro.k kVar) throws JsonMappingException {
        Object objF;
        ro.l<Object> lVarD;
        ro.k kVarP;
        Object objV;
        ro.p pVarW0;
        ro.b bVarP = gVar.P();
        if (bVarP == null) {
            return kVar;
        }
        if (kVar.K() && (kVarP = kVar.p()) != null && kVarP.u() == null && (objV = bVarP.v(bVar)) != null && (pVarW0 = gVar.w0(bVar, objV)) != null) {
            kVar = ((hp.h) kVar).f0(pVarW0);
        }
        ro.k kVarK = kVar.k();
        if (kVarK != null && kVarK.u() == null && (objF = bVarP.f(bVar)) != null) {
            if (objF instanceof ro.l) {
                lVarD = (ro.l) objF;
            } else {
                Class<?> clsI = i(objF, "findContentDeserializer", l.a.class);
                lVarD = clsI != null ? gVar.D(bVar, clsI) : null;
            }
            if (lVarD != null) {
                kVar = kVar.U(lVarD);
            }
        }
        return bVarP.w0(gVar.k(), bVar, kVar);
    }

    protected ro.l<Object> a(ro.g gVar, o oVar, ro.k kVar) throws JsonMappingException {
        ro.l<Object> lVarC;
        try {
            lVarC = c(gVar, oVar, kVar);
        } catch (IllegalArgumentException e11) {
            gVar.q(kVar, ip.h.o(e11));
            lVarC = null;
        }
        if (lVarC == null) {
            return null;
        }
        boolean z11 = !h(kVar) && lVarC.p();
        if (lVarC instanceof s) {
            this.f76433b.put(kVar, lVarC);
            ((s) lVarC).c(gVar);
            this.f76433b.remove(kVar);
        }
        if (z11) {
            this.f76432a.b(kVar, lVarC);
        }
        return lVarC;
    }

    protected ro.l<Object> b(ro.g gVar, o oVar, ro.k kVar) throws JsonMappingException {
        ro.l<Object> lVar;
        synchronized (this.f76433b) {
            try {
                ro.l<Object> lVarE = e(kVar);
                if (lVarE != null) {
                    return lVarE;
                }
                int size = this.f76433b.size();
                if (size > 0 && (lVar = this.f76433b.get(kVar)) != null) {
                    return lVar;
                }
                try {
                    return a(gVar, oVar, kVar);
                } finally {
                    if (size == 0 && this.f76433b.size() > 0) {
                        this.f76433b.clear();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected ro.l<Object> c(ro.g gVar, o oVar, ro.k kVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        if (kVar.A() || kVar.K() || kVar.C()) {
            kVar = oVar.m(fVarK, kVar);
        }
        ro.c cVarI0 = fVarK.i0(kVar);
        ro.l<Object> lVarL = l(gVar, cVarI0.s());
        if (lVarL != null) {
            return lVarL;
        }
        ro.k kVarO = o(gVar, cVarI0.s(), kVar);
        if (kVarO != kVar) {
            cVarI0 = fVarK.i0(kVarO);
            kVar = kVarO;
        }
        Class<?> clsL = cVarI0.l();
        if (clsL != null) {
            return oVar.c(gVar, kVar, cVarI0, clsL);
        }
        ip.j<Object, Object> jVarF = cVarI0.f();
        if (jVarF == null) {
            return d(gVar, oVar, kVar, cVarI0);
        }
        ro.k kVarB = jVarF.b(gVar.l());
        if (!kVarB.z(kVar.q())) {
            cVarI0 = fVarK.i0(kVarB);
        }
        return new b0(jVarF, kVarB, d(gVar, oVar, kVarB, cVarI0));
    }

    protected ro.l<?> d(ro.g gVar, o oVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        if (kVar.G()) {
            return oVar.f(gVar, kVar, cVar);
        }
        if (kVar.E()) {
            if (kVar.B()) {
                return oVar.a(gVar, (hp.a) kVar, cVar);
            }
            if (kVar.K() && cVar.g(null).i() != k.c.OBJECT) {
                hp.h hVar = (hp.h) kVar;
                return hVar instanceof hp.i ? oVar.h(gVar, (hp.i) hVar, cVar) : oVar.i(gVar, hVar, cVar);
            }
            if (kVar.C() && cVar.g(null).i() != k.c.OBJECT) {
                hp.d dVar = (hp.d) kVar;
                return dVar instanceof hp.e ? oVar.d(gVar, (hp.e) dVar, cVar) : oVar.e(gVar, dVar, cVar);
            }
        }
        return kVar.d() ? oVar.j(gVar, (hp.k) kVar, cVar) : ro.m.class.isAssignableFrom(kVar.q()) ? oVar.k(fVarK, kVar, cVar) : oVar.b(gVar, kVar, cVar);
    }

    protected ro.l<Object> e(ro.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Null JavaType passed");
        }
        if (h(kVar)) {
            return null;
        }
        return this.f76432a.get(kVar);
    }

    protected ro.p f(ro.g gVar, ro.k kVar) throws JsonMappingException {
        return (ro.p) gVar.q(kVar, "Cannot find a (Map) Key deserializer for type " + kVar);
    }

    protected ro.l<Object> g(ro.g gVar, ro.k kVar) throws JsonMappingException {
        if (ip.h.L(kVar.q())) {
            return (ro.l) gVar.q(kVar, "Cannot find a Value deserializer for type " + kVar);
        }
        return (ro.l) gVar.q(kVar, "Cannot find a Value deserializer for abstract type " + kVar);
    }

    protected ip.j<Object, Object> j(ro.g gVar, yo.b bVar) throws JsonMappingException {
        Object objL = gVar.P().l(bVar);
        if (objL == null) {
            return null;
        }
        return gVar.j(bVar, objL);
    }

    protected ro.l<Object> k(ro.g gVar, yo.b bVar, ro.l<Object> lVar) throws JsonMappingException {
        ip.j<Object, Object> jVarJ = j(gVar, bVar);
        return jVarJ == null ? lVar : new b0(jVarJ, jVarJ.b(gVar.l()), lVar);
    }

    protected ro.l<Object> l(ro.g gVar, yo.b bVar) throws JsonMappingException {
        Object objM = gVar.P().m(bVar);
        if (objM == null) {
            return null;
        }
        return k(gVar, bVar, gVar.D(bVar, objM));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ro.p m(ro.g gVar, o oVar, ro.k kVar) throws JsonMappingException {
        ro.p pVarG = oVar.g(gVar, kVar);
        if (pVarG == 0) {
            return f(gVar, kVar);
        }
        if (pVarG instanceof s) {
            ((s) pVarG).c(gVar);
        }
        return pVarG;
    }

    public ro.l<Object> n(ro.g gVar, o oVar, ro.k kVar) throws JsonMappingException {
        ro.l<Object> lVarE = e(kVar);
        if (lVarE != null) {
            return lVarE;
        }
        ro.l<Object> lVarB = b(gVar, oVar, kVar);
        return lVarB == null ? g(gVar, kVar) : lVarB;
    }

    public n(int i11) {
        this.f76433b = new HashMap<>(8);
        this.f76432a = new ip.p<>(Math.min(64, i11 >> 2), i11);
    }
}
