package s40;

import p40.g1;

/* JADX INFO: compiled from: VariableDescriptorWithInitializerImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x0 extends w0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f67295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected j60.j<y50.g<?>> f67296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected z30.a<j60.j<y50.g<?>>> f67297h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(p40.m mVar, q40.h hVar, t50.f fVar, k60.t0 t0Var, boolean z11, g1 g1Var) {
        super(mVar, hVar, fVar, t0Var, g1Var);
        if (mVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (fVar == null) {
            e0(2);
        }
        if (g1Var == null) {
            e0(3);
        }
        this.f67295f = z11;
    }

    private static /* synthetic */ void e0(int i11) {
        Object[] objArr = new Object[3];
        if (i11 == 1) {
            objArr[0] = "annotations";
        } else if (i11 == 2) {
            objArr[0] = "name";
        } else if (i11 == 3) {
            objArr[0] = "source";
        } else if (i11 == 4 || i11 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i11 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i11 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public void J0(j60.j<y50.g<?>> jVar, z30.a<j60.j<y50.g<?>>> aVar) {
        if (aVar == null) {
            e0(5);
        }
        this.f67297h = aVar;
        if (jVar == null) {
            jVar = aVar.invoke();
        }
        this.f67296g = jVar;
    }

    @Override // p40.t1
    public boolean K() {
        return this.f67295f;
    }

    public void K0(z30.a<j60.j<y50.g<?>>> aVar) {
        if (aVar == null) {
            e0(4);
        }
        J0(null, aVar);
    }

    @Override // p40.t1
    public y50.g<?> k0() {
        j60.j<y50.g<?>> jVar = this.f67296g;
        if (jVar != null) {
            return jVar.invoke();
        }
        return null;
    }
}
