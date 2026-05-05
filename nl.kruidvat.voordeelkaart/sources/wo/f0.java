package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.h;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Predicate;
import wo.d0;

/* JADX INFO: compiled from: StdKeyDeserializers.java */
/* JADX INFO: loaded from: classes4.dex */
public class f0 implements uo.q, Serializable {
    public static /* synthetic */ boolean b(yo.c cVar) {
        return (((yo.l) cVar.f90912a).v() == 1 && ((yo.l) cVar.f90912a).y(0) == String.class && cVar.f90913b != h.a.PROPERTIES) ? false : true;
    }

    private static ro.p c(ro.f fVar, yo.k kVar) {
        if (kVar instanceof yo.f) {
            Constructor<?> constructorB = ((yo.f) kVar).b();
            if (fVar.b()) {
                ip.h.g(constructorB, fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new d0.c(constructorB);
        }
        Method methodB = ((yo.l) kVar).b();
        if (fVar.b()) {
            ip.h.g(methodB, fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new d0.d(methodB);
    }

    private static yo.l d(List<yo.c<yo.l, h.a>> list) throws JsonMappingException {
        yo.l lVar = null;
        for (yo.c<yo.l, h.a> cVar : list) {
            if (cVar.f90913b != null) {
                if (lVar != null) {
                    throw new IllegalArgumentException("Multiple suitable annotated Creator factory methods to be used as the Key deserializer for type " + ip.h.Y(((yo.l) cVar.f90912a).k()));
                }
                lVar = (yo.l) cVar.f90912a;
            }
        }
        return lVar;
    }

    private static yo.c<yo.f, h.a> e(ro.c cVar) {
        for (yo.c<yo.f, h.a> cVar2 : cVar.u()) {
            yo.f fVar = (yo.f) cVar2.f90912a;
            if (fVar.v() == 1 && String.class == fVar.y(0)) {
                return cVar2;
            }
        }
        return null;
    }

    public static ro.p f(ro.f fVar, ro.k kVar, ro.l<?> lVar) {
        return new d0.a(kVar.q(), lVar);
    }

    public static ro.p g(ip.k kVar, ip.k kVar2) {
        return new d0.b(kVar, null, kVar2);
    }

    public static ro.p h(ip.k kVar, yo.l lVar, ip.k kVar2) {
        return new d0.b(kVar, lVar, kVar2);
    }

    public static ro.p i(ro.f fVar, ro.k kVar) throws JsonMappingException {
        ro.c cVarK0 = fVar.k0(kVar);
        yo.c<yo.f, h.a> cVarE = e(cVarK0);
        if (cVarE != null && cVarE.f90913b != null) {
            return c(fVar, (yo.k) cVarE.f90912a);
        }
        List<yo.c<yo.l, h.a>> listW = cVarK0.w();
        listW.removeIf(new Predicate() { // from class: wo.e0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f0.b((yo.c) obj);
            }
        });
        yo.l lVarD = d(listW);
        if (lVarD != null) {
            return c(fVar, lVarD);
        }
        if (cVarE != null) {
            return c(fVar, (yo.k) cVarE.f90912a);
        }
        if (listW.isEmpty()) {
            return null;
        }
        return c(fVar, (yo.k) listW.get(0).f90912a);
    }

    @Override // uo.q
    public ro.p a(ro.k kVar, ro.f fVar, ro.c cVar) throws JsonMappingException {
        Class<?> clsQ = kVar.q();
        if (clsQ.isPrimitive()) {
            clsQ = ip.h.p0(clsQ);
        }
        return d0.g(clsQ);
    }
}
