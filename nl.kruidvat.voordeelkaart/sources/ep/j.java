package ep;

import com.fasterxml.jackson.databind.JsonMappingException;
import fp.u;
import io.k0;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import ro.a0;
import ro.o;
import ro.w;
import ro.y;
import ro.z;

/* JADX INFO: compiled from: DefaultSerializerProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends a0 implements Serializable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected transient Map<Object, u> f26684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected transient ArrayList<k0<?>> f26685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected transient com.fasterxml.jackson.core.e f26686q;

    /* JADX INFO: compiled from: DefaultSerializerProvider.java */
    public static final class a extends j {
        public a() {
        }

        @Override // ep.j
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public a C0(y yVar, q qVar) {
            return new a(this, yVar, qVar);
        }

        protected a(a0 a0Var, y yVar, q qVar) {
            super(a0Var, yVar, qVar);
        }
    }

    protected j() {
    }

    private IOException B0(com.fasterxml.jackson.core.e eVar, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String strO = ip.h.o(exc);
        if (strO == null) {
            strO = "[no message for " + exc.getClass().getName() + "]";
        }
        return new JsonMappingException(eVar, strO, exc);
    }

    private final void y0(com.fasterxml.jackson.core.e eVar, Object obj, ro.o<Object> oVar) throws IOException {
        try {
            oVar.f(obj, eVar, this);
        } catch (Exception e11) {
            throw B0(eVar, e11);
        }
    }

    private final void z0(com.fasterxml.jackson.core.e eVar, Object obj, ro.o<Object> oVar, w wVar) throws IOException {
        try {
            eVar.r2();
            eVar.T1(wVar.i(this.f66090a));
            oVar.f(obj, eVar, this);
            eVar.R1();
        } catch (Exception e11) {
            throw B0(eVar, e11);
        }
    }

    protected void A0(com.fasterxml.jackson.core.e eVar) throws IOException {
        try {
            a0().f(null, eVar, this);
        } catch (Exception e11) {
            throw B0(eVar, e11);
        }
    }

    public abstract j C0(y yVar, q qVar);

    public void D0(com.fasterxml.jackson.core.e eVar, Object obj, ro.k kVar, ro.o<Object> oVar, bp.h hVar) throws IOException {
        boolean zF0;
        this.f26686q = eVar;
        if (obj == null) {
            A0(eVar);
            return;
        }
        if (kVar != null && !kVar.q().isAssignableFrom(obj.getClass())) {
            z(obj, kVar);
        }
        if (oVar == null) {
            oVar = (kVar == null || !kVar.E()) ? T(obj.getClass(), null) : V(kVar, null);
        }
        w wVarV = this.f66090a.V();
        if (wVarV == null) {
            zF0 = this.f66090a.f0(z.WRAP_ROOT_VALUE);
            if (zF0) {
                eVar.r2();
                eVar.T1(this.f66090a.K(obj.getClass()).i(this.f66090a));
            }
        } else if (wVarV.h()) {
            zF0 = false;
        } else {
            eVar.r2();
            eVar.U1(wVarV.c());
            zF0 = true;
        }
        try {
            oVar.g(obj, eVar, this, hVar);
            if (zF0) {
                eVar.R1();
            }
        } catch (Exception e11) {
            throw B0(eVar, e11);
        }
    }

    public void E0(com.fasterxml.jackson.core.e eVar, Object obj) throws IOException {
        this.f26686q = eVar;
        if (obj == null) {
            A0(eVar);
            return;
        }
        Class<?> cls = obj.getClass();
        ro.o<Object> oVarQ = Q(cls, true, null);
        w wVarV = this.f66090a.V();
        if (wVarV == null) {
            if (this.f66090a.f0(z.WRAP_ROOT_VALUE)) {
                z0(eVar, obj, oVarQ, this.f66090a.K(cls));
                return;
            }
        } else if (!wVarV.h()) {
            z0(eVar, obj, oVarQ, wVarV);
            return;
        }
        y0(eVar, obj, oVarQ);
    }

    public void F0(com.fasterxml.jackson.core.e eVar, Object obj, ro.k kVar) throws IOException {
        this.f26686q = eVar;
        if (obj == null) {
            A0(eVar);
            return;
        }
        if (!kVar.q().isAssignableFrom(obj.getClass())) {
            z(obj, kVar);
        }
        ro.o<Object> oVarR = R(kVar, true, null);
        w wVarV = this.f66090a.V();
        if (wVarV == null) {
            if (this.f66090a.f0(z.WRAP_ROOT_VALUE)) {
                z0(eVar, obj, oVarR, this.f66090a.L(kVar));
                return;
            }
        } else if (!wVarV.h()) {
            z0(eVar, obj, oVarR, wVarV);
            return;
        }
        y0(eVar, obj, oVarR);
    }

    public void G0(com.fasterxml.jackson.core.e eVar, Object obj, ro.k kVar, ro.o<Object> oVar) throws IOException {
        this.f26686q = eVar;
        if (obj == null) {
            A0(eVar);
            return;
        }
        if (kVar != null && !kVar.q().isAssignableFrom(obj.getClass())) {
            z(obj, kVar);
        }
        if (oVar == null) {
            oVar = R(kVar, true, null);
        }
        w wVarV = this.f66090a.V();
        if (wVarV == null) {
            if (this.f66090a.f0(z.WRAP_ROOT_VALUE)) {
                z0(eVar, obj, oVar, kVar == null ? this.f66090a.K(obj.getClass()) : this.f66090a.L(kVar));
                return;
            }
        } else if (!wVarV.h()) {
            z0(eVar, obj, oVar, wVarV);
            return;
        }
        y0(eVar, obj, oVar);
    }

    @Override // ro.a0
    public u N(Object obj, k0<?> k0Var) {
        k0<?> k0VarH;
        Map<Object, u> map = this.f26684o;
        if (map == null) {
            this.f26684o = x0();
        } else {
            u uVar = map.get(obj);
            if (uVar != null) {
                return uVar;
            }
        }
        ArrayList<k0<?>> arrayList = this.f26685p;
        if (arrayList == null) {
            this.f26685p = new ArrayList<>(8);
        } else {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                k0VarH = this.f26685p.get(i11);
                if (k0VarH.a(k0Var)) {
                    break;
                }
            }
        }
        k0VarH = null;
        if (k0VarH == null) {
            k0VarH = k0Var.h(this);
            this.f26685p.add(k0VarH);
        }
        u uVar2 = new u(k0VarH);
        this.f26684o.put(obj, uVar2);
        return uVar2;
    }

    @Override // ro.a0
    public com.fasterxml.jackson.core.e e0() {
        return this.f26686q;
    }

    @Override // ro.a0
    public Object k0(yo.u uVar, Class<?> cls) {
        if (cls == null) {
            return null;
        }
        this.f66090a.u();
        return ip.h.l(cls, this.f66090a.b());
    }

    @Override // ro.a0
    public boolean l0(Object obj) throws JsonMappingException {
        if (obj == null) {
            return true;
        }
        try {
            return obj.equals(null);
        } catch (Exception e11) {
            q0(obj.getClass(), String.format("Problem determining whether filter of type '%s' should filter out `null` values: (%s) %s", obj.getClass().getName(), e11.getClass().getName(), ip.h.o(e11)), e11);
            return false;
        }
    }

    @Override // ro.a0
    public ro.o<Object> v0(yo.b bVar, Object obj) throws JsonMappingException {
        ro.o<?> oVar;
        if (obj == null) {
            return null;
        }
        if (obj instanceof ro.o) {
            oVar = (ro.o) obj;
        } else {
            if (!(obj instanceof Class)) {
                q(bVar.f(), "AnnotationIntrospector returned serializer definition of type " + obj.getClass().getName() + "; expected type JsonSerializer or Class<JsonSerializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == o.a.class || ip.h.J(cls)) {
                return null;
            }
            if (!ro.o.class.isAssignableFrom(cls)) {
                q(bVar.f(), "AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonSerializer>");
            }
            this.f66090a.u();
            oVar = (ro.o) ip.h.l(cls, this.f66090a.b());
        }
        return y(oVar);
    }

    protected Map<Object, u> x0() {
        return n0(z.USE_EQUALITY_FOR_OBJECT_ID) ? new HashMap() : new IdentityHashMap();
    }

    protected j(a0 a0Var, y yVar, q qVar) {
        super(a0Var, yVar, qVar);
    }
}
