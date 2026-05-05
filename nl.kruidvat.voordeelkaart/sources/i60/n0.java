package i60;

import p40.b;
import p40.g1;
import p40.y0;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends s40.k0 implements b {
    private final o50.o M;
    private final q50.d N;
    private final q50.h Q;
    private final q50.j X;
    private final s Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p40.m containingDeclaration, y0 y0Var, q40.h annotations, p40.e0 modality, p40.u visibility, boolean z11, t50.f name, b.a kind, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, o50.o proto, q50.d nameResolver, q50.h typeTable, q50.j versionRequirementTable, s sVar) {
        super(containingDeclaration, y0Var, annotations, modality, visibility, z11, name, kind, g1.f60915a, z12, z13, z16, false, z14, z15);
        kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(modality, "modality");
        kotlin.jvm.internal.s.i(visibility, "visibility");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(versionRequirementTable, "versionRequirementTable");
        this.M = proto;
        this.N = nameResolver;
        this.Q = typeTable;
        this.X = versionRequirementTable;
        this.Y = sVar;
    }

    @Override // i60.t
    public q50.h A() {
        return this.Q;
    }

    @Override // i60.t
    public q50.d F() {
        return this.N;
    }

    @Override // i60.t
    public s G() {
        return this.Y;
    }

    @Override // s40.k0
    protected s40.k0 O0(p40.m newOwner, p40.e0 newModality, p40.u newVisibility, y0 y0Var, b.a kind, t50.f newName, g1 source) {
        kotlin.jvm.internal.s.i(newOwner, "newOwner");
        kotlin.jvm.internal.s.i(newModality, "newModality");
        kotlin.jvm.internal.s.i(newVisibility, "newVisibility");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(newName, "newName");
        kotlin.jvm.internal.s.i(source, "source");
        return new n0(newOwner, y0Var, getAnnotations(), newModality, newVisibility, K(), newName, kind, w0(), isConst(), X(), x(), g0(), c0(), F(), A(), f1(), G());
    }

    @Override // s40.k0, p40.d0
    public boolean X() {
        Boolean boolD = q50.b.G.d(c0().D0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // i60.t
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public o50.o c0() {
        return this.M;
    }

    public q50.j f1() {
        return this.X;
    }
}
