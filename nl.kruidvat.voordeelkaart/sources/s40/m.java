package s40;

/* JADX INFO: compiled from: DeclarationDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m extends q40.b implements p40.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t50.f f67198b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q40.h hVar, t50.f fVar) {
        super(hVar);
        if (hVar == null) {
            e0(0);
        }
        if (fVar == null) {
            e0(1);
        }
        this.f67198b = fVar;
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i11 == 2) {
            objArr[1] = "getName";
        } else if (i11 == 3) {
            objArr[1] = "getOriginal";
        } else if (i11 == 5 || i11 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i11 != 2 && i11 != 3) {
            if (i11 == 4) {
                objArr[2] = "toString";
            } else if (i11 != 5 && i11 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static String z0(p40.m mVar) {
        if (mVar == null) {
            e0(4);
        }
        try {
            String str = v50.n.f80202k.M(mVar) + "[" + mVar.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(mVar)) + "]";
            if (str == null) {
                e0(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = mVar.getClass().getSimpleName() + " " + mVar.getName();
            if (str2 == null) {
                e0(6);
            }
            return str2;
        }
    }

    @Override // p40.j0
    public t50.f getName() {
        t50.f fVar = this.f67198b;
        if (fVar == null) {
            e0(2);
        }
        return fVar;
    }

    public String toString() {
        return z0(this);
    }

    public p40.m a() {
        return this;
    }
}
