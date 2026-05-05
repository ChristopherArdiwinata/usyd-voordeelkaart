package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import io.k0;
import io.o0;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ro.l;
import ro.p;
import vo.z;

/* JADX INFO: compiled from: DefaultDeserializationContext.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l extends ro.g implements Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected transient LinkedHashMap<k0.a, z> f76429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<o0> f76430n;

    /* JADX INFO: compiled from: DefaultDeserializationContext.java */
    public static final class a extends l {
        public a(o oVar) {
            super(oVar, (n) null);
        }

        @Override // uo.l
        public l Z0(ro.f fVar) {
            return new a(this, fVar);
        }

        @Override // uo.l
        public l a1(ro.f fVar, com.fasterxml.jackson.core.g gVar, ro.j jVar) {
            return new a(this, fVar, gVar, jVar);
        }

        private a(a aVar, ro.f fVar, com.fasterxml.jackson.core.g gVar, ro.j jVar) {
            super(aVar, fVar, gVar, jVar);
        }

        private a(a aVar, ro.f fVar) {
            super(aVar, fVar);
        }
    }

    protected l(o oVar, n nVar) {
        super(oVar, nVar);
    }

    @Override // ro.g
    public ro.l<Object> D(yo.b bVar, Object obj) throws JsonMappingException {
        ro.l<Object> lVar;
        if (obj == null) {
            return null;
        }
        if (obj instanceof ro.l) {
            lVar = (ro.l) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned deserializer definition of type " + obj.getClass().getName() + "; expected type JsonDeserializer or Class<JsonDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == l.a.class || ip.h.J(cls)) {
                return null;
            }
            if (!ro.l.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonDeserializer>");
            }
            this.f66119c.u();
            lVar = (ro.l) ip.h.l(cls, this.f66119c.b());
        }
        if (lVar instanceof s) {
            ((s) lVar).c(this);
        }
        return lVar;
    }

    @Override // ro.g
    public z M(Object obj, k0<?> k0Var, o0 o0Var) {
        o0 o0VarC = null;
        if (obj == null) {
            return null;
        }
        k0.a aVarF = k0Var.f(obj);
        LinkedHashMap<k0.a, z> linkedHashMap = this.f76429m;
        if (linkedHashMap == null) {
            this.f76429m = new LinkedHashMap<>();
        } else {
            z zVar = linkedHashMap.get(aVarF);
            if (zVar != null) {
                return zVar;
            }
        }
        List<o0> list = this.f76430n;
        if (list != null) {
            Iterator<o0> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o0 next = it.next();
                if (next.a(o0Var)) {
                    o0VarC = next;
                    break;
                }
            }
        } else {
            this.f76430n = new ArrayList(8);
        }
        if (o0VarC == null) {
            o0VarC = o0Var.c(this);
            this.f76430n.add(o0VarC);
        }
        z zVarB1 = b1(aVarF);
        zVarB1.g(o0VarC);
        this.f76429m.put(aVarF, zVarB1);
        return zVarB1;
    }

    protected Object X0(com.fasterxml.jackson.core.g gVar, ro.k kVar, ro.l<Object> lVar, Object obj) throws IOException {
        String strC = this.f66119c.L(kVar).c();
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.START_OBJECT;
        if (iVarZ != iVar) {
            O0(kVar, iVar, "Current token not START_OBJECT (needed to unwrap root name %s), but %s", ip.h.V(strC), gVar.z());
        }
        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
        com.fasterxml.jackson.core.i iVar2 = com.fasterxml.jackson.core.i.FIELD_NAME;
        if (iVarP2 != iVar2) {
            O0(kVar, iVar2, "Current token not FIELD_NAME (to contain expected root name %s), but %s", ip.h.V(strC), gVar.z());
        }
        String strU = gVar.u();
        if (!strC.equals(strU)) {
            K0(kVar, strU, "Root name (%s) does not match expected (%s) for type %s", ip.h.V(strU), ip.h.V(strC), ip.h.G(kVar));
        }
        gVar.p2();
        Object objE = obj == null ? lVar.e(gVar, this) : lVar.f(gVar, this, obj);
        com.fasterxml.jackson.core.i iVarP22 = gVar.p2();
        com.fasterxml.jackson.core.i iVar3 = com.fasterxml.jackson.core.i.END_OBJECT;
        if (iVarP22 != iVar3) {
            O0(kVar, iVar3, "Current token not END_OBJECT (to match wrapper object with root name %s), but %s", ip.h.V(strC), gVar.z());
        }
        return objE;
    }

    public void Y0() throws UnresolvedForwardReference {
        if (this.f76429m != null && t0(ro.h.FAIL_ON_UNRESOLVED_OBJECT_IDS)) {
            Iterator<Map.Entry<k0.a, z>> it = this.f76429m.entrySet().iterator();
            UnresolvedForwardReference unresolvedForwardReferenceZ = null;
            while (it.hasNext()) {
                z value = it.next().getValue();
                if (value.d() && !d1(value)) {
                    if (unresolvedForwardReferenceZ == null) {
                        unresolvedForwardReferenceZ = new UnresolvedForwardReference(Y(), "Unresolved forward references for: ").z();
                    }
                    Object obj = value.c().f39833c;
                    Iterator<z.a> itE = value.e();
                    while (itE.hasNext()) {
                        z.a next = itE.next();
                        unresolvedForwardReferenceZ.u(obj, next.a(), next.b());
                    }
                }
            }
            if (unresolvedForwardReferenceZ != null) {
                throw unresolvedForwardReferenceZ;
            }
        }
    }

    public abstract l Z0(ro.f fVar);

    public abstract l a1(ro.f fVar, com.fasterxml.jackson.core.g gVar, ro.j jVar);

    protected z b1(k0.a aVar) {
        return new z(aVar);
    }

    public Object c1(com.fasterxml.jackson.core.g gVar, ro.k kVar, ro.l<Object> lVar, Object obj) throws IOException {
        return this.f66119c.m0() ? X0(gVar, kVar, lVar, obj) : obj == null ? lVar.e(gVar, this) : lVar.f(gVar, this, obj);
    }

    protected boolean d1(z zVar) {
        return zVar.h(this);
    }

    @Override // ro.g
    public final ro.p w0(yo.b bVar, Object obj) throws JsonMappingException {
        ro.p pVar;
        if (obj == null) {
            return null;
        }
        if (obj instanceof ro.p) {
            pVar = (ro.p) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == p.a.class || ip.h.J(cls)) {
                return null;
            }
            if (!ro.p.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<KeyDeserializer>");
            }
            this.f66119c.u();
            pVar = (ro.p) ip.h.l(cls, this.f66119c.b());
        }
        if (pVar instanceof s) {
            ((s) pVar).c(this);
        }
        return pVar;
    }

    protected l(l lVar, ro.f fVar, com.fasterxml.jackson.core.g gVar, ro.j jVar) {
        super(lVar, fVar, gVar, jVar);
    }

    protected l(l lVar, ro.f fVar) {
        super(lVar, fVar);
    }
}
