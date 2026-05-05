package gp;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import io.r;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: StdSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j0<T> extends ro.o<T> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f32858b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Class<T> f32859a;

    protected j0(Class<T> cls) {
        this.f32859a = cls;
    }

    protected static final boolean j(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    protected static final boolean k(Collection<?> collection) {
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    @Override // ro.o
    public Class<T> c() {
        return this.f32859a;
    }

    @Override // ro.o
    public abstract void f(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException;

    protected ro.o<?> l(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        Object objG;
        if (dVar == null) {
            return null;
        }
        yo.k kVarA = dVar.a();
        ro.b bVarX = a0Var.X();
        if (kVarA == null || (objG = bVarX.g(kVarA)) == null) {
            return null;
        }
        return a0Var.v0(kVarA, objG);
    }

    protected ro.o<?> m(ro.a0 a0Var, ro.d dVar, ro.o<?> oVar) throws JsonMappingException {
        Object obj = f32858b;
        Map identityHashMap = (Map) a0Var.Y(obj);
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            a0Var.w0(obj, identityHashMap);
        } else if (identityHashMap.get(dVar) != null) {
            return oVar;
        }
        identityHashMap.put(dVar, Boolean.TRUE);
        try {
            ro.o<?> oVarN = n(a0Var, dVar, oVar);
            return oVarN != null ? a0Var.j0(oVarN, dVar) : oVar;
        } finally {
            identityHashMap.remove(dVar);
        }
    }

    @Deprecated
    protected ro.o<?> n(ro.a0 a0Var, ro.d dVar, ro.o<?> oVar) throws JsonMappingException {
        yo.k kVarA;
        Object objV;
        ro.b bVarX = a0Var.X();
        if (!j(bVarX, dVar) || (kVarA = dVar.a()) == null || (objV = bVarX.V(kVarA)) == null) {
            return oVar;
        }
        ip.j<Object, Object> jVarJ = a0Var.j(dVar.a(), objV);
        ro.k kVarA2 = jVarJ.a(a0Var.l());
        if (oVar == null && !kVarA2.J()) {
            oVar = a0Var.U(kVarA2);
        }
        return new e0(jVarJ, kVarA2, oVar);
    }

    protected Boolean o(ro.a0 a0Var, ro.d dVar, Class<?> cls, k.a aVar) {
        k.d dVarP = p(a0Var, dVar, cls);
        if (dVarP != null) {
            return dVarP.e(aVar);
        }
        return null;
    }

    protected k.d p(ro.a0 a0Var, ro.d dVar, Class<?> cls) {
        return dVar != null ? dVar.c(a0Var.k(), cls) : a0Var.b0(cls);
    }

    protected r.b q(ro.a0 a0Var, ro.d dVar, Class<?> cls) {
        return dVar != null ? dVar.b(a0Var.k(), cls) : a0Var.c0(cls);
    }

    protected ep.m r(ro.a0 a0Var, Object obj, Object obj2) throws JsonMappingException {
        a0Var.d0();
        return (ep.m) a0Var.p(c(), "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured");
    }

    protected boolean s(ro.o<?> oVar) {
        return ip.h.P(oVar);
    }

    public void t(ro.a0 a0Var, Throwable th2, Object obj, int i11) throws IOException {
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ip.h.i0(th2);
        boolean z11 = a0Var == null || a0Var.n0(ro.z.WRAP_EXCEPTIONS);
        if (th2 instanceof IOException) {
            if (!z11 || !(th2 instanceof JacksonException)) {
                throw ((IOException) th2);
            }
        } else if (!z11) {
            ip.h.k0(th2);
        }
        throw JsonMappingException.s(th2, obj, i11);
    }

    public void u(ro.a0 a0Var, Throwable th2, Object obj, String str) throws IOException {
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ip.h.i0(th2);
        boolean z11 = a0Var == null || a0Var.n0(ro.z.WRAP_EXCEPTIONS);
        if (th2 instanceof IOException) {
            if (!z11 || !(th2 instanceof JacksonException)) {
                throw ((IOException) th2);
            }
        } else if (!z11) {
            ip.h.k0(th2);
        }
        throw JsonMappingException.t(th2, obj, str);
    }

    protected j0(ro.k kVar) {
        this.f32859a = (Class<T>) kVar.q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected j0(Class<?> cls, boolean z11) {
        this.f32859a = cls;
    }

    protected j0(j0<?> j0Var) {
        this.f32859a = (Class<T>) j0Var.f32859a;
    }
}
