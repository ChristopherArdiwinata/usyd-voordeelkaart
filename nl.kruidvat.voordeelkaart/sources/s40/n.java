package s40;

import p40.g1;

/* JADX INFO: compiled from: DeclarationDescriptorNonRootImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n extends m implements p40.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.m f67201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g1 f67202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected n(p40.m mVar, q40.h hVar, t50.f fVar, g1 g1Var) {
        super(hVar, fVar);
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
        this.f67201c = mVar;
        this.f67202d = g1Var;
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 4 || i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getOriginal";
        } else if (i11 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i11 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 4 && i11 != 5 && i11 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // s40.m, p40.m
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public p40.p a() {
        p40.p pVar = (p40.p) super.a();
        if (pVar == null) {
            e0(4);
        }
        return pVar;
    }

    public p40.m b() {
        p40.m mVar = this.f67201c;
        if (mVar == null) {
            e0(5);
        }
        return mVar;
    }

    public g1 g() {
        g1 g1Var = this.f67202d;
        if (g1Var == null) {
            e0(6);
        }
        return g1Var;
    }
}
