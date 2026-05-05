package cp;

import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wo.v;

/* JADX INFO: compiled from: TypeDeserializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r extends bp.e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final bp.f f21809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.k f21810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.d f21811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.k f21812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final String f21813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final boolean f21814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Map<String, ro.l<Object>> f21815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ro.l<Object> f21816h;

    protected r(ro.k kVar, bp.f fVar, String str, boolean z11, ro.k kVar2) {
        this.f21810b = kVar;
        this.f21809a = fVar;
        this.f21813e = ip.h.a0(str);
        this.f21814f = z11;
        this.f21815g = new ConcurrentHashMap(16, 0.75f, 2);
        this.f21812d = kVar2;
        this.f21811c = null;
    }

    @Override // bp.e
    public Class<?> h() {
        return ip.h.e0(this.f21812d);
    }

    @Override // bp.e
    public final String i() {
        return this.f21813e;
    }

    @Override // bp.e
    public bp.f j() {
        return this.f21809a;
    }

    @Override // bp.e
    public boolean l() {
        return this.f21812d != null;
    }

    protected Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        ro.l<Object> lVarO;
        if (obj == null) {
            lVarO = n(gVar2);
            if (lVarO == null) {
                return gVar2.H0(r(), "No (native) type id found when one was expected for polymorphic type handling", new Object[0]);
            }
        } else {
            lVarO = o(gVar2, obj instanceof String ? (String) obj : String.valueOf(obj));
        }
        return lVarO.e(gVar, gVar2);
    }

    protected final ro.l<Object> n(ro.g gVar) throws IOException {
        ro.l<Object> lVar;
        ro.k kVar = this.f21812d;
        if (kVar == null) {
            if (gVar.t0(ro.h.FAIL_ON_INVALID_SUBTYPE)) {
                return null;
            }
            return v.f84515e;
        }
        if (ip.h.J(kVar.q())) {
            return v.f84515e;
        }
        synchronized (this.f21812d) {
            try {
                if (this.f21816h == null) {
                    this.f21816h = gVar.I(this.f21812d, this.f21811c);
                }
                lVar = this.f21816h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lVar;
    }

    protected final ro.l<Object> o(ro.g gVar, String str) throws IOException {
        ro.l<Object> lVarI = this.f21815g.get(str);
        if (lVarI == null) {
            ro.k kVarD = this.f21809a.d(gVar, str);
            if (kVarD == null) {
                lVarI = n(gVar);
                if (lVarI == null) {
                    ro.k kVarQ = q(gVar, str);
                    if (kVarQ == null) {
                        return v.f84515e;
                    }
                    lVarI = gVar.I(kVarQ, this.f21811c);
                }
            } else {
                ro.k kVar = this.f21810b;
                if (kVar != null && kVar.getClass() == kVarD.getClass() && !kVarD.x()) {
                    try {
                        kVarD = gVar.B(this.f21810b, kVarD.q());
                    } catch (IllegalArgumentException e11) {
                        throw gVar.m(this.f21810b, str, e11.getMessage());
                    }
                }
                lVarI = gVar.I(kVarD, this.f21811c);
            }
            this.f21815g.put(str, lVarI);
        }
        return lVarI;
    }

    protected ro.k p(ro.g gVar, String str) throws IOException {
        return gVar.d0(this.f21810b, this.f21809a, str);
    }

    protected ro.k q(ro.g gVar, String str) throws IOException {
        String str2;
        String strB = this.f21809a.b();
        if (strB == null) {
            str2 = "type ids are not statically known";
        } else {
            str2 = "known type ids = " + strB;
        }
        ro.d dVar = this.f21811c;
        if (dVar != null) {
            str2 = String.format("%s (for POJO property '%s')", str2, dVar.getName());
        }
        return gVar.l0(this.f21810b, str, this.f21809a, str2);
    }

    public ro.k r() {
        return this.f21810b;
    }

    public String s() {
        return this.f21810b.q().getName();
    }

    public String toString() {
        return '[' + getClass().getName() + "; base-type:" + this.f21810b + "; id-resolver: " + this.f21809a + ']';
    }

    protected r(r rVar, ro.d dVar) {
        this.f21810b = rVar.f21810b;
        this.f21809a = rVar.f21809a;
        this.f21813e = rVar.f21813e;
        this.f21814f = rVar.f21814f;
        this.f21815g = rVar.f21815g;
        this.f21812d = rVar.f21812d;
        this.f21816h = rVar.f21816h;
        this.f21811c = dVar;
    }
}
