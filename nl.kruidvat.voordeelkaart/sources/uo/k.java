package uo;

import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import io.b;
import java.io.IOException;

/* JADX INFO: compiled from: CreatorProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public class k extends u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final yo.o f76424o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final b.a f76425p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected u f76426q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final int f76427r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f76428x;

    protected k(ro.w wVar, ro.k kVar, ro.w wVar2, bp.e eVar, ip.b bVar, yo.o oVar, int i11, b.a aVar, ro.v vVar) {
        super(wVar, kVar, wVar2, eVar, bVar, vVar);
        this.f76424o = oVar;
        this.f76427r = i11;
        this.f76425p = aVar;
        this.f76426q = null;
    }

    private void O(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String str = "No fallback setter/field defined for creator property " + ip.h.V(getName());
        if (gVar2 == null) {
            throw InvalidDefinitionException.y(gVar, str, getType());
        }
        gVar2.q(getType(), str);
    }

    private final void P() throws IOException {
        if (this.f76426q == null) {
            O(null, null);
        }
    }

    public static k Q(ro.w wVar, ro.k kVar, ro.w wVar2, bp.e eVar, ip.b bVar, yo.o oVar, int i11, b.a aVar, ro.v vVar) {
        return new k(wVar, kVar, wVar2, eVar, bVar, oVar, i11, aVar, vVar);
    }

    @Override // uo.u
    public boolean B() {
        return this.f76428x;
    }

    @Override // uo.u
    public boolean C() {
        b.a aVar = this.f76425p;
        return (aVar == null || aVar.g(true)) ? false : true;
    }

    @Override // uo.u
    public void D() {
        this.f76428x = true;
    }

    @Override // uo.u
    public void E(Object obj, Object obj2) throws IOException {
        P();
        this.f76426q.E(obj, obj2);
    }

    @Override // uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        P();
        return this.f76426q.F(obj, obj2);
    }

    @Override // uo.u
    public u K(ro.w wVar) {
        return new k(this, wVar);
    }

    @Override // uo.u
    public u L(r rVar) {
        return new k(this, this.f76452g, rVar);
    }

    @Override // uo.u
    public u N(ro.l<?> lVar) {
        ro.l<?> lVar2 = this.f76452g;
        if (lVar2 == lVar) {
            return this;
        }
        r rVar = this.f76454i;
        if (lVar2 == rVar) {
            rVar = lVar;
        }
        return new k(this, lVar, rVar);
    }

    public void R(u uVar) {
        this.f76426q = uVar;
    }

    @Override // uo.u, ro.d
    public yo.k a() {
        return this.f76424o;
    }

    @Override // yo.x, ro.d
    public ro.v i() {
        ro.v vVarI = super.i();
        u uVar = this.f76426q;
        return uVar != null ? vVarI.i(uVar.i().d()) : vVarI;
    }

    @Override // uo.u
    public void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        P();
        this.f76426q.E(obj, k(gVar, gVar2));
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        P();
        return this.f76426q.F(obj, k(gVar, gVar2));
    }

    @Override // uo.u
    public void o(ro.f fVar) {
        u uVar = this.f76426q;
        if (uVar != null) {
            uVar.o(fVar);
        }
    }

    @Override // uo.u
    public int p() {
        return this.f76427r;
    }

    @Override // uo.u
    public Object r() {
        b.a aVar = this.f76425p;
        if (aVar == null) {
            return null;
        }
        return aVar.e();
    }

    @Override // uo.u
    public String toString() {
        return "[creator property, name " + ip.h.V(getName()) + "; inject id '" + r() + "']";
    }

    protected k(k kVar, ro.w wVar) {
        super(kVar, wVar);
        this.f76424o = kVar.f76424o;
        this.f76425p = kVar.f76425p;
        this.f76426q = kVar.f76426q;
        this.f76427r = kVar.f76427r;
        this.f76428x = kVar.f76428x;
    }

    protected k(k kVar, ro.l<?> lVar, r rVar) {
        super(kVar, lVar, rVar);
        this.f76424o = kVar.f76424o;
        this.f76425p = kVar.f76425p;
        this.f76426q = kVar.f76426q;
        this.f76427r = kVar.f76427r;
        this.f76428x = kVar.f76428x;
    }
}
