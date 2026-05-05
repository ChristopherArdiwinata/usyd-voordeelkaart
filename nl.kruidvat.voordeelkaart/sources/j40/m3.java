package j40;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ReflectionFactoryImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class m3 extends kotlin.jvm.internal.p0 {
    private static g1 m(kotlin.jvm.internal.f fVar) {
        g40.f owner = fVar.getOwner();
        return owner instanceof g1 ? (g1) owner : l.f41274d;
    }

    @Override // kotlin.jvm.internal.p0
    public g40.d a(Class cls) {
        return new f0(cls);
    }

    @Override // kotlin.jvm.internal.p0
    public g40.g b(kotlin.jvm.internal.o oVar) {
        return new l1(m(oVar), oVar.getName(), oVar.getSignature(), oVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.p0
    public g40.d c(Class cls) {
        return i.m(cls);
    }

    @Override // kotlin.jvm.internal.p0
    public g40.f d(Class cls, String str) {
        return i.n(cls);
    }

    @Override // kotlin.jvm.internal.p0
    public g40.i e(kotlin.jvm.internal.w wVar) {
        return new n1(m(wVar), wVar.getName(), wVar.getSignature(), wVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.p0
    public g40.j f(kotlin.jvm.internal.y yVar) {
        return new p1(m(yVar), yVar.getName(), yVar.getSignature(), yVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.p0
    public g40.m g(kotlin.jvm.internal.c0 c0Var) {
        return new h2(m(c0Var), c0Var.getName(), c0Var.getSignature(), c0Var.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.p0
    public g40.n h(kotlin.jvm.internal.e0 e0Var) {
        return new k2(m(e0Var), e0Var.getName(), e0Var.getSignature(), e0Var.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.p0
    public g40.o i(kotlin.jvm.internal.g0 g0Var) {
        return new n2(m(g0Var), g0Var.getName(), g0Var.getSignature());
    }

    @Override // kotlin.jvm.internal.p0
    public String j(kotlin.jvm.internal.n nVar) {
        l1 l1VarC;
        g40.g gVarA = i40.e.a(nVar);
        return (gVarA == null || (l1VarC = y3.c(gVarA)) == null) ? super.j(nVar) : t3.f41364a.t(l1VarC);
    }

    @Override // kotlin.jvm.internal.p0
    public String k(kotlin.jvm.internal.u uVar) {
        return j(uVar);
    }

    @Override // kotlin.jvm.internal.p0
    public g40.p l(g40.e eVar, List<g40.r> list, boolean z11) {
        return eVar instanceof kotlin.jvm.internal.h ? i.k(((kotlin.jvm.internal.h) eVar).f(), list, z11) : h40.c.b(eVar, list, z11, Collections.EMPTY_LIST);
    }
}
