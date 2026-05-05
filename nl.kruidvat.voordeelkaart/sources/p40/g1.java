package p40;

/* JADX INFO: compiled from: SourceElement.java */
/* JADX INFO: loaded from: classes5.dex */
public interface g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f60915a = new a();

    /* JADX INFO: compiled from: SourceElement.java */
    static class a implements g1 {
        a() {
        }

        private static /* synthetic */ void d(int i11) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // p40.g1
        public h1 b() {
            h1 h1Var = h1.f60916a;
            if (h1Var == null) {
                d(0);
            }
            return h1Var;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    h1 b();
}
