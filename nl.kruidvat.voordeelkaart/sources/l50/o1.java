package l50;

import k60.l2;
import k60.n2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
final class o1 extends e<q40.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q40.a f46259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f46260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g50.k f46261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d50.c f46262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f46263e;

    public o1(q40.a aVar, boolean z11, g50.k containerContext, d50.c containerApplicabilityType, boolean z12) {
        kotlin.jvm.internal.s.i(containerContext, "containerContext");
        kotlin.jvm.internal.s.i(containerApplicabilityType, "containerApplicabilityType");
        this.f46259a = aVar;
        this.f46260b = z11;
        this.f46261c = containerContext;
        this.f46262d = containerApplicabilityType;
        this.f46263e = z12;
    }

    @Override // l50.e
    public t50.d A(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        p40.e eVarF = l2.f((k60.t0) iVar);
        if (eVarF != null) {
            return w50.i.m(eVarF);
        }
        return null;
    }

    @Override // l50.e
    public boolean D() {
        return this.f46263e;
    }

    @Override // l50.e
    public boolean F(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return m40.j.e0((k60.t0) iVar);
    }

    @Override // l50.e
    public boolean G() {
        return this.f46260b;
    }

    @Override // l50.e
    public boolean H(o60.i iVar, o60.i other) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        return this.f46261c.a().k().b((k60.t0) iVar, (k60.t0) other);
    }

    @Override // l50.e
    public boolean I(o60.q qVar) {
        kotlin.jvm.internal.s.i(qVar, "<this>");
        return qVar instanceof h50.b1;
    }

    @Override // l50.e
    public boolean J(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return ((k60.t0) iVar).P0() instanceof k;
    }

    @Override // l50.e
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public boolean o(q40.c cVar, o60.i iVar) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        if ((cVar instanceof f50.g) && ((f50.g) cVar).f()) {
            return true;
        }
        if ((cVar instanceof h50.j) && !x() && (((h50.j) cVar).m() || t() == d50.c.TYPE_PARAMETER_BOUNDS)) {
            return true;
        }
        return iVar != null && m40.j.r0((k60.t0) iVar) && p().p(cVar) && !this.f46261c.a().q().d();
    }

    @Override // l50.e
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public d50.d p() {
        return this.f46261c.a().a();
    }

    @Override // l50.e
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public k60.t0 y(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return n2.a((k60.t0) iVar);
    }

    @Override // l50.e
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public o60.v E() {
        return l60.u.f46372a;
    }

    @Override // l50.e
    public Iterable<q40.c> q(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return ((k60.t0) iVar).getAnnotations();
    }

    @Override // l50.e
    public Iterable<q40.c> s() {
        q40.h annotations;
        q40.a aVar = this.f46259a;
        return (aVar == null || (annotations = aVar.getAnnotations()) == null) ? kotlin.collections.u.n() : annotations;
    }

    @Override // l50.e
    public d50.c t() {
        return this.f46262d;
    }

    @Override // l50.e
    public d50.f0 u() {
        return this.f46261c.b();
    }

    @Override // l50.e
    public boolean v() {
        q40.a aVar = this.f46259a;
        return (aVar instanceof p40.s1) && ((p40.s1) aVar).q0() != null;
    }

    @Override // l50.e
    protected m w(m mVar, d50.w wVar) {
        m mVarB;
        if (mVar != null && (mVarB = m.b(mVar, l.NOT_NULL, false, 2, null)) != null) {
            return mVarB;
        }
        if (wVar != null) {
            return wVar.d();
        }
        return null;
    }

    @Override // l50.e
    public boolean x() {
        return this.f46261c.a().q().c();
    }

    public /* synthetic */ o1(q40.a aVar, boolean z11, g50.k kVar, d50.c cVar, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, z11, kVar, cVar, (i11 & 16) != 0 ? false : z12);
    }
}
