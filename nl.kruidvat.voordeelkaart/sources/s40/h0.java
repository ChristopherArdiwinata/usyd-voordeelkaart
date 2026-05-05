package s40;

import p40.g1;

/* JADX INFO: compiled from: PackageFragmentDescriptorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h0 extends n implements p40.n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t50.c f67146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f67147f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(p40.h0 module, t50.c fqName) {
        super(module, q40.h.f62446x0.b(), fqName.g(), g1.f60915a);
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        this.f67146e = fqName;
        this.f67147f = "package " + fqName + " of " + module;
    }

    @Override // p40.n0
    public final t50.c e() {
        return this.f67146e;
    }

    @Override // s40.n, p40.p
    public g1 g() {
        g1 NO_SOURCE = g1.f60915a;
        kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> visitor, D d11) {
        kotlin.jvm.internal.s.i(visitor, "visitor");
        return visitor.j(this, d11);
    }

    @Override // s40.m
    public String toString() {
        return this.f67147f;
    }

    @Override // s40.n, p40.m
    public p40.h0 b() {
        p40.m mVarB = super.b();
        kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (p40.h0) mVarB;
    }
}
