package s40;

/* JADX INFO: compiled from: LazyClassReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class t extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.e f67271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e60.e f67272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(p40.e eVar) {
        super(q40.h.f62446x0.b());
        if (eVar == null) {
            e0(0);
        }
        this.f67271c = eVar;
        this.f67272d = new e60.e(eVar, null);
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 1 || i11 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2) ? 2 : 3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i11 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i11 == 1) {
            objArr[1] = "getValue";
        } else if (i11 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p40.m
    public p40.m b() {
        p40.e eVar = this.f67271c;
        if (eVar == null) {
            e0(2);
        }
        return eVar;
    }

    @Override // p40.b1
    public e60.g getValue() {
        e60.e eVar = this.f67272d;
        if (eVar == null) {
            e0(1);
        }
        return eVar;
    }

    @Override // s40.m
    public String toString() {
        return "class " + this.f67271c.getName() + "::this";
    }
}
