package to;

import io.b0;
import io.f;
import io.k;
import io.p;
import io.r;
import io.s;
import ip.y;
import java.io.Serializable;
import ro.w;
import to.f;
import to.r;
import yo.i0;
import yo.l0;

/* JADX INFO: compiled from: MapperConfigBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r<CFG extends f, T extends r<CFG, T>> extends q<T> implements Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final g f74036m = g.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f74037n = ro.q.c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f74038o = (((ro.q.AUTO_DETECT_FIELDS.h() | ro.q.AUTO_DETECT_GETTERS.h()) | ro.q.AUTO_DETECT_IS_GETTERS.h()) | ro.q.AUTO_DETECT_SETTERS.h()) | ro.q.AUTO_DETECT_CREATORS.h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final i0 f74039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final bp.d f74040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final w f74041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Class<?> f74042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final j f74043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final y f74044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final h f74045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final l f74046l;

    protected r(a aVar, bp.d dVar, i0 i0Var, y yVar, h hVar, l lVar) {
        super(aVar, f74037n);
        this.f74039e = i0Var;
        this.f74040f = dVar;
        this.f74044j = yVar;
        this.f74041g = null;
        this.f74042h = null;
        this.f74043i = j.b();
        this.f74045k = hVar;
        this.f74046l = lVar;
    }

    protected abstract T J(long j11);

    public w K(Class<?> cls) {
        w wVar = this.f74041g;
        return wVar != null ? wVar : this.f74044j.a(cls, this);
    }

    public w L(ro.k kVar) {
        w wVar = this.f74041g;
        return wVar != null ? wVar : this.f74044j.b(kVar, this);
    }

    public final Class<?> M() {
        return this.f74042h;
    }

    public final j N() {
        return this.f74043i;
    }

    public final l O() {
        return this.f74046l;
    }

    public Boolean P(Class<?> cls) {
        Boolean boolG;
        g gVarB = this.f74045k.b(cls);
        return (gVarB == null || (boolG = gVarB.g()) == null) ? this.f74045k.d() : boolG;
    }

    public final p.a Q(Class<?> cls) {
        p.a aVarC;
        g gVarB = this.f74045k.b(cls);
        if (gVarB == null || (aVarC = gVarB.c()) == null) {
            return null;
        }
        return aVarC;
    }

    public final p.a R(Class<?> cls, yo.d dVar) {
        ro.b bVarG = g();
        return p.a.k(bVarG == null ? null : bVarG.M(this, dVar), Q(cls));
    }

    public final r.b S() {
        return this.f74045k.c();
    }

    public final s.a T(Class<?> cls, yo.d dVar) {
        ro.b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        return bVarG.P(this, dVar);
    }

    public final l0<?> U() {
        l0<?> l0VarF = this.f74045k.f();
        long j11 = this.f74034a;
        long j12 = f74038o;
        if ((j11 & j12) == j12) {
            return l0VarF;
        }
        if (!E(ro.q.AUTO_DETECT_FIELDS)) {
            l0VarF = l0VarF.k(f.c.NONE);
        }
        if (!E(ro.q.AUTO_DETECT_GETTERS)) {
            l0VarF = l0VarF.e(f.c.NONE);
        }
        if (!E(ro.q.AUTO_DETECT_IS_GETTERS)) {
            l0VarF = l0VarF.c(f.c.NONE);
        }
        if (!E(ro.q.AUTO_DETECT_SETTERS)) {
            l0VarF = l0VarF.h(f.c.NONE);
        }
        return !E(ro.q.AUTO_DETECT_CREATORS) ? l0VarF.j(f.c.NONE) : l0VarF;
    }

    public final w V() {
        return this.f74041g;
    }

    public final bp.d W() {
        return this.f74040f;
    }

    public final T X(ro.q... qVarArr) {
        long jH = this.f74034a;
        for (ro.q qVar : qVarArr) {
            jH |= qVar.h();
        }
        return jH == this.f74034a ? this : (T) J(jH);
    }

    public final T Y(ro.q... qVarArr) {
        long j11 = this.f74034a;
        for (ro.q qVar : qVarArr) {
            j11 &= ~qVar.h();
        }
        return j11 == this.f74034a ? this : (T) J(j11);
    }

    @Override // yo.v.a
    public final Class<?> a(Class<?> cls) {
        return this.f74039e.a(cls);
    }

    @Override // to.q
    public final g j(Class<?> cls) {
        g gVarB = this.f74045k.b(cls);
        return gVarB == null ? f74036m : gVarB;
    }

    @Override // to.q
    public final r.b l(Class<?> cls, Class<?> cls2) {
        r.b bVarE = j(cls2).e();
        r.b bVarP = p(cls);
        return bVarP == null ? bVarE : bVarP.m(bVarE);
    }

    @Override // to.q
    public Boolean n() {
        return this.f74045k.d();
    }

    @Override // to.q
    public final k.d o(Class<?> cls) {
        return this.f74045k.a(cls);
    }

    @Override // to.q
    public final r.b p(Class<?> cls) {
        r.b bVarD = j(cls).d();
        r.b bVarS = S();
        return bVarS == null ? bVarD : bVarS.m(bVarD);
    }

    @Override // to.q
    public final b0.a r() {
        return this.f74045k.e();
    }

    @Override // to.q
    public final l0<?> t(Class<?> cls, yo.d dVar) {
        l0<?> l0VarO = ip.h.N(cls) ? l0.a.o() : U();
        ro.b bVarG = g();
        if (bVarG != null) {
            l0VarO = bVarG.e(dVar, l0VarO);
        }
        g gVarB = this.f74045k.b(cls);
        if (gVarB == null) {
            return l0VarO;
        }
        gVarB.i();
        return l0VarO.g(null);
    }

    protected r(r<CFG, T> rVar, long j11) {
        super(rVar, j11);
        this.f74039e = rVar.f74039e;
        this.f74040f = rVar.f74040f;
        this.f74044j = rVar.f74044j;
        this.f74041g = rVar.f74041g;
        this.f74042h = rVar.f74042h;
        this.f74043i = rVar.f74043i;
        this.f74045k = rVar.f74045k;
        this.f74046l = rVar.f74046l;
    }
}
