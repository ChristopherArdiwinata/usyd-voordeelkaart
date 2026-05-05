package p40;

import java.util.List;
import k60.p2;
import k60.x1;

/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
final class c implements l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1 f60902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f60903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f60904c;

    public c(l1 originalDescriptor, m declarationDescriptor, int i11) {
        kotlin.jvm.internal.s.i(originalDescriptor, "originalDescriptor");
        kotlin.jvm.internal.s.i(declarationDescriptor, "declarationDescriptor");
        this.f60902a = originalDescriptor;
        this.f60903b = declarationDescriptor;
        this.f60904c = i11;
    }

    @Override // p40.l1
    public j60.n J() {
        j60.n nVarJ = this.f60902a.J();
        kotlin.jvm.internal.s.h(nVarJ, "getStorageManager(...)");
        return nVarJ;
    }

    @Override // p40.l1
    public boolean O() {
        return true;
    }

    @Override // p40.n, p40.m
    public m b() {
        return this.f60903b;
    }

    @Override // p40.p
    public g1 g() {
        g1 g1VarG = this.f60902a.g();
        kotlin.jvm.internal.s.h(g1VarG, "getSource(...)");
        return g1VarG;
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        return this.f60902a.getAnnotations();
    }

    @Override // p40.l1
    public int getIndex() {
        return this.f60904c + this.f60902a.getIndex();
    }

    @Override // p40.j0
    public t50.f getName() {
        t50.f name = this.f60902a.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        return name;
    }

    @Override // p40.l1
    public List<k60.t0> getUpperBounds() {
        List<k60.t0> upperBounds = this.f60902a.getUpperBounds();
        kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // p40.l1, p40.h
    public x1 j() {
        x1 x1VarJ = this.f60902a.j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        return x1VarJ;
    }

    @Override // p40.l1
    public p2 k() {
        p2 p2VarK = this.f60902a.k();
        kotlin.jvm.internal.s.h(p2VarK, "getVariance(...)");
        return p2VarK;
    }

    @Override // p40.h
    public k60.e1 o() {
        k60.e1 e1VarO = this.f60902a.o();
        kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
        return e1VarO;
    }

    @Override // p40.m
    public <R, D> R r0(o<R, D> oVar, D d11) {
        return (R) this.f60902a.r0(oVar, d11);
    }

    public String toString() {
        return this.f60902a + "[inner-copy]";
    }

    @Override // p40.l1
    public boolean v() {
        return this.f60902a.v();
    }

    @Override // p40.m
    /* JADX INFO: renamed from: a */
    public l1 J0() {
        l1 l1VarA = this.f60902a.J0();
        kotlin.jvm.internal.s.h(l1VarA, "getOriginal(...)");
        return l1VarA;
    }
}
