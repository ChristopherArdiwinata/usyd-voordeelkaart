package ip;

import io.r;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: SimpleBeanPropertyDefinition.java */
/* JADX INFO: loaded from: classes4.dex */
public class z extends yo.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.b f39972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final yo.k f39973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.v f39974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.w f39975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final r.b f39976f;

    protected z(ro.b bVar, yo.k kVar, ro.w wVar, ro.v vVar, r.b bVar2) {
        this.f39972b = bVar;
        this.f39973c = kVar;
        this.f39975e = wVar;
        this.f39974d = vVar == null ? ro.v.f66172i : vVar;
        this.f39976f = bVar2;
    }

    public static z J(to.q<?> qVar, yo.k kVar, ro.w wVar) {
        return L(qVar, kVar, wVar, null, yo.u.f91069a);
    }

    public static z K(to.q<?> qVar, yo.k kVar, ro.w wVar, ro.v vVar, r.a aVar) {
        return new z(qVar.g(), kVar, wVar, vVar, (aVar == null || aVar == r.a.USE_DEFAULTS) ? yo.u.f91069a : r.b.a(aVar, null));
    }

    public static z L(to.q<?> qVar, yo.k kVar, ro.w wVar, ro.v vVar, r.b bVar) {
        return new z(qVar.g(), kVar, wVar, vVar, bVar);
    }

    @Override // yo.u
    public boolean B() {
        return this.f39973c instanceof yo.o;
    }

    @Override // yo.u
    public boolean C() {
        return this.f39973c instanceof yo.i;
    }

    @Override // yo.u
    public boolean D(ro.w wVar) {
        return this.f39975e.equals(wVar);
    }

    @Override // yo.u
    public boolean E() {
        return y() != null;
    }

    @Override // yo.u
    public boolean F() {
        return false;
    }

    @Override // yo.u
    public boolean G() {
        return false;
    }

    @Override // yo.u
    public ro.w getFullName() {
        return this.f39975e;
    }

    @Override // yo.u, ip.t
    public String getName() {
        return this.f39975e.c();
    }

    @Override // yo.u
    public ro.v i() {
        return this.f39974d;
    }

    @Override // yo.u
    public r.b j() {
        return this.f39976f;
    }

    @Override // yo.u
    public yo.o p() {
        yo.k kVar = this.f39973c;
        if (kVar instanceof yo.o) {
            return (yo.o) kVar;
        }
        return null;
    }

    @Override // yo.u
    public Iterator<yo.o> q() {
        yo.o oVarP = p();
        return oVarP == null ? h.n() : Collections.singleton(oVarP).iterator();
    }

    @Override // yo.u
    public yo.i r() {
        yo.k kVar = this.f39973c;
        if (kVar instanceof yo.i) {
            return (yo.i) kVar;
        }
        return null;
    }

    @Override // yo.u
    public yo.l s() {
        yo.k kVar = this.f39973c;
        if ((kVar instanceof yo.l) && ((yo.l) kVar).v() == 0) {
            return (yo.l) this.f39973c;
        }
        return null;
    }

    @Override // yo.u
    public yo.k v() {
        return this.f39973c;
    }

    @Override // yo.u
    public ro.k w() {
        yo.k kVar = this.f39973c;
        return kVar == null ? hp.p.P() : kVar.f();
    }

    @Override // yo.u
    public Class<?> x() {
        yo.k kVar = this.f39973c;
        return kVar == null ? Object.class : kVar.e();
    }

    @Override // yo.u
    public yo.l y() {
        yo.k kVar = this.f39973c;
        if ((kVar instanceof yo.l) && ((yo.l) kVar).v() == 1) {
            return (yo.l) this.f39973c;
        }
        return null;
    }

    @Override // yo.u
    public ro.w z() {
        yo.k kVar;
        ro.b bVar = this.f39972b;
        if (bVar == null || (kVar = this.f39973c) == null) {
            return null;
        }
        return bVar.i0(kVar);
    }
}
