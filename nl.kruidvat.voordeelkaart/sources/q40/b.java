package q40;

/* JADX INFO: compiled from: AnnotatedImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f62436a;

    public b(h hVar) {
        if (hVar == null) {
            e0(0);
        }
        this.f62436a = hVar;
    }

    private static /* synthetic */ void e0(int i11) {
        String str = i11 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 1 ? 3 : 2];
        if (i11 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i11 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i11 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // q40.a
    public h getAnnotations() {
        h hVar = this.f62436a;
        if (hVar == null) {
            e0(1);
        }
        return hVar;
    }
}
