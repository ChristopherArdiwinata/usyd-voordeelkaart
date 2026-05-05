package uo;

import com.fasterxml.jackson.databind.DatabindException;
import io.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import so.f;
import vo.e0;

/* JADX INFO: compiled from: BeanDeserializerBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.f f76407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.g f76408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.c f76409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Map<String, u> f76410d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected List<e0> f76411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected HashMap<String, u> f76412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected HashSet<String> f76413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected HashSet<String> f76414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected w f76415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected vo.s f76416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected t f76417k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f76418l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected yo.l f76419m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected f.a f76420n;

    public e(ro.c cVar, ro.g gVar) {
        this.f76409c = cVar;
        this.f76408b = gVar;
        this.f76407a = gVar.k();
    }

    public void A(yo.l lVar, f.a aVar) {
        this.f76419m = lVar;
        this.f76420n = aVar;
    }

    public void B(w wVar) {
        this.f76415i = wVar;
    }

    protected Map<String, List<ro.w>> a(Collection<u> collection) {
        ro.b bVarG = this.f76407a.g();
        HashMap map = null;
        if (bVarG != null) {
            for (u uVar : collection) {
                List<ro.w> listI = bVarG.I(uVar.a());
                if (listI != null && !listI.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(uVar.getName(), listI);
                }
            }
        }
        return map == null ? Collections.EMPTY_MAP : map;
    }

    protected boolean b() {
        Boolean boolE = this.f76409c.g(null).e(k.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        return boolE == null ? this.f76407a.E(ro.q.ACCEPT_CASE_INSENSITIVE_PROPERTIES) : boolE.booleanValue();
    }

    protected void c(Collection<u> collection) throws DatabindException {
        if (this.f76407a.b()) {
            Iterator<u> it = collection.iterator();
            while (it.hasNext()) {
                try {
                    it.next().o(this.f76407a);
                } catch (IllegalArgumentException e11) {
                    d(e11);
                }
            }
        }
        t tVar = this.f76417k;
        if (tVar != null) {
            try {
                tVar.h(this.f76407a);
            } catch (IllegalArgumentException e12) {
                d(e12);
            }
        }
        yo.l lVar = this.f76419m;
        if (lVar != null) {
            try {
                lVar.i(this.f76407a.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e13) {
                d(e13);
            }
        }
    }

    protected void d(IllegalArgumentException illegalArgumentException) throws DatabindException {
        try {
            this.f76408b.E0(this.f76409c, illegalArgumentException.getMessage(), new Object[0]);
        } catch (DatabindException e11) {
            if (e11.getCause() == null) {
                e11.initCause(illegalArgumentException);
            }
            throw e11;
        }
    }

    public void e(String str, u uVar) throws DatabindException {
        if (this.f76412f == null) {
            this.f76412f = new HashMap<>(4);
        }
        if (this.f76407a.b()) {
            try {
                uVar.o(this.f76407a);
            } catch (IllegalArgumentException e11) {
                d(e11);
            }
        }
        this.f76412f.put(str, uVar);
    }

    public void f(u uVar) {
        k(uVar);
    }

    public void g(String str) {
        if (this.f76413g == null) {
            this.f76413g = new HashSet<>();
        }
        this.f76413g.add(str);
    }

    public void h(String str) {
        if (this.f76414h == null) {
            this.f76414h = new HashSet<>();
        }
        this.f76414h.add(str);
    }

    public void i(ro.w wVar, ro.k kVar, ip.b bVar, yo.k kVar2, Object obj) throws DatabindException {
        if (this.f76411e == null) {
            this.f76411e = new ArrayList();
        }
        if (this.f76407a.b()) {
            try {
                kVar2.i(this.f76407a.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e11) {
                d(e11);
            }
        }
        this.f76411e.add(new e0(wVar, kVar, kVar2, obj));
    }

    public void j(u uVar, boolean z11) {
        this.f76410d.put(uVar.getName(), uVar);
    }

    public void k(u uVar) {
        u uVarPut = this.f76410d.put(uVar.getName(), uVar);
        if (uVarPut == null || uVarPut == uVar) {
            return;
        }
        throw new IllegalArgumentException("Duplicate property '" + uVar.getName() + "' for " + this.f76409c.z());
    }

    public ro.l<?> l() throws DatabindException {
        Collection<u> collectionValues = this.f76410d.values();
        c(collectionValues);
        vo.c cVarL = vo.c.l(this.f76407a, collectionValues, a(collectionValues), b());
        cVarL.j();
        boolean zE = this.f76407a.E(ro.q.DEFAULT_VIEW_INCLUSION);
        boolean z11 = !zE;
        if (zE) {
            Iterator<u> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().A()) {
                    z11 = true;
                    break;
                }
            }
        }
        boolean z12 = z11;
        if (this.f76416j != null) {
            cVarL = cVarL.A(new vo.u(this.f76416j, ro.v.f66171h));
        }
        return new c(this, this.f76409c, cVarL, this.f76412f, this.f76413g, this.f76418l, this.f76414h, z12);
    }

    public a m() {
        return new a(this, this.f76409c, this.f76412f, this.f76410d);
    }

    public ro.l<?> n(ro.k kVar, String str) throws DatabindException {
        yo.l lVar = this.f76419m;
        if (lVar != null) {
            Class<?> clsE = lVar.E();
            Class<?> clsQ = kVar.q();
            if (clsE != clsQ && !clsE.isAssignableFrom(clsQ) && !clsQ.isAssignableFrom(clsE)) {
                this.f76408b.q(this.f76409c.z(), String.format("Build method `%s` has wrong return type (%s), not compatible with POJO type (%s)", this.f76419m.l(), ip.h.y(clsE), ip.h.G(kVar)));
            }
        } else if (!str.isEmpty()) {
            this.f76408b.q(this.f76409c.z(), String.format("Builder class %s does not have build method (name: '%s')", ip.h.G(this.f76409c.z()), str));
        }
        Collection<u> collectionValues = this.f76410d.values();
        c(collectionValues);
        vo.c cVarL = vo.c.l(this.f76407a, collectionValues, a(collectionValues), b());
        cVarL.j();
        boolean zE = this.f76407a.E(ro.q.DEFAULT_VIEW_INCLUSION);
        boolean z11 = !zE;
        if (zE) {
            Iterator<u> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().A()) {
                    z11 = true;
                    break;
                }
            }
        }
        if (this.f76416j != null) {
            cVarL = cVarL.A(new vo.u(this.f76416j, ro.v.f66171h));
        }
        return o(kVar, cVarL, z11);
    }

    protected ro.l<?> o(ro.k kVar, vo.c cVar, boolean z11) {
        return new h(this, this.f76409c, kVar, cVar, this.f76412f, this.f76413g, this.f76418l, this.f76414h, z11);
    }

    public u p(ro.w wVar) {
        return this.f76410d.get(wVar.c());
    }

    public t q() {
        return this.f76417k;
    }

    public yo.l r() {
        return this.f76419m;
    }

    public List<e0> s() {
        return this.f76411e;
    }

    public vo.s t() {
        return this.f76416j;
    }

    public Iterator<u> u() {
        return this.f76410d.values().iterator();
    }

    public w v() {
        return this.f76415i;
    }

    public boolean w(String str) {
        return ip.o.c(str, this.f76413g, this.f76414h);
    }

    public void x(t tVar) {
        if (this.f76417k != null && tVar != null) {
            throw new IllegalStateException("_anySetter already set to non-null");
        }
        this.f76417k = tVar;
    }

    public void y(boolean z11) {
        this.f76418l = z11;
    }

    public void z(vo.s sVar) {
        this.f76416j = sVar;
    }
}
