package k60;

/* JADX INFO: compiled from: TypeProjectionImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class f2 extends e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p2 f43182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0 f43183b;

    public f2(p2 p2Var, t0 t0Var) {
        if (p2Var == null) {
            c(0);
        }
        if (t0Var == null) {
            c(1);
        }
        this.f43182a = p2Var;
        this.f43183b = t0Var;
    }

    private static /* synthetic */ void c(int i11) {
        String str = (i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5) ? 2 : 3];
        switch (i11) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i11 == 3) {
            objArr[2] = "replaceType";
        } else if (i11 != 4 && i11 != 5) {
            if (i11 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // k60.d2
    public boolean a() {
        return false;
    }

    @Override // k60.d2
    public p2 b() {
        p2 p2Var = this.f43182a;
        if (p2Var == null) {
            c(4);
        }
        return p2Var;
    }

    @Override // k60.d2
    public d2 g(l60.g gVar) {
        if (gVar == null) {
            c(6);
        }
        return new f2(this.f43182a, gVar.a(this.f43183b));
    }

    @Override // k60.d2
    public t0 getType() {
        t0 t0Var = this.f43183b;
        if (t0Var == null) {
            c(5);
        }
        return t0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f2(t0 t0Var) {
        this(p2.INVARIANT, t0Var);
        if (t0Var == null) {
            c(2);
        }
    }
}
