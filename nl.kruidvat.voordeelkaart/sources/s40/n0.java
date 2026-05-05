package s40;

/* JADX INFO: compiled from: ReceiverParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class n0 extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.m f67203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e60.g f67204d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(p40.m mVar, e60.g gVar, q40.h hVar) {
        this(mVar, gVar, hVar, t50.h.f71117i);
        if (mVar == null) {
            e0(0);
        }
        if (gVar == null) {
            e0(1);
        }
        if (hVar == null) {
            e0(2);
        }
    }

    private static /* synthetic */ void e0(int i11) {
        String str = (i11 == 7 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 7 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i11 == 7) {
            objArr[1] = "getValue";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i11) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 7 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p40.m
    public p40.m b() {
        p40.m mVar = this.f67203c;
        if (mVar == null) {
            e0(8);
        }
        return mVar;
    }

    @Override // p40.b1
    public e60.g getValue() {
        e60.g gVar = this.f67204d;
        if (gVar == null) {
            e0(7);
        }
        return gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p40.m mVar, e60.g gVar, q40.h hVar, t50.f fVar) {
        super(hVar, fVar);
        if (mVar == null) {
            e0(3);
        }
        if (gVar == null) {
            e0(4);
        }
        if (hVar == null) {
            e0(5);
        }
        if (fVar == null) {
            e0(6);
        }
        this.f67203c = mVar;
        this.f67204d = gVar;
    }
}
