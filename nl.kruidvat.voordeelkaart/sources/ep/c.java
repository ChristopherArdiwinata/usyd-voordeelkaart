package ep;

import com.fasterxml.jackson.databind.JsonMappingException;
import fp.k;
import io.r;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import ro.a0;
import ro.v;
import ro.w;
import ro.y;
import ro.z;
import yo.u;

/* JADX INFO: compiled from: BeanPropertyWriter.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class c extends n implements Serializable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Object f26656y = r.a.NON_EMPTY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ko.k f26657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final w f26658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f26659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.k f26660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ro.k f26661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final transient ip.b f26662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final yo.k f26663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient Method f26664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient Field f26665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected ro.o<Object> f26666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected ro.o<Object> f26667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected bp.h f26668n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected transient fp.k f26669o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final boolean f26670p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Object f26671q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final Class<?>[] f26672r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected transient HashMap<Object, Object> f26673x;

    public c(u uVar, yo.k kVar, ip.b bVar, ro.k kVar2, ro.o<?> oVar, bp.h hVar, ro.k kVar3, boolean z11, Object obj, Class<?>[] clsArr) {
        super(uVar);
        this.f26663i = kVar;
        this.f26662h = bVar;
        this.f26657c = new ko.k(uVar.getName());
        this.f26658d = uVar.z();
        this.f26659e = kVar2;
        this.f26666l = oVar;
        this.f26669o = oVar == null ? fp.k.c() : null;
        this.f26668n = hVar;
        this.f26660f = kVar3;
        if (kVar instanceof yo.i) {
            this.f26664j = null;
            this.f26665k = (Field) kVar.m();
        } else if (kVar instanceof yo.l) {
            this.f26664j = (Method) kVar.m();
            this.f26665k = null;
        } else {
            this.f26664j = null;
            this.f26665k = null;
        }
        this.f26670p = z11;
        this.f26671q = obj;
        this.f26667m = null;
        this.f26672r = clsArr;
    }

    public c A(ip.s sVar) {
        return new fp.s(this, sVar);
    }

    public boolean B() {
        return this.f26670p;
    }

    public boolean C(w wVar) {
        w wVar2 = this.f26658d;
        return wVar2 != null ? wVar2.equals(wVar) : wVar.f(this.f26657c.getValue()) && !wVar.d();
    }

    @Override // ro.d
    public yo.k a() {
        return this.f26663i;
    }

    protected ro.o<Object> f(fp.k kVar, Class<?> cls, a0 a0Var) throws JsonMappingException {
        ro.k kVar2 = this.f26661g;
        k.d dVarF = kVar2 != null ? kVar.f(a0Var.B(kVar2, cls), a0Var, this) : kVar.e(cls, a0Var, this);
        fp.k kVar3 = dVarF.f30596b;
        if (kVar != kVar3) {
            this.f26669o = kVar3;
        }
        return dVarF.f30595a;
    }

    protected boolean g(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var, ro.o<?> oVar) throws IOException {
        if (oVar.i()) {
            return false;
        }
        if (a0Var.n0(z.FAIL_ON_SELF_REFERENCES)) {
            if (!(oVar instanceof gp.d)) {
                return false;
            }
            a0Var.q(getType(), "Direct self-reference leading to cycle");
            return false;
        }
        if (!a0Var.n0(z.WRITE_SELF_REFERENCES_AS_NULL)) {
            return false;
        }
        if (this.f26667m == null) {
            return true;
        }
        if (!eVar.S().g()) {
            eVar.T1(this.f26657c);
        }
        this.f26667m.f(null, eVar, a0Var);
        return true;
    }

    @Override // ro.d
    public w getFullName() {
        return new w(this.f26657c.getValue());
    }

    @Override // ro.d, ip.t
    public String getName() {
        return this.f26657c.getValue();
    }

    @Override // ro.d
    public ro.k getType() {
        return this.f26659e;
    }

    protected c h(w wVar) {
        return new c(this, wVar);
    }

    public void j(ro.o<Object> oVar) {
        ro.o<Object> oVar2 = this.f26667m;
        if (oVar2 != null && oVar2 != oVar) {
            throw new IllegalStateException(String.format("Cannot override _nullSerializer: had a %s, trying to set to %s", ip.h.h(this.f26667m), ip.h.h(oVar)));
        }
        this.f26667m = oVar;
    }

    public void k(ro.o<Object> oVar) {
        ro.o<Object> oVar2 = this.f26666l;
        if (oVar2 != null && oVar2 != oVar) {
            throw new IllegalStateException(String.format("Cannot override _serializer: had a %s, trying to set to %s", ip.h.h(this.f26666l), ip.h.h(oVar)));
        }
        this.f26666l = oVar;
    }

    public void l(bp.h hVar) {
        this.f26668n = hVar;
    }

    public void m(y yVar) {
        this.f26663i.i(yVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public final Object n(Object obj) throws Exception {
        Method method = this.f26664j;
        return method == null ? this.f26665k.get(obj) : method.invoke(obj, null);
    }

    public ro.k o() {
        return this.f26660f;
    }

    public bp.h p() {
        return this.f26668n;
    }

    public Class<?>[] q() {
        return this.f26672r;
    }

    public boolean r() {
        return this.f26667m != null;
    }

    public boolean s() {
        return this.f26666l != null;
    }

    public c t(ip.s sVar) {
        String strC = sVar.c(this.f26657c.getValue());
        return strC.equals(this.f26657c.toString()) ? this : h(w.a(strC));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("property '");
        sb2.append(getName());
        sb2.append("' (");
        if (this.f26664j != null) {
            sb2.append("via method ");
            sb2.append(this.f26664j.getDeclaringClass().getName());
            sb2.append("#");
            sb2.append(this.f26664j.getName());
        } else if (this.f26665k != null) {
            sb2.append("field \"");
            sb2.append(this.f26665k.getDeclaringClass().getName());
            sb2.append("#");
            sb2.append(this.f26665k.getName());
        } else {
            sb2.append("virtual");
        }
        if (this.f26666l == null) {
            sb2.append(", no static serializer");
        } else {
            sb2.append(", static serializer of type " + this.f26666l.getClass().getName());
        }
        sb2.append(')');
        return sb2.toString();
    }

    public void u(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        Method method = this.f26664j;
        Object objInvoke = method == null ? this.f26665k.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            ro.o<Object> oVar = this.f26667m;
            if (oVar != null) {
                oVar.f(null, eVar, a0Var);
                return;
            } else {
                eVar.V1();
                return;
            }
        }
        ro.o<?> oVarF = this.f26666l;
        if (oVarF == null) {
            Class<?> cls = objInvoke.getClass();
            fp.k kVar = this.f26669o;
            ro.o<?> oVarJ = kVar.j(cls);
            oVarF = oVarJ == null ? f(kVar, cls, a0Var) : oVarJ;
        }
        Object obj2 = this.f26671q;
        if (obj2 != null) {
            if (f26656y == obj2) {
                if (oVarF.d(a0Var, objInvoke)) {
                    y(obj, eVar, a0Var);
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                y(obj, eVar, a0Var);
                return;
            }
        }
        if (objInvoke == obj && g(obj, eVar, a0Var, oVarF)) {
            return;
        }
        bp.h hVar = this.f26668n;
        if (hVar == null) {
            oVarF.f(objInvoke, eVar, a0Var);
        } else {
            oVarF.g(objInvoke, eVar, a0Var, hVar);
        }
    }

    public void v(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        Method method = this.f26664j;
        Object objInvoke = method == null ? this.f26665k.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            Object obj2 = this.f26671q;
            if ((obj2 == null || !a0Var.l0(obj2)) && this.f26667m != null) {
                eVar.T1(this.f26657c);
                this.f26667m.f(null, eVar, a0Var);
                return;
            }
            return;
        }
        ro.o<?> oVarF = this.f26666l;
        if (oVarF == null) {
            Class<?> cls = objInvoke.getClass();
            fp.k kVar = this.f26669o;
            ro.o<?> oVarJ = kVar.j(cls);
            oVarF = oVarJ == null ? f(kVar, cls, a0Var) : oVarJ;
        }
        Object obj3 = this.f26671q;
        if (obj3 != null) {
            if (f26656y == obj3) {
                if (oVarF.d(a0Var, objInvoke)) {
                    return;
                }
            } else if (obj3.equals(objInvoke)) {
                return;
            }
        }
        if (objInvoke == obj && g(obj, eVar, a0Var, oVarF)) {
            return;
        }
        eVar.T1(this.f26657c);
        bp.h hVar = this.f26668n;
        if (hVar == null) {
            oVarF.f(objInvoke, eVar, a0Var);
        } else {
            oVarF.g(objInvoke, eVar, a0Var, hVar);
        }
    }

    public void x(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        if (eVar.s()) {
            return;
        }
        eVar.g2(this.f26657c.getValue());
    }

    public void y(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        ro.o<Object> oVar = this.f26667m;
        if (oVar != null) {
            oVar.f(null, eVar, a0Var);
        } else {
            eVar.V1();
        }
    }

    public void z(ro.k kVar) {
        this.f26661g = kVar;
    }

    protected c() {
        super(v.f66173j);
        this.f26663i = null;
        this.f26662h = null;
        this.f26657c = null;
        this.f26658d = null;
        this.f26672r = null;
        this.f26659e = null;
        this.f26666l = null;
        this.f26669o = null;
        this.f26668n = null;
        this.f26660f = null;
        this.f26664j = null;
        this.f26665k = null;
        this.f26670p = false;
        this.f26671q = null;
        this.f26667m = null;
    }

    protected c(c cVar) {
        this(cVar, cVar.f26657c);
    }

    protected c(c cVar, w wVar) {
        super(cVar);
        this.f26657c = new ko.k(wVar.c());
        this.f26658d = cVar.f26658d;
        this.f26662h = cVar.f26662h;
        this.f26659e = cVar.f26659e;
        this.f26663i = cVar.f26663i;
        this.f26664j = cVar.f26664j;
        this.f26665k = cVar.f26665k;
        this.f26666l = cVar.f26666l;
        this.f26667m = cVar.f26667m;
        if (cVar.f26673x != null) {
            this.f26673x = new HashMap<>(cVar.f26673x);
        }
        this.f26660f = cVar.f26660f;
        this.f26669o = cVar.f26669o;
        this.f26670p = cVar.f26670p;
        this.f26671q = cVar.f26671q;
        this.f26672r = cVar.f26672r;
        this.f26668n = cVar.f26668n;
        this.f26661g = cVar.f26661g;
    }

    protected c(c cVar, ko.k kVar) {
        super(cVar);
        this.f26657c = kVar;
        this.f26658d = cVar.f26658d;
        this.f26663i = cVar.f26663i;
        this.f26662h = cVar.f26662h;
        this.f26659e = cVar.f26659e;
        this.f26664j = cVar.f26664j;
        this.f26665k = cVar.f26665k;
        this.f26666l = cVar.f26666l;
        this.f26667m = cVar.f26667m;
        if (cVar.f26673x != null) {
            this.f26673x = new HashMap<>(cVar.f26673x);
        }
        this.f26660f = cVar.f26660f;
        this.f26669o = cVar.f26669o;
        this.f26670p = cVar.f26670p;
        this.f26671q = cVar.f26671q;
        this.f26672r = cVar.f26672r;
        this.f26668n = cVar.f26668n;
        this.f26661g = cVar.f26661g;
    }
}
