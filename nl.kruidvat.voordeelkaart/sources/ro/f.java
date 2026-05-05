package ro;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Serializable;
import java.util.Collection;
import yo.i0;

/* JADX INFO: compiled from: DeserializationConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends to.r<h, f> implements Serializable {
    private static final int E = to.q.c(h.class);
    protected final int A;
    protected final int B;
    protected final int C;
    protected final int D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final ip.q<uo.m> f66112p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final dp.l f66113q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final to.d f66114r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final to.i f66115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected final int f66116y;

    public f(to.a aVar, bp.d dVar, i0 i0Var, ip.y yVar, to.h hVar, to.d dVar2, to.l lVar) {
        super(aVar, dVar, i0Var, yVar, hVar, lVar);
        this.f66116y = E;
        this.f66112p = null;
        this.f66113q = dp.l.f24423b;
        this.f66115x = null;
        this.f66114r = dVar2;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
    }

    @Override // to.q
    public final boolean F(to.k kVar) {
        return this.f74046l.b(kVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // to.r
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final f J(long j11) {
        return new f(this, j11, this.f66116y, this.A, this.B, this.C, this.D);
    }

    public to.b a0(hp.g gVar, Class<?> cls, to.e eVar) {
        return this.f66114r.b(this, gVar, cls, eVar);
    }

    public to.b b0(hp.g gVar, Class<?> cls, to.b bVar) {
        return this.f66114r.c(this, gVar, cls, bVar);
    }

    public bp.e c0(k kVar) throws JsonMappingException {
        Collection<bp.b> collectionC;
        yo.d dVarS = B(kVar.q()).s();
        bp.g<?> gVarE0 = g().e0(this, dVarS, kVar);
        if (gVarE0 == null) {
            gVarE0 = s(kVar);
            collectionC = null;
            if (gVarE0 == null) {
                return null;
            }
        } else {
            collectionC = W().c(this, dVarS);
        }
        return gVarE0.e(this, kVar, collectionC);
    }

    public to.i d0() {
        to.i iVar = this.f66115x;
        return iVar == null ? to.i.f74006d : iVar;
    }

    public final int e0() {
        return this.f66116y;
    }

    public final dp.l f0() {
        return this.f66113q;
    }

    public ip.q<uo.m> g0() {
        return this.f66112p;
    }

    public com.fasterxml.jackson.core.g h0(com.fasterxml.jackson.core.g gVar) {
        int i11 = this.B;
        if (i11 != 0) {
            gVar.r2(this.A, i11);
        }
        int i12 = this.D;
        if (i12 != 0) {
            gVar.q2(this.C, i12);
        }
        return gVar;
    }

    public c i0(k kVar) {
        return i().c(this, kVar, this);
    }

    public c j0(k kVar, c cVar) {
        return i().d(this, kVar, this, cVar);
    }

    public c k0(k kVar) {
        return i().b(this, kVar, this);
    }

    public final boolean l0(h hVar) {
        return (hVar.b() & this.f66116y) != 0;
    }

    public boolean m0() {
        return this.f74041g != null ? !r0.h() : l0(h.UNWRAP_ROOT_VALUE);
    }

    private f(f fVar, long j11, int i11, int i12, int i13, int i14, int i15) {
        super(fVar, j11);
        this.f66116y = i11;
        this.f66112p = fVar.f66112p;
        this.f66113q = fVar.f66113q;
        this.f66114r = fVar.f66114r;
        this.f66115x = fVar.f66115x;
        this.A = i12;
        this.B = i13;
        this.C = i14;
        this.D = i15;
    }
}
