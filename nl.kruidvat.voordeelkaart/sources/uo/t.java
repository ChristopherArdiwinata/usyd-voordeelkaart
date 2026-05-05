package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import vo.z;

/* JADX INFO: compiled from: SettableAnyProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.d f76435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final yo.k f76436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f76437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.k f76438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ro.l<Object> f76439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final bp.e f76440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.p f76441g;

    /* JADX INFO: compiled from: SettableAnyProperty.java */
    private static class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t f76442c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f76443d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f76444e;

        public a(t tVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj, String str) {
            super(unresolvedForwardReference, cls);
            this.f76442c = tVar;
            this.f76443d = obj;
            this.f76444e = str;
        }

        @Override // vo.z.a
        public void c(Object obj, Object obj2) throws IOException {
            if (d(obj)) {
                this.f76442c.n(this.f76443d, this.f76444e, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj.toString() + "] that wasn't previously registered.");
        }
    }

    /* JADX INFO: compiled from: SettableAnyProperty.java */
    protected static class c extends t implements Serializable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected final w f76446h;

        public c(ro.d dVar, yo.k kVar, ro.k kVar2, ro.p pVar, ro.l<Object> lVar, bp.e eVar, w wVar) {
            super(dVar, kVar, kVar2, pVar, lVar, eVar);
            this.f76446h = wVar;
        }

        @Override // uo.t
        protected void a(Object obj, Object obj2, Object obj3) throws Exception {
            yo.i iVar = (yo.i) this.f76436b;
            Map<Object, Object> mapP = (Map) iVar.n(obj);
            if (mapP == null) {
                mapP = p(null, iVar, obj, obj2);
            }
            mapP.put(obj2, obj3);
        }

        @Override // uo.t
        public t o(ro.l<Object> lVar) {
            return new c(this.f76435a, this.f76436b, this.f76438d, this.f76441g, lVar, this.f76440f, this.f76446h);
        }

        protected Map<Object, Object> p(ro.g gVar, yo.i iVar, Object obj, Object obj2) throws IOException {
            w wVar = this.f76446h;
            if (wVar == null) {
                throw JsonMappingException.m(gVar, String.format("Cannot create an instance of %s for use as \"any-setter\" '%s'", ip.h.Y(this.f76438d.q()), this.f76435a.getName()));
            }
            Map<Object, Object> map = (Map) wVar.y(gVar);
            iVar.o(obj, map);
            return map;
        }
    }

    /* JADX INFO: compiled from: SettableAnyProperty.java */
    protected static class d extends t implements Serializable {
        public d(ro.d dVar, yo.k kVar, ro.k kVar2, ro.p pVar, ro.l<Object> lVar, bp.e eVar) {
            super(dVar, kVar, kVar2, pVar, lVar, eVar);
        }

        @Override // uo.t
        protected void a(Object obj, Object obj2, Object obj3) throws Exception {
            ((yo.l) this.f76436b).A(obj, obj2, obj3);
        }

        @Override // uo.t
        public t o(ro.l<Object> lVar) {
            return new d(this.f76435a, this.f76436b, this.f76438d, this.f76441g, lVar, this.f76440f);
        }
    }

    public t(ro.d dVar, yo.k kVar, ro.k kVar2, ro.p pVar, ro.l<Object> lVar, bp.e eVar) {
        this.f76435a = dVar;
        this.f76436b = kVar;
        this.f76438d = kVar2;
        this.f76439e = lVar;
        this.f76440f = eVar;
        this.f76441g = pVar;
        this.f76437c = kVar instanceof yo.i;
    }

    public static t c(ro.g gVar, ro.d dVar, yo.k kVar, ro.k kVar2, ro.l<Object> lVar) {
        return new b(dVar, kVar, kVar2, lVar, gVar.X());
    }

    public static t d(ro.g gVar, ro.d dVar, yo.k kVar, ro.k kVar2, ro.p pVar, ro.l<Object> lVar, bp.e eVar) {
        Class<?> clsE = kVar.e();
        if (clsE == Map.class) {
            clsE = LinkedHashMap.class;
        }
        return new c(dVar, kVar, kVar2, pVar, lVar, eVar, vo.k.a(gVar.k(), clsE));
    }

    public static t e(ro.g gVar, ro.d dVar, yo.k kVar, ro.k kVar2, ro.p pVar, ro.l<Object> lVar, bp.e eVar) {
        return new d(dVar, kVar, kVar2, pVar, lVar, eVar);
    }

    private String i() {
        return ip.h.Y(this.f76436b.k());
    }

    protected abstract void a(Object obj, Object obj2, Object obj3) throws Exception;

    protected void b(Exception exc, Object obj, Object obj2) throws IOException {
        if (!(exc instanceof IllegalArgumentException)) {
            ip.h.j0(exc);
            ip.h.k0(exc);
            Throwable thF = ip.h.F(exc);
            throw new JsonMappingException((Closeable) null, ip.h.o(thF), thF);
        }
        String strH = ip.h.h(obj2);
        StringBuilder sb2 = new StringBuilder("Problem deserializing \"any-property\" '");
        sb2.append(obj);
        sb2.append("' of class " + i() + " (expected type: ");
        sb2.append(this.f76438d);
        sb2.append("; actual type: ");
        sb2.append(strH);
        sb2.append(")");
        String strO = ip.h.o(exc);
        if (strO != null) {
            sb2.append(", problem: ");
            sb2.append(strO);
        } else {
            sb2.append(" (no error message provided)");
        }
        throw new JsonMappingException((Closeable) null, sb2.toString(), exc);
    }

    public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            return this.f76439e.d(gVar2);
        }
        bp.e eVar = this.f76440f;
        return eVar != null ? this.f76439e.g(gVar, gVar2, eVar) : this.f76439e.e(gVar, gVar2);
    }

    public void g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, String str) throws IOException {
        try {
            ro.p pVar = this.f76441g;
            n(obj, pVar == null ? str : pVar.a(str, gVar2), f(gVar, gVar2));
        } catch (UnresolvedForwardReference e11) {
            if (this.f76439e.n() == null) {
                throw JsonMappingException.l(gVar, "Unresolved forward reference but no identity info.", e11);
            }
            e11.x().a(new a(this, e11, this.f76438d.q(), obj, str));
        }
    }

    public void h(ro.f fVar) {
        this.f76436b.i(fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public ro.d j() {
        return this.f76435a;
    }

    public String k() {
        return this.f76435a.getName();
    }

    public ro.k l() {
        return this.f76438d;
    }

    public boolean m() {
        return this.f76439e != null;
    }

    public void n(Object obj, Object obj2, Object obj3) throws IOException {
        try {
            a(obj, obj2, obj3);
        } catch (IOException e11) {
            throw e11;
        } catch (Exception e12) {
            b(e12, obj2, obj3);
        }
    }

    public abstract t o(ro.l<Object> lVar);

    public String toString() {
        return "[any property on class " + i() + "]";
    }

    /* JADX INFO: compiled from: SettableAnyProperty.java */
    protected static class b extends t implements Serializable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected final dp.l f76445h;

        public b(ro.d dVar, yo.k kVar, ro.k kVar2, ro.l<Object> lVar, dp.l lVar2) {
            super(dVar, kVar, kVar2, null, lVar, null);
            this.f76445h = lVar2;
        }

        @Override // uo.t
        protected void a(Object obj, Object obj2, Object obj3) throws Exception {
            p(obj, (String) obj2, (ro.m) obj3);
        }

        @Override // uo.t
        public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            return this.f76439e.e(gVar, gVar2);
        }

        @Override // uo.t
        public void g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, String str) throws IOException {
            p(obj, str, (ro.m) f(gVar, gVar2));
        }

        protected void p(Object obj, String str, ro.m mVar) throws IOException {
            dp.q qVarK;
            yo.i iVar = (yo.i) this.f76436b;
            Object objN = iVar.n(obj);
            if (objN == null) {
                qVarK = this.f76445h.k();
                iVar.o(obj, qVarK);
            } else {
                if (!(objN instanceof dp.q)) {
                    throw JsonMappingException.m(null, String.format("Value \"any-setter\" '%s' not `ObjectNode` but %s", k(), ip.h.Y(objN.getClass())));
                }
                qVarK = (dp.q) objN;
            }
            qVarK.p(str, mVar);
        }

        @Override // uo.t
        public t o(ro.l<Object> lVar) {
            return this;
        }
    }
}
