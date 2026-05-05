package s40;

import p40.g1;

/* JADX INFO: compiled from: ClassDescriptorBase.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p40.m f67152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g1 f67153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f67154h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected j(j60.n nVar, p40.m mVar, t50.f fVar, g1 g1Var, boolean z11) {
        super(nVar, fVar);
        if (nVar == null) {
            D0(0);
        }
        if (mVar == null) {
            D0(1);
        }
        if (fVar == null) {
            D0(2);
        }
        if (g1Var == null) {
            D0(3);
        }
        this.f67152f = mVar;
        this.f67153g = g1Var;
        this.f67154h = z11;
    }

    private static /* synthetic */ void D0(int i11) {
        String str = (i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i11 == 2) {
            objArr[0] = "name";
        } else if (i11 == 3) {
            objArr[0] = "source";
        } else if (i11 == 4 || i11 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i11 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 4 && i11 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public boolean X() {
        return this.f67154h;
    }

    @Override // p40.e, p40.n, p40.m
    public p40.m b() {
        p40.m mVar = this.f67152f;
        if (mVar == null) {
            D0(4);
        }
        return mVar;
    }

    @Override // p40.p
    public g1 g() {
        g1 g1Var = this.f67153g;
        if (g1Var == null) {
            D0(5);
        }
        return g1Var;
    }
}
