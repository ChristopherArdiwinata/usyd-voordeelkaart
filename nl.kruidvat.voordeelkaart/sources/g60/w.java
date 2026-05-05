package g60;

import java.util.List;

/* JADX INFO: compiled from: ErrorReporter.java */
/* JADX INFO: loaded from: classes5.dex */
public interface w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f31448a = new a();

    /* JADX INFO: compiled from: ErrorReporter.java */
    static class a implements w {
        a() {
        }

        private static /* synthetic */ void c(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i11 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // g60.w
        public void a(p40.e eVar, List<String> list) {
            if (eVar == null) {
                c(0);
            }
            if (list == null) {
                c(1);
            }
        }

        @Override // g60.w
        public void b(p40.b bVar) {
            if (bVar == null) {
                c(2);
            }
        }
    }

    void a(p40.e eVar, List<String> list);

    void b(p40.b bVar);
}
